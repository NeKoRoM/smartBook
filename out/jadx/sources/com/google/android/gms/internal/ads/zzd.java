package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
final class zzd {
    @DoNotInline
    public static void zza(AudioAttributes.Builder builder, int i3) {
        builder.setSpatializationBehavior(i3);
    }
}
