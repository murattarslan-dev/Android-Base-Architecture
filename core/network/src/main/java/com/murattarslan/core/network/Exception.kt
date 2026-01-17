package com.murattarslan.core.network

class ApiFailure(code: Int? = null, message: String? = null) : Exception("$code, $message")
class ApiError(code: Int? = null, message: String? = null) : Exception("$code, $message")
class LocalError(message: String? = null) : Exception(message)
class LocalFailure(message: String? = null) : Exception(message)