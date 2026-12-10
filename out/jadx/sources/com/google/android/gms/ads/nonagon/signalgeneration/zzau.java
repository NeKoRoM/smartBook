package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbbs;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zzau {
    private final String zza;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    public final zzbbs.zza.EnumC28317zza zza() {
        byte b3;
        switch (this.zza) {
            case "NATIVE":
                b3 = 2;
                break;
            case "INTERSTITIAL":
                b3 = 1;
                break;
            case "REWARDED":
                b3 = 3;
                break;
            case "BANNER":
                b3 = 0;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            return zzbbs.zza.EnumC28317zza.BANNER;
        }
        if (b3 == 1) {
            return zzbbs.zza.EnumC28317zza.INTERSTITIAL;
        }
        if (b3 != 2) {
            return b3 != 3 ? zzbbs.zza.EnumC28317zza.AD_INITIATER_UNSPECIFIED : zzbbs.zza.EnumC28317zza.REWARD_BASED_VIDEO_AD;
        }
        return zzbbs.zza.EnumC28317zza.AD_LOADER;
    }

    public final String zzb() {
        return this.zza.toLowerCase(Locale.ROOT);
    }

    public final Set zzc() {
        HashSet hashSet = new HashSet();
        hashSet.add(this.zza.toLowerCase(Locale.ROOT));
        return hashSet;
    }
}
