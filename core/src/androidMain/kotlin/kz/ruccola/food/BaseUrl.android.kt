package kz.ruccola.food

import android.os.Build

actual val BASE_URL: String =
    if (Build.HARDWARE == "ranchu") "http://10.0.2.2:8080" else "http://localhost:8080"
