package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzcbg implements Runnable {
    final /* synthetic */ zzcbj zza;

    zzcbg(zzcbj zzcbjVar) {
        this.zza = zzcbjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbj zzcbjVar = this.zza;
        if (zzcbjVar.zzq != null) {
            zzcbjVar.zzq.zzd();
            this.zza.zzq.zzi();
        }
    }
}
