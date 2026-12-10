package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
final class zzaag {
    @DoNotInline
    public static boolean zza(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || !display.isHdr()) {
            return false;
        }
        for (int i3 : display.getHdrCapabilities().getSupportedHdrTypes()) {
            if (i3 == 1) {
                return true;
            }
        }
        return false;
    }
}
