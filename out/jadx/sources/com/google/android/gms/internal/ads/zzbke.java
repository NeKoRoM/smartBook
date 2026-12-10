package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.json.C13467f5;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbke implements zzbjr {
    private final zzdwh zza;

    public zzbke(zzdwh zzdwhVar) {
        this.zza = zzdwhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final void zza(Object obj, Map map) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziX)).booleanValue()) {
            String str = (String) map.get("action");
            String str2 = (String) map.get("adUnitId");
            String str3 = (String) map.get("redirectUrl");
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                return;
            }
            String str4 = (String) map.get("format");
            if (str.equals("load") && !TextUtils.isEmpty(str4)) {
                this.zza.zzh(str2, str4, str3);
            } else if (str.equals(C13467f5.f100134u)) {
                this.zza.zzi(str2, str3);
            }
        }
    }
}
