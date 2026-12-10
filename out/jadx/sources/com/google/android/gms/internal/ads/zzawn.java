package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;

/* JADX INFO: loaded from: classes11.dex */
final class zzawn implements AppOpsManager.OnOpActiveChangedListener {
    final /* synthetic */ zzawo zza;

    zzawn(zzawo zzawoVar) {
        this.zza = zzawoVar;
    }

    @Override // android.app.AppOpsManager.OnOpActiveChangedListener
    public final void onOpActiveChanged(String str, int i3, String str2, boolean z2) {
        if (z2) {
            this.zza.zzb = System.currentTimeMillis();
            this.zza.zze = true;
            return;
        }
        zzawo zzawoVar = this.zza;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zzawoVar.zzc > 0) {
            zzawo zzawoVar2 = this.zza;
            if (jCurrentTimeMillis >= zzawoVar2.zzc) {
                zzawoVar2.zzd = jCurrentTimeMillis - zzawoVar2.zzc;
            }
        }
        this.zza.zze = false;
    }
}
