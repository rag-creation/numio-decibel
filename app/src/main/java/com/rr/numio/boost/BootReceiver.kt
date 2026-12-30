package com.rr.numio.boost

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.rr.numio.boost.engine.BoostPrefs
import com.rr.numio.boost.engine.BoostService

/** Turns the boost back on after a restart, if the user asked for that and it was on before. */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return
        val prefs = BoostPrefs(context)
        if (!prefs.startAfterReboot || !prefs.wasOn) return
        try {
            BoostService.startFromBoot(context)
        } catch (_: Exception) {
            // The phone refused the start; the user can still turn Decibel on by hand.
        }
    }
}
