package com.hosseink.bonial.feature.brochure.data.network.datasource

import android.util.Log
import com.hosseink.bonial.core.data.NetworkMonitor
import com.hosseink.bonial.core.data.SafeNetworkCall
import com.hosseink.bonial.core.domain.NetworkError
import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.feature.brochure.data.network.BrochureApi
import com.hosseink.bonial.feature.brochure.data.network.model.BrochureResponseDto
import com.hosseink.bonial.feature.brochure.data.network.model.EmbeddedDto
import com.hosseink.bonial.feature.brochure.data.network.model.brochureErrorResponse
import com.hosseink.bonial.feature.brochure.data.network.model.brochureSuccessEmptyResponse
import com.hosseink.bonial.feature.brochure.data.network.model.brochureSuccessResponse
import com.hosseink.bonial.feature.brochure.data.network.model.contentsDto1
import com.hosseink.bonial.feature.brochure.data.network.model.contentsDto2
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class RetrofitBrochureNetworkDataSourceTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var okHttpClient: OkHttpClient
    private val json = Json { ignoreUnknownKeys = true }
    private lateinit var brochureApi: BrochureApi
    private val mockNetworkMonitor: NetworkMonitor = mockk()
    private lateinit var safeNetworkCall: SafeNetworkCall
    private lateinit var brochureNetworkDataSource: BrochureNetworkDataSource

    @Before
    fun setUp() {

        mockkStatic(Log::class)
        every { Log.isLoggable(any(), any()) } returns false

        okHttpClient = OkHttpClient.Builder().build()
        mockWebServer = MockWebServer()
        mockWebServer.start()

        brochureApi = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .client(okHttpClient)
            .addConverterFactory(
                json.asConverterFactory(
                    "application/json; charset=UTF8".toMediaType()
                )
            )
            .build()
            .create(BrochureApi::class.java)

        safeNetworkCall = SafeNetworkCall(mockNetworkMonitor)

        brochureNetworkDataSource = RetrofitBrochureNetworkDataSource(
            brochureApi,
            safeNetworkCall
        )
    }

    @After
    fun tearDown() {
        mockWebServer.close()
    }

    @Test
    fun `getBrochures returns Success when api call is successful`() = runTest {

        val response = MockResponse(
            code = 200,
            body = brochureSuccessResponse
        )

        mockWebServer.enqueue(response)

        val brochureResponseDto = BrochureResponseDto(
            embeddedDto = EmbeddedDto(
                contents = listOf(
                    contentsDto1,
                    contentsDto2
                )
            )
        )

        val expectedResult = Result.Success(brochureResponseDto)

        every { mockNetworkMonitor.isOnline() } returns true

        val actualResult = brochureNetworkDataSource.getBrochures()

        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `getBrochures returns Success with empty list when api call returns empty`() = runTest {

        val response = MockResponse(
            code = 200,
            body = brochureSuccessEmptyResponse
        )

        mockWebServer.enqueue(response)

        val brochureResponseDto = BrochureResponseDto(
            embeddedDto = EmbeddedDto(
                contents = emptyList()
            )
        )

        val expectedResult = Result.Success(brochureResponseDto)

        every { mockNetworkMonitor.isOnline() } returns true

        val actualResult = brochureNetworkDataSource.getBrochures()

        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `getBrochures returns time out Error when api call times out`() = runTest {

        val response = MockResponse(
            code = 408,
            body = brochureSuccessResponse
        )

        mockWebServer.enqueue(response)

        val expectedResult = Result.Error(NetworkError.TIMEOUT)

        every { mockNetworkMonitor.isOnline() } returns true

        val actualResult = brochureNetworkDataSource.getBrochures()

        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `getBrochures returns server Error when api call returns server error`() = runTest {

        val response = MockResponse(
            code = 500,
            body = brochureSuccessResponse
        )

        mockWebServer.enqueue(response)

        val expectedResult = Result.Error(NetworkError.SERVER)

        every { mockNetworkMonitor.isOnline() } returns true

        val actualResult = brochureNetworkDataSource.getBrochures()

        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `getBrochures returns no internet Error when network is offline`() = runTest {

        val response = MockResponse(
            code = 200,
            body = brochureSuccessResponse
        )

        mockWebServer.enqueue(response)

        val expectedResult = Result.Error(NetworkError.NO_INTERNET)

        every { mockNetworkMonitor.isOnline() } returns false

        val actualResult = brochureNetworkDataSource.getBrochures()

        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `getBrochures returns unknown Error when api call returns malformed response`() = runTest {

        val response = MockResponse(
            code = 200,
            body = brochureErrorResponse
        )

        mockWebServer.enqueue(response)

        val expectedResult = Result.Error(NetworkError.UNKNOWN)

        every { mockNetworkMonitor.isOnline() } returns true

        val actualResult = brochureNetworkDataSource.getBrochures()

        assertEquals(expectedResult, actualResult)
    }
}