package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zzclx implements zzclr {
    private final zzdvk zza;

    zzclx(zzdvk zzdvkVar) {
        this.zza = zzdvkVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // com.google.android.gms.internal.ads.zzclr
    public final void zza(Map map) {
        byte b3;
        String str = (String) map.get("gesture");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97520651) {
            if (iHashCode == 109399814 && str.equals("shake")) {
                b3 = 0;
            } else {
                b3 = -1;
            }
        } else if (str.equals("flick")) {
            b3 = 1;
        } else {
            b3 = -1;
        }
        if (b3 == 0) {
            this.zza.zzm(zzdvg.SHAKE);
        } else if (b3 != 1) {
            this.zza.zzm(zzdvg.NONE);
        } else {
            this.zza.zzm(zzdvg.FLICK);
        }
    }
}
