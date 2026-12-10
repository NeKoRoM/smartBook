package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgnb {
    private HashMap zza = new HashMap();

    public final zzgnd zza() {
        if (this.zza == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        zzgnd zzgndVar = new zzgnd(Collections.unmodifiableMap(this.zza), null);
        this.zza = null;
        return zzgndVar;
    }
}
