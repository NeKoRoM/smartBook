package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes13.dex */
final class zzcbf implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzcbj zzc;

    zzcbf(zzcbj zzcbjVar, int i3, int i4) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = zzcbjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbj zzcbjVar = this.zzc;
        if (zzcbjVar.zzq != null) {
            zzcbjVar.zzq.zzj(this.zza, this.zzb);
        }
    }
}
