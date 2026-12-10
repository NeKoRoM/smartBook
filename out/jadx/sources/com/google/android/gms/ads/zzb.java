package com.google.android.gms.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzb {
    public static int zza(AdSize adSize) {
        return adSize.zzb();
    }

    public static int zzb(AdSize adSize) {
        return adSize.zza();
    }

    public static AdSize zzc(int i3, int i4, String str) {
        return new AdSize(i3, i4, str);
    }

    public static AdSize zzd(int i3, int i4) {
        AdSize adSize = new AdSize(i3, i4);
        adSize.zze(true);
        adSize.zzc(i4);
        return adSize;
    }

    public static AdSize zze(int i3, int i4) {
        AdSize adSize = new AdSize(i3, i4);
        adSize.zzf(true);
        adSize.zzd(i4);
        return adSize;
    }

    public static boolean zzf(AdSize adSize) {
        return adSize.zzg();
    }

    public static boolean zzg(AdSize adSize) {
        return adSize.zzh();
    }

    public static boolean zzh(AdSize adSize) {
        return adSize.zzi();
    }
}
