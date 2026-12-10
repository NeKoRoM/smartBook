package com.google.android.gms.internal.ads;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes7.dex */
final class zzfok implements Runnable {
    final /* synthetic */ zzfol zza;
    private final WebView zzb;

    zzfok(zzfol zzfolVar) {
        this.zza = zzfolVar;
        this.zzb = zzfolVar.zza;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }
}
