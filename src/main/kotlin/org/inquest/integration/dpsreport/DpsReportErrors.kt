package org.inquest.integration.dpsreport

import com.fasterxml.jackson.core.JsonProcessingException

fun Throwable.isDpsReportJsonFailure(): Boolean =
    generateSequence(this) { it.cause }.any { it is JsonProcessingException }
