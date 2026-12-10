package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzgmk {
    final Map zza = new HashMap();
    final Map zzb = new HashMap();

    private zzgmk() {
    }

    /* synthetic */ zzgmk(zzgml zzgmlVar) {
    }

    public final zzgmk zza(Enum r2, Object obj) {
        this.zza.put(r2, obj);
        this.zzb.put(obj, r2);
        return this;
    }

    public final zzgmm zzb() {
        return new zzgmm(Collections.unmodifiableMap(this.zza), Collections.unmodifiableMap(this.zzb), null);
    }
}
