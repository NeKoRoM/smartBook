package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzcdi implements Runnable {
    final /* synthetic */ zzcdj zza;

    zzcdi(zzcdj zzcdjVar) {
        this.zza = zzcdjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzv.zzz().zzc(this.zza);
    }
}
