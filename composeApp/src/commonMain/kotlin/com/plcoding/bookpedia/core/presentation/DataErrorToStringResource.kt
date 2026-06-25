package com.plcoding.bookpedia.core.presentation

import cmp_bookpedia.composeapp.generated.resources.Res
import cmp_bookpedia.composeapp.generated.resources.err_disk_full
import cmp_bookpedia.composeapp.generated.resources.err_no_internet
import cmp_bookpedia.composeapp.generated.resources.err_request_timeout
import cmp_bookpedia.composeapp.generated.resources.err_serialization
import cmp_bookpedia.composeapp.generated.resources.err_server
import cmp_bookpedia.composeapp.generated.resources.err_too_many_requests
import cmp_bookpedia.composeapp.generated.resources.err_unknown
import com.plcoding.bookpedia.core.domain.DataError

fun DataError.toUiText() : UiText {
    val stringResource = when (this) {
        DataError.Local.DISK_FULL -> Res.string.err_disk_full
        DataError.Local.UNKNOWN -> Res.string.err_unknown
        DataError.Remote.REQUEST_TIMEOUT -> Res.string.err_request_timeout
        DataError.Remote.TOO_MANY_REQUESTS -> Res.string.err_too_many_requests
        DataError.Remote.NO_INTERNET -> Res.string.err_no_internet
        DataError.Remote.SERVER -> Res.string.err_server
        DataError.Remote.SERIALIZATION -> Res.string.err_serialization
        DataError.Remote.UNKNOWN -> Res.string.err_unknown
    }

    return UiText.StringResourceId(stringResource)
}