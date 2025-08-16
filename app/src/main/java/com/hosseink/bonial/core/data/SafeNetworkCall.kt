package com.hosseink.bonial.core.data

import com.hosseink.bonial.core.domain.NetworkError
import com.hosseink.bonial.core.domain.Result
import kotlinx.coroutines.ensureActive
import retrofit2.Response
import java.net.SocketTimeoutException
import javax.inject.Inject
import kotlin.coroutines.coroutineContext

class SafeNetworkCall @Inject constructor(
    private val networkMonitor: NetworkMonitor
) {
    suspend fun <T> execute(
        apiCall: suspend () -> Response<T>
    ): Result<T> {

        if (!networkMonitor.isOnline()) {
            return Result.Error(NetworkError.NO_INTERNET)
        }

        return try {

            val response = apiCall()

            when (response.code()) {

                in 200..299 -> {

                    response.body()?.let {
                        Result.Success(it)
                    } ?: Result.Error(NetworkError.UNKNOWN)

                }

                408 -> Result.Error(NetworkError.TIMEOUT)
                in 500..599 -> Result.Error(NetworkError.SERVER)
                else -> Result.Error(NetworkError.UNKNOWN)
            }

        } catch (error: SocketTimeoutException) {
            Result.Error(NetworkError.TIMEOUT)
        } catch (error: Exception) {
            coroutineContext.ensureActive()
            Result.Error(NetworkError.UNKNOWN)
        }
    }
}