package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.CollectionUtils;
import com.json.C14170v8;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjy implements zzbjr {
    static final Map zza = CollectionUtils.mapOfKeyValueArrays(new String[]{"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});
    private final com.google.android.gms.ads.internal.zzb zzb;
    private final zzbse zzc;
    private final zzbsl zzd;

    public zzbjy(com.google.android.gms.ads.internal.zzb zzbVar, zzbse zzbseVar, zzbsl zzbslVar) {
        this.zzb = zzbVar;
        this.zzc = zzbseVar;
        this.zzd = zzbslVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfk zzcfkVar = (zzcfk) obj;
        int iIntValue = ((Integer) zza.get((String) map.get("a"))).intValue();
        int i3 = 6;
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                com.google.android.gms.ads.internal.zzb zzbVar = this.zzb;
                if (!zzbVar.zzc()) {
                    zzbVar.zzb(null);
                    return;
                }
                if (iIntValue == 1) {
                    this.zzc.zzb(map);
                    return;
                }
                if (iIntValue == 3) {
                    new zzbsh(zzcfkVar, map).zzb();
                    return;
                }
                if (iIntValue == 4) {
                    new zzbsb(zzcfkVar, map).zzc();
                    return;
                } else if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        this.zzc.zza(true);
                        return;
                    } else if (iIntValue != 7) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzi("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            this.zzd.zzc();
            return;
        }
        String str = (String) map.get("forceOrientation");
        boolean z2 = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean((String) map.get("allowOrientationChange")) : true;
        if (zzcfkVar == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("AdWebView is null");
            return;
        }
        if (C14170v8.h.f104131D.equalsIgnoreCase(str)) {
            i3 = 7;
        } else if (!C14170v8.h.f104129C.equalsIgnoreCase(str)) {
            i3 = z2 ? -1 : 14;
        }
        zzcfkVar.zzau(i3);
    }
}
