package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzcbc implements Runnable {
    final /* synthetic */ zzcbj zza;

    zzcbc(zzcbj zzcbjVar) {
        this.zza = zzcbjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbj zzcbjVar = this.zza;
        if (zzcbjVar.zzq != null) {
            zzcbjVar.zzq.zza();
        }
    }
}
