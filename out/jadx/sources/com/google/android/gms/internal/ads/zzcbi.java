package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes7.dex */
final class zzcbi implements Runnable {
    final /* synthetic */ zzcbj zza;

    zzcbi(zzcbj zzcbjVar) {
        this.zza = zzcbjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbj zzcbjVar = this.zza;
        if (zzcbjVar.zzq != null) {
            zzcbjVar.zzq.zzd();
        }
    }
}
