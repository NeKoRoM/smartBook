package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes9.dex */
final class zzcbe implements Runnable {
    final /* synthetic */ zzcbj zza;

    zzcbe(zzcbj zzcbjVar) {
        this.zza = zzcbjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbj zzcbjVar = this.zza;
        if (zzcbjVar.zzq != null) {
            zzcbjVar.zzq.zzh();
        }
    }
}
