package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbjt implements zzbjr {
    private final zzbju zza;

    public zzbjt(zzbju zzbjuVar) {
        this.zza = zzbjuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfk zzcfkVar = (zzcfk) obj;
        boolean zEquals = "1".equals(map.get("transparentBackground"));
        boolean zEquals2 = "1".equals(map.get("blur"));
        float f3 = 0.0f;
        try {
            if (map.get("blurRadius") != null) {
                f3 = Float.parseFloat((String) map.get("blurRadius"));
            }
        } catch (NumberFormatException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Fail to parse float", e3);
        }
        this.zza.zzc(zEquals);
        this.zza.zzb(zEquals2, f3);
        zzcfkVar.zzay(zEquals);
    }
}
