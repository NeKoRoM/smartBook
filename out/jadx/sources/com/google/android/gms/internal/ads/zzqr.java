package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes14.dex */
final class zzqr implements zzpx {
    final /* synthetic */ zzqw zza;

    /* synthetic */ zzqr(zzqw zzqwVar, zzqv zzqvVar) {
        this.zza = zzqwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zza(long j3) {
        zzdt.zzf("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j3);
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zzb(long j3) {
        zzqw zzqwVar = this.zza;
        if (zzqwVar.zzo != null) {
            ((zzra) zzqwVar.zzo).zza.zzc.zzv(j3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zzc(long j3, long j4, long j5, long j6) {
        zzqw zzqwVar = this.zza;
        zzdt.zzf("DefaultAudioSink", "Spurious audio timestamp (frame position mismatch): " + j3 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + zzqwVar.zzL() + ", " + zzqwVar.zzM());
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zzd(long j3, long j4, long j5, long j6) {
        zzqw zzqwVar = this.zza;
        zzdt.zzf("DefaultAudioSink", "Spurious audio timestamp (system clock mismatch): " + j3 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + zzqwVar.zzL() + ", " + zzqwVar.zzM());
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zze(int i3, long j3) {
        zzqw zzqwVar = this.zza;
        if (zzqwVar.zzo != null) {
            ((zzra) this.zza.zzo).zza.zzc.zzx(i3, j3, SystemClock.elapsedRealtime() - zzqwVar.zzU);
        }
    }
}
