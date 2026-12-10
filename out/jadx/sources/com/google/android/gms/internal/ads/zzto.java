package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
final class zzto implements zzso {
    private final MediaCodec zza;

    public zzto(MediaCodec mediaCodec) {
        this.zza = mediaCodec;
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzd(int i3, int i4, int i5, long j3, int i6) {
        this.zza.queueInputBuffer(i3, 0, i5, j3, i6);
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zze(int i3, int i4, zzhj zzhjVar, long j3, int i5) {
        this.zza.queueSecureInputBuffer(i3, 0, zzhjVar.zza(), j3, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzf(Bundle bundle) {
        this.zza.setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzg() {
    }

    @Override // com.google.android.gms.internal.ads.zzso
    public final void zzh() {
    }
}
