package com.example.gismetioapp

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri

fun Context.openInBrowser(url: String) {
    val browserPackages = listOf(
        "com.android.chrome",
        "org.mozilla.firefox",
        "com.sec.android.app.sbrowser"
    )

    browserPackages.forEach { browserPackage ->
        val packageIntent = Intent(Intent.ACTION_VIEW, url.toUri()).apply {
            `package` = browserPackage
        }
        try {
            this.startActivity(packageIntent)
            return
        } catch (_: ActivityNotFoundException) {
        } catch (_: SecurityException) {
        }
    }

    val genericIntent = Intent(Intent.ACTION_VIEW, url.toUri())
    val chooser = Intent.createChooser(genericIntent, "Открыть через")
    try {
        this.startActivity(chooser)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, "На устройстве нет браузера", Toast.LENGTH_SHORT).show()
    } catch (_: SecurityException) {
        Toast.makeText(this, "Не удалось открыть браузер", Toast.LENGTH_SHORT).show()
    }
}