package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes14.dex */
@RequiresApi
final class zzqa {
    @DoNotInline
    public static zzoz zza(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z2) {
        if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return zzoz.zza;
        }
        zzox zzoxVar = new zzox();
        zzoxVar.zza(true);
        zzoxVar.zzc(z2);
        return zzoxVar.zzd();
    }
}
