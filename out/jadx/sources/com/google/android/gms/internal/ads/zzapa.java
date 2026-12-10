package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes13.dex */
final class zzapa implements Runnable {
    final /* synthetic */ zzapp zza;
    final /* synthetic */ zzapb zzb;

    zzapa(zzapb zzapbVar, zzapp zzappVar) {
        this.zza = zzappVar;
        this.zzb = zzapbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zzc.put(this.zza);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
