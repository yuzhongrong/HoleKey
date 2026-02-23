package io.horizontalsystems.bankwallet.entities

import com.google.gson.annotations.SerializedName

data class AppUpdateInfo(
    @SerializedName("version")
    val version: String,
    @SerializedName("versionCode")
    val versionCode: Int,
    @SerializedName("downloadUrl")
    val downloadUrl: String,
    @SerializedName("releaseNotes")
    val releaseNotes: String? = null,
    @SerializedName("forceUpdate")
    val forceUpdate: Boolean = false,
    @SerializedName("publishDate")
    val publishDate: String? = null
)
