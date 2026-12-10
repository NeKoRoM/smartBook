package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzfyu extends zzfyi {
    final /* synthetic */ zzfyx zza;
    private final Object zzb;
    private int zzc;

    zzfyu(zzfyx zzfyxVar, int i3) {
        this.zza = zzfyxVar;
        this.zzb = zzfyx.zzg(zzfyxVar, i3);
        this.zzc = i3;
    }

    private final void zza() {
        int i3 = this.zzc;
        if (i3 == -1 || i3 >= this.zza.size() || !zzfwn.zza(this.zzb, zzfyx.zzg(this.zza, this.zzc))) {
            this.zzc = this.zza.zzw(this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfyi, java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfyi, java.util.Map.Entry
    public final Object getValue() {
        Map mapZzl = this.zza.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.zzb);
        }
        zza();
        int i3 = this.zzc;
        if (i3 == -1) {
            return null;
        }
        return zzfyx.zzj(this.zza, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyi, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapZzl = this.zza.zzl();
        if (mapZzl != null) {
            return mapZzl.put(this.zzb, obj);
        }
        zza();
        int i3 = this.zzc;
        if (i3 == -1) {
            this.zza.put(this.zzb, obj);
            return null;
        }
        zzfyx zzfyxVar = this.zza;
        Object objZzj = zzfyx.zzj(zzfyxVar, i3);
        zzfyx.zzn(zzfyxVar, this.zzc, obj);
        return objZzj;
    }
}
