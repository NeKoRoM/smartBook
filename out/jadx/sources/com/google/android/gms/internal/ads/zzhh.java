package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.RequiresApi;
import androidx.media3.decoder.AbstractC2570c;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
final class zzhh {
    private final MediaCodec.CryptoInfo zza;
    private final MediaCodec.CryptoInfo.Pattern zzb = AbstractC2570c.m33394a(0, 0);

    /* synthetic */ zzhh(MediaCodec.CryptoInfo cryptoInfo, zzhi zzhiVar) {
        this.zza = cryptoInfo;
    }

    static /* bridge */ /* synthetic */ void zza(zzhh zzhhVar, int i3, int i4) {
        zzhhVar.zzb.set(i3, i4);
        zzhhVar.zza.setPattern(zzhhVar.zzb);
    }
}
