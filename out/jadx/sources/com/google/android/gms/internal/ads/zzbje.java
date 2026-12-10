package com.google.android.gms.internal.ads;

import com.json.mediationsdk.metadata.C13781a;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzbje implements zzbjr {
    zzbje() {
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfk zzcfkVar = (zzcfk) obj;
        try {
            String str = (String) map.get("enabled");
            if (!zzfwa.zzc(C13781a.f101796g, str) && !zzfwa.zzc("false", str)) {
                return;
            }
            zzfti.zza(zzcfkVar.getContext()).zzb(Boolean.parseBoolean(str));
        } catch (IOException e3) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
        }
    }
}
