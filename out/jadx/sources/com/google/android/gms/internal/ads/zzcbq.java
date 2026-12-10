package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes7.dex */
final class zzcbq implements Runnable {
    final /* synthetic */ zzcbt zza;

    zzcbq(zzcbt zzcbtVar) {
        this.zza = zzcbtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzK("surfaceCreated", new String[0]);
    }
}
