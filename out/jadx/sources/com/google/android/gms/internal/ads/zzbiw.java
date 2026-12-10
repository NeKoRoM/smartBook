package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final class zzbiw implements zzbjr {
    zzbiw() {
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject jSONObjectZza;
        zzcfk zzcfkVar = (zzcfk) obj;
        zzbfm zzbfmVarZzK = zzcfkVar.zzK();
        if (zzbfmVarZzK == null || (jSONObjectZza = zzbfmVarZzK.zza()) == null) {
            zzcfkVar.zze("nativeAdViewSignalsReady", new JSONObject());
        } else {
            zzcfkVar.zze("nativeAdViewSignalsReady", jSONObjectZza);
        }
    }
}
