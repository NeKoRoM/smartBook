package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzapn implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzapp zzc;

    zzapn(zzapp zzappVar, String str, long j3) {
        this.zza = str;
        this.zzb = j3;
        this.zzc = zzappVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zza(this.zza, this.zzb);
        zzapp zzappVar = this.zzc;
        zzappVar.zza.zzb(zzappVar.toString());
    }
}
