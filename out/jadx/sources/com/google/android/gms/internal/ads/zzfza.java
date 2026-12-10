package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes12.dex */
final class zzfza extends zzfzd {
    zzfza() {
        super(null);
    }

    static final zzfzd zzf(int i3) {
        if (i3 < 0) {
            return zzfzd.zzb;
        }
        return i3 > 0 ? zzfzd.zzc : zzfzd.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfzd
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfzd
    public final zzfzd zzb(int i3, int i4) {
        return zzf(Integer.compare(i3, i4));
    }

    @Override // com.google.android.gms.internal.ads.zzfzd
    public final zzfzd zzc(Object obj, Object obj2, Comparator comparator) {
        return zzf(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.zzfzd
    public final zzfzd zzd(boolean z2, boolean z3) {
        return zzf(Boolean.compare(z2, z3));
    }

    @Override // com.google.android.gms.internal.ads.zzfzd
    public final zzfzd zze(boolean z2, boolean z3) {
        return zzf(Boolean.compare(z3, z2));
    }
}
