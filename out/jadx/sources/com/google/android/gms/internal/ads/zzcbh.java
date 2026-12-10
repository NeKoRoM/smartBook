package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzcbh implements Runnable {
    final /* synthetic */ zzcbj zza;

    zzcbh(zzcbj zzcbjVar) {
        this.zza = zzcbjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbj zzcbjVar = this.zza;
        if (zzcbjVar.zzq != null) {
            if (!zzcbjVar.zzr) {
                zzcbjVar.zzq.zzg();
                this.zza.zzr = true;
            }
            this.zza.zzq.zze();
        }
    }
}
