package com.smartbook.rs

import android.annotation.TargetApi
import android.content.Intent
import android.os.Build
import android.service.quicksettings.TileService

/**
 * Android Quick Settings tile mirroring SmartBook's `TranslateTileService`
 * to launch quick translation from the system shade.
 */
@TargetApi(Build.VERSION_CODES.N)
class TranslateTileService : TileService() {
    override fun onClick() {
        super.onClick()
        val intent = Intent(this, ContextTranslateActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            val pending = android.app.PendingIntent.getActivity(
                this,
                0,
                intent,
                android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE,
            )
            startActivityAndCollapse(pending)
        } else {
            @Suppress("DEPRECATION")
            startActivityAndCollapse(intent)
        }
    }
}
