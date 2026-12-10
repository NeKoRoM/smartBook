package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes12.dex */
final class zzhad {
    zzhad() {
    }

    public static final boolean zza(Object obj) {
        return !((zzhac) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzhac zzhacVarZzb = (zzhac) obj;
        zzhac zzhacVar = (zzhac) obj2;
        if (!zzhacVar.isEmpty()) {
            if (!zzhacVarZzb.zze()) {
                zzhacVarZzb = zzhacVarZzb.zzb();
            }
            zzhacVarZzb.zzd(zzhacVar);
        }
        return zzhacVarZzb;
    }
}
