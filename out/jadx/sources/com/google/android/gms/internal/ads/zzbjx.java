package com.google.android.gms.internal.ads;

import android.content.Context;
import com.json.C14170v8;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzbjx implements zzbjr {
    private final Context zza;
    private final Map zzb;

    public zzbjx(Context context, Map map) {
        this.zza = context;
        this.zzb = map;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    @Override // com.google.android.gms.internal.ads.zzbjr
    public final void zza(Object obj, Map map) {
        byte b3;
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(this.zza)) {
            String str = (String) map.get(C14170v8.h.f104181j0);
            String str2 = (String) map.get("eventId");
            int iHashCode = str.hashCode();
            if (iHashCode != 94399) {
                if (iHashCode != 94401) {
                    if (iHashCode == 94407 && str.equals("_ai")) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                } else if (str.equals("_ac")) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
            } else if (str.equals("_aa")) {
                b3 = 2;
            } else {
                b3 = -1;
            }
            if (b3 == 0) {
                com.google.android.gms.ads.internal.zzv.zzo().zzj(this.zza, str2, (Map) this.zzb.get("_ac"));
            } else if (b3 == 1) {
                com.google.android.gms.ads.internal.zzv.zzo().zzk(this.zza, str2, (Map) this.zzb.get("_ai"));
            } else if (b3 != 2) {
                com.google.android.gms.ads.internal.util.client.zzm.zzg("logScionEvent gmsg contained unsupported eventName");
            } else {
                com.google.android.gms.ads.internal.zzv.zzo().zzh(this.zza, str2);
            }
        }
    }
}
