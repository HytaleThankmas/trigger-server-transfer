package com.hytalethankmas.triggerservertransfer

internal const val DEFAULT_TRANSFER_PORT = 5520

internal data class TransferTarget(
    val host: String,
    val port: Int,
)


internal fun parseServerAddress(address: String?): TransferTarget? {
    val trimmed = address?.trim().orEmpty()
    if (trimmed.isEmpty()) return null

    val host: String
    val port: Int


    val firstColon = trimmed.indexOf(':')
    if (firstColon == -1) {
        host = trimmed
        port = DEFAULT_TRANSFER_PORT
    } else {
        if (trimmed.indexOf(':', firstColon + 1) != -1) return null
        host = trimmed.substring(0, firstColon).trim()
        port = parsePort(trimmed.substring(firstColon + 1)) ?: return null
    }


    if (host.isEmpty()) return null
    return TransferTarget(host, port)
}

private fun parsePort(rawPort: String): Int? {
    val trimmed = rawPort.trim()
    if (trimmed.isEmpty()) return null
    val parsed = trimmed.toIntOrNull() ?: return null
    return parsed.takeIf { it in 1..65535 }
}
