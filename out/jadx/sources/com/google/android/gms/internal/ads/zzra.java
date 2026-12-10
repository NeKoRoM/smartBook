package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes13.dex */
final class zzra implements zzpr {
    final /* synthetic */ zzrc zza;

    /* synthetic */ zzra(zzrc zzrcVar, zzrb zzrbVar) {
        this.zza = zzrcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zza(Exception exc) {
        zzdt.zzd("MediaCodecAudioRenderer", "Audio sink error", exc);
        this.zza.zzc.zzb(exc);
    }
}
