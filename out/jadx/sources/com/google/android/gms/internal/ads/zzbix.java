package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
final class zzbix implements zzbjr {
    zzbix() {
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject jSONObjectZzb;
        zzcfk zzcfkVar = (zzcfk) obj;
        zzbfm zzbfmVarZzK = zzcfkVar.zzK();
        if (zzbfmVarZzK == null || (jSONObjectZzb = zzbfmVarZzK.zzb()) == null) {
            zzcfkVar.zze("nativeClickMetaReady", new JSONObject());
        } else {
            zzcfkVar.zze("nativeClickMetaReady", jSONObjectZzb);
        }
    }
}
