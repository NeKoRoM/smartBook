package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class zzgmm {
    private final Map zza;
    private final Map zzb;

    /* synthetic */ zzgmm(Map map, Map map2, zzgml zzgmlVar) {
        this.zza = map;
        this.zzb = map2;
    }

    public static zzgmk zza() {
        return new zzgmk(null);
    }

    public final Enum zzb(Object obj) throws GeneralSecurityException {
        Enum r2 = (Enum) this.zzb.get(obj);
        if (r2 != null) {
            return r2;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public final Object zzc(Enum r3) throws GeneralSecurityException {
        Object obj = this.zza.get(r3);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(r3)));
    }
}
