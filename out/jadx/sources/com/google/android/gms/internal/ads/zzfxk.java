package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfxk {
    public static zzfxg zza(zzfxg zzfxgVar) {
        if ((zzfxgVar instanceof zzfxj) || (zzfxgVar instanceof zzfxh)) {
            return zzfxgVar;
        }
        return zzfxgVar instanceof Serializable ? new zzfxh(zzfxgVar) : new zzfxj(zzfxgVar);
    }
}
