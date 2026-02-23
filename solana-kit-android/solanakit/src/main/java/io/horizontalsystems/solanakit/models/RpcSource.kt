package io.horizontalsystems.solanakit.models

import com.solana.networking.Network
import com.solana.networking.RPCEndpoint
import java.net.URL

sealed class RpcSource(var name: String, var endpoint: RPCEndpoint, val syncInterval: Long) {
    val url: URL = endpoint.url

    object Helius : RpcSource(
        "Helius RPC",
        RPCEndpoint.custom(
            URL("https://mainnet.helius-rpc.com/?api-key=0ad72fea-567e-4f87-ab99-2a1985319fec"),
            URL("https://mainnet.helius-rpc.com/?api-key=0ad72fea-567e-4f87-ab99-2a1985319fec"),
            Network.mainnetBeta
        ),
        30
    )
    
    object Serum : RpcSource("Serum Project API", RPCEndpoint.mainnetBetaSerum, 30)
    object TritonOne : RpcSource("TritonOne API", RPCEndpoint.mainnetBetaSolana, 30)
    class Custom(name: String, httpURL: URL, websocketURL: URL, syncInterval: Long) :
        RpcSource(name, RPCEndpoint.custom(httpURL, websocketURL, Network.mainnetBeta), syncInterval)
}
