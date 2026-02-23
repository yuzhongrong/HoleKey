package io.horizontalsystems.bankwallet.core.managers

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import io.horizontalsystems.bankwallet.core.storage.BlockchainSettingsStorage
import io.horizontalsystems.marketkit.models.Blockchain
import io.horizontalsystems.marketkit.models.BlockchainType
import io.horizontalsystems.solanakit.models.RpcSource
import io.reactivex.Observable
import io.reactivex.subjects.PublishSubject
import java.net.URL
import java.net.URLConnection
import java.net.URLStreamHandler

class SolanaRpcSourceManager(
        private val blockchainSettingsStorage: BlockchainSettingsStorage,
        private val marketKitWrapper: MarketKitWrapper,
        private val context: Context
) {

    // 自定义 URLStreamHandler 以支持 wss:// 协议
    private val wssHandler =
            object : URLStreamHandler() {
                override fun openConnection(u: URL?): URLConnection? = null
            }

    private val blockchainType = BlockchainType.Solana
    private val rpcSourceSubjectUpdate = PublishSubject.create<Unit>()

    // 存储自定义 RPC 源的列表
    private val customRpcSourcesList = mutableListOf<RpcSource>()
    // 存储原始 URL 数据的映射表（name -> CustomRpcData）
    private val customRpcDataMap = mutableMapOf<String, CustomRpcData>()

    // SharedPreferences 相关
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val PREFS_NAME = "solana_rpc_sources"
        private const val KEY_CUSTOM_RPC_LIST = "custom_rpc_list"
    }

    init {
        // 从 SharedPreferences 加载自定义 RPC 列表
        loadCustomRpcSources()
    }

    val rpcSourceUpdateObservable: Observable<Unit>
        get() = rpcSourceSubjectUpdate

    val allRpcSources: List<RpcSource>
        get() {
            val customRpcSources = getCustomRpcSources()
            return listOf(RpcSource.Helius) + customRpcSources
        }

    /** 从 SharedPreferences 加载自定义 RPC 源列表 */
    private fun loadCustomRpcSources() {
        try {
            val json = prefs.getString(KEY_CUSTOM_RPC_LIST, null) ?: return
            val type = object : TypeToken<List<CustomRpcData>>() {}.type
            val dataList: List<CustomRpcData> = gson.fromJson(json, type)

            customRpcSourcesList.clear()
            customRpcDataMap.clear()
            dataList.forEach { data ->
                try {
                    val rpcSource =
                            RpcSource.Custom(
                                    name = data.name,
                                    httpURL = URL(data.httpUrl),
                                    websocketURL = createWebSocketURL(data.websocketUrl),
                                    syncInterval = data.syncInterval
                            )
                    customRpcSourcesList.add(rpcSource)
                    customRpcDataMap[data.name] = data
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /** 保存自定义 RPC 源列表到 SharedPreferences */
    private fun saveCustomRpcSources() {
        try {
            val dataList = customRpcDataMap.values.toList()
            val json = gson.toJson(dataList)
            prefs.edit().putString(KEY_CUSTOM_RPC_LIST, json).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /** 用于序列化的数据类 */
    private data class CustomRpcData(
            val name: String,
            val httpUrl: String,
            val websocketUrl: String,
            val syncInterval: Long
    )

    private fun getCustomRpcSources(): List<RpcSource> {
        // 返回动态添加的自定义 RPC 列表
        return customRpcSourcesList.toList()
    }

    /** 创建支持 wss:// 协议的 URL 使用自定义 URLStreamHandler 绕过 java.net.URL 的协议限制 */
    private fun createWebSocketURL(urlString: String): URL {
        return if (urlString.startsWith("wss://") || urlString.startsWith("ws://")) {
            URL(null, urlString, wssHandler)
        } else {
            URL(urlString) // 如果是 http/https，直接创建
        }
    }

    val rpcSource: RpcSource
        get() {
            val rpcSourceName = blockchainSettingsStorage.evmSyncSourceUrl(blockchainType)
            val rpcSource = allRpcSources.firstOrNull { it.name == rpcSourceName }

            return rpcSource ?: allRpcSources[0]
        }

    val blockchain: Blockchain?
        get() = marketKitWrapper.blockchain(blockchainType.uid)

    fun save(rpcSource: RpcSource) {
        blockchainSettingsStorage.save(rpcSource.name, blockchainType)
        rpcSourceSubjectUpdate.onNext(Unit)
    }

    /**
     * 动态添加自定义 RPC 源
     * @param name RPC 源的名称
     * @param httpUrl HTTP RPC URL
     * @param websocketUrl WebSocket RPC URL (支持 wss:// 协议)
     * @param syncInterval 同步间隔（毫秒），默认 15 秒
     * @return 是否添加成功
     */
    fun addCustomRpcSource(
            name: String,
            httpUrl: String,
            websocketUrl: String,
            syncInterval: Long = 15000L
    ): Boolean {
        return try {
            // 检查是否已存在同名的 RPC
            if (customRpcSourcesList.any { it.name == name }) {
                false // 已存在同名 RPC
            } else {
                val customRpc =
                        RpcSource.Custom(
                                name = name,
                                httpURL = URL(httpUrl),
                                websocketURL = createWebSocketURL(websocketUrl),
                                syncInterval = syncInterval
                        )
                customRpcSourcesList.add(customRpc)
                // 同时保存原始数据
                customRpcDataMap[name] =
                        CustomRpcData(
                                name = name,
                                httpUrl = httpUrl,
                                websocketUrl = websocketUrl,
                                syncInterval = syncInterval
                        )
                saveCustomRpcSources() // 保存到 SharedPreferences
                rpcSourceSubjectUpdate.onNext(Unit) // 通知更新
                true
            }
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * 删除自定义 RPC 源
     * @param name RPC 源的名称
     * @return 是否删除成功
     */
    fun removeCustomRpcSource(name: String): Boolean {
        val removed = customRpcSourcesList.removeIf { it.name == name }
        if (removed) {
            customRpcDataMap.remove(name)
            saveCustomRpcSources() // 保存到 SharedPreferences
            rpcSourceSubjectUpdate.onNext(Unit) // 通知更新
        }
        return removed
    }

    /** 获取所有自定义 RPC 源 */
    fun getCustomRpcSourceList(): List<RpcSource> {
        return customRpcSourcesList.toList()
    }
}
