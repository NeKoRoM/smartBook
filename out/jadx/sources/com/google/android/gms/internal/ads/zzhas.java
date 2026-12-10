package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes12.dex */
final class zzhas {
    public static final /* synthetic */ int zza = 0;
    private static final zzhas zzb = new zzhas();
    private final ConcurrentMap zzd = new ConcurrentHashMap();
    private final zzhbc zzc = new zzhaa();

    private zzhas() {
    }

    public static zzhas zza() {
        return zzb;
    }

    public final zzhbb zzb(Class cls) {
        zzgzk.zzc(cls, "messageType");
        zzhbb zzhbbVarZza = (zzhbb) this.zzd.get(cls);
        if (zzhbbVarZza == null) {
            zzhbbVarZza = this.zzc.zza(cls);
            zzgzk.zzc(cls, "messageType");
            zzhbb zzhbbVar = (zzhbb) this.zzd.putIfAbsent(cls, zzhbbVarZza);
            if (zzhbbVar != null) {
                return zzhbbVar;
            }
        }
        return zzhbbVarZza;
    }
}
