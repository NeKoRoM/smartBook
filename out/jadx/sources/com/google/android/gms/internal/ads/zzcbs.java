package com.google.android.gms.internal.ads;

import com.json.C13588if;

/* JADX INFO: loaded from: classes3.dex */
final class zzcbs implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcbt zzb;

    zzcbs(zzcbt zzcbtVar, boolean z2) {
        this.zza = z2;
        this.zzb = zzcbtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzK("windowVisibilityChanged", C13588if.f100689k, String.valueOf(this.zza));
    }
}
