package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class zzcfy implements Runnable {
    public final /* synthetic */ zzcfk zza;

    public /* synthetic */ zzcfy(zzcfk zzcfkVar) {
        this.zza = zzcfkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.destroy();
    }
}
