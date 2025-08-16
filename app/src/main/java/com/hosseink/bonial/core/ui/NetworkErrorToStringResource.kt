package com.hosseink.bonial.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.hosseink.bonial.R
import com.hosseink.bonial.core.domain.NetworkError

@Composable
fun NetworkError.asString(): String = when (this) {
    NetworkError.TIMEOUT -> stringResource(R.string.error_request_timeout)
    NetworkError.SERVER -> stringResource(R.string.error_unknown)
    NetworkError.NO_INTERNET -> stringResource(R.string.error_no_internet)
    NetworkError.UNKNOWN -> stringResource(R.string.error_unknown)
}