package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes10.dex */
final class zzcbd implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcbj zzc;

    zzcbd(zzcbj zzcbjVar, String str, String str2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzcbjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbj zzcbjVar = this.zzc;
        if (zzcbjVar.zzq != null) {
            zzcbjVar.zzq.zzb(this.zza, this.zzb);
        }
    }
}
