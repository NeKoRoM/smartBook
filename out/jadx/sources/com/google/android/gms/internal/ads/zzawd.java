package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes14.dex */
final class zzawd implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzawf zzb;

    zzawd(zzawf zzawfVar, int i3, boolean z2) {
        this.zza = i3;
        this.zzb = zzawfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzata zzataVarZza;
        int i3 = this.zza;
        zzawf zzawfVar = this.zzb;
        if (i3 > 0) {
            try {
                Thread.sleep(i3 * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            PackageInfo packageInfo = zzawfVar.zza.getPackageManager().getPackageInfo(zzawfVar.zza.getPackageName(), 0);
            Context context = zzawfVar.zza;
            zzataVarZza = zzfpx.zza(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
        } catch (Throwable unused2) {
            zzataVarZza = null;
        }
        this.zzb.zzm = zzataVarZza;
        if (this.zza < 4) {
            if (zzataVarZza != null && zzataVarZza.zzaj() && !zzataVarZza.zzh().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzataVarZza.zzak() && zzataVarZza.zzf().zzg() && zzataVarZza.zzf().zza() != -2) {
                return;
            }
            this.zzb.zzo(this.zza + 1, true);
        }
    }
}
