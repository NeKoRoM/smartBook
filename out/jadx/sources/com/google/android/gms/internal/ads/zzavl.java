package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes14.dex */
public final class zzavl extends zzats {
    public long zza;
    public long zzb;

    public zzavl() {
        this.zza = -1L;
        this.zzb = -1L;
    }

    public zzavl(String str) {
        this.zza = -1L;
        this.zzb = -1L;
        HashMap mapZza = zzats.zza(str);
        if (mapZza != null) {
            this.zza = ((Long) mapZza.get(0)).longValue();
            this.zzb = ((Long) mapZza.get(1)).longValue();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzats
    protected final HashMap zzb() {
        HashMap map = new HashMap();
        map.put(0, Long.valueOf(this.zza));
        map.put(1, Long.valueOf(this.zzb));
        return map;
    }
}
