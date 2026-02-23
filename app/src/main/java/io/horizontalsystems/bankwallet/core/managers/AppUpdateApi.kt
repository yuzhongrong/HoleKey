package io.horizontalsystems.bankwallet.core.managers

import io.horizontalsystems.bankwallet.entities.AppUpdateInfo
import retrofit2.http.GET
import retrofit2.http.Url

interface AppUpdateApi {
    @GET
    suspend fun getAppUpdateInfo(@Url url: String): AppUpdateInfo
}
