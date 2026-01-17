package com.murattarslan.core.ui

import android.content.Context
import android.net.Uri
import coil.request.ImageRequest
import kotlinx.coroutines.Dispatchers

fun getImageRequest(capturedPhotoPath: Uri, context: Context): ImageRequest {
    return ImageRequest.Builder(context)
        .data(capturedPhotoPath)
        .crossfade(true)
        // Disk okuma işlemini açıkça IO thread'ine yönlendiriyoruz
        .dispatcher(Dispatchers.IO)
        .interceptorDispatcher(Dispatchers.IO)
        .fetcherDispatcher(Dispatchers.IO)
        .decoderDispatcher(Dispatchers.IO)
        .allowHardware(true)
        .build()
}