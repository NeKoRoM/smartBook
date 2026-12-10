package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzgyh {
    static final zzgyh zza = new zzgyh(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc;
    private static volatile zzgyh zzd;
    private final Map zze;

    zzgyh() {
        this.zze = new HashMap();
    }

    zzgyh(boolean z2) {
        this.zze = Collections.emptyMap();
    }

    public static zzgyh zza() {
        int i3 = zzhas.zza;
        return zza;
    }

    public static zzgyh zzb() {
        zzgyh zzgyhVar = zzd;
        if (zzgyhVar != null) {
            return zzgyhVar;
        }
        synchronized (zzgyh.class) {
            try {
                zzgyh zzgyhVar2 = zzd;
                if (zzgyhVar2 != null) {
                    return zzgyhVar2;
                }
                int i3 = zzhas.zza;
                zzgyh zzgyhVarZzb = zzgyp.zzb(zzgyh.class);
                zzd = zzgyhVarZzb;
                return zzgyhVarZzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzgyv zzc(zzhai zzhaiVar, int i3) {
        return (zzgyv) this.zze.get(new zzgyg(zzhaiVar, i3));
    }
}
