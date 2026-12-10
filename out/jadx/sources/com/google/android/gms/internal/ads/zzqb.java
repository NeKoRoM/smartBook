package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes14.dex */
@RequiresApi
final class zzqb {
    @DoNotInline
    public static zzoz zza(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z2) {
        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return zzoz.zza;
        }
        zzox zzoxVar = new zzox();
        boolean z3 = false;
        if (zzen.zza > 32 && playbackOffloadSupport == 2) {
            z3 = true;
        }
        zzoxVar.zza(true);
        zzoxVar.zzb(z3);
        zzoxVar.zzc(z2);
        return zzoxVar.zzd();
    }
}
