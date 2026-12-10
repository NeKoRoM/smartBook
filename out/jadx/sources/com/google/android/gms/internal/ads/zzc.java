package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
final class zzc {
    @DoNotInline
    public static void zza(AudioAttributes.Builder builder, int i3) {
        builder.setAllowedCapturePolicy(i3);
    }
}
