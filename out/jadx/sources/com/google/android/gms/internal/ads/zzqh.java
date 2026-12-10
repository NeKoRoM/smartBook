package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
final class zzqh {
    @DoNotInline
    public static void zza(AudioTrack audioTrack, @Nullable zzow zzowVar) {
        audioTrack.setPreferredDevice(zzowVar == null ? null : zzowVar.zza);
    }
}
