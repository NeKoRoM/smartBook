package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class zzbkj implements zzbjr {
    private final zzbki zza;

    public zzbkj(zzbki zzbkiVar) {
        this.zza = zzbkiVar;
    }

    public static void zzb(zzcfk zzcfkVar, zzbki zzbkiVar) {
        zzcfkVar.zzag("/reward", new zzbkj(zzbkiVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final void zza(Object obj, Map map) {
        String str = (String) map.get("action");
        if (!"grant".equals(str)) {
            if ("video_start".equals(str)) {
                this.zza.zzc();
                return;
            } else {
                if ("video_complete".equals(str)) {
                    this.zza.zzb();
                    return;
                }
                return;
            }
        }
        zzbwv zzbwvVar = null;
        try {
            int i3 = Integer.parseInt((String) map.get("amount"));
            String str2 = (String) map.get("type");
            if (!TextUtils.isEmpty(str2)) {
                zzbwvVar = new zzbwv(str2, i3);
            }
        } catch (NumberFormatException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to parse reward amount.", e3);
        }
        this.zza.zza(zzbwvVar);
    }
}
