package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhbn {
    private static volatile int zza = 100;

    zzhbn() {
    }

    abstract Object zza(Object obj);

    abstract Object zzb();

    abstract Object zzc(Object obj);

    abstract void zzd(Object obj, int i3, int i4);

    abstract void zze(Object obj, int i3, long j3);

    abstract void zzf(Object obj, int i3, Object obj2);

    abstract void zzg(Object obj, int i3, zzgxp zzgxpVar);

    abstract void zzh(Object obj, int i3, long j3);

    abstract void zzi(Object obj);

    abstract void zzj(Object obj, Object obj2);

    final boolean zzk(Object obj, zzhav zzhavVar, int i3) throws IOException {
        int iZzd = zzhavVar.zzd();
        int i4 = iZzd >>> 3;
        int i5 = iZzd & 7;
        if (i5 == 0) {
            zzh(obj, i4, zzhavVar.zzl());
            return true;
        }
        if (i5 == 1) {
            zze(obj, i4, zzhavVar.zzk());
            return true;
        }
        if (i5 == 2) {
            zzg(obj, i4, zzhavVar.zzp());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw new zzgzl("Protocol message tag had invalid wire type.");
            }
            zzd(obj, i4, zzhavVar.zzf());
            return true;
        }
        Object objZzb = zzb();
        int i6 = i4 << 3;
        int i7 = i3 + 1;
        if (i7 >= zza) {
            throw new zzgzm("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zzhavVar.zzc() != Integer.MAX_VALUE && zzk(objZzb, zzhavVar, i7)) {
        }
        if ((i6 | 4) != zzhavVar.zzd()) {
            throw new zzgzm("Protocol message end-group tag did not match expected tag.");
        }
        zzf(obj, i4, zzc(objZzb));
        return true;
    }
}
