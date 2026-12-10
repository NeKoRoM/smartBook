package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@ParametersAreNonnullByDefault
public final class zzbkh implements zzbjr {
    private final Object zza = new Object();
    private final Map zzb = new HashMap();

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final void zza(Object obj, Map map) {
        String str = (String) map.get("id");
        String str2 = (String) map.get(C14170v8.f.f104067e);
        String str3 = (String) map.get("fail_reason");
        String str4 = (String) map.get("fail_stack");
        String str5 = (String) map.get("result");
        if (true == TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        String strConcat = TextUtils.isEmpty(str4) ? "" : "\n".concat(String.valueOf(str4));
        synchronized (this.zza) {
            try {
                zzbkg zzbkgVar = (zzbkg) this.zzb.remove(str);
                if (zzbkgVar == null) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Received result for unexpected method invocation: " + str);
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    zzbkgVar.zza(str3 + strConcat);
                    return;
                }
                if (str5 == null) {
                    zzbkgVar.zzb(null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    if (com.google.android.gms.ads.internal.util.zze.zzc()) {
                        com.google.android.gms.ads.internal.util.zze.zza("Result GMSG: " + jSONObject.toString(2));
                    }
                    zzbkgVar.zzb(jSONObject);
                } catch (JSONException e3) {
                    zzbkgVar.zza(e3.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ListenableFuture zzb(zzbmy zzbmyVar, String str, JSONObject jSONObject) {
        zzcao zzcaoVar = new zzcao();
        com.google.android.gms.ads.internal.zzv.zzq();
        String string = UUID.randomUUID().toString();
        zzc(string, new zzbkf(this, zzcaoVar));
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", string);
            jSONObject2.put("args", jSONObject);
            zzbmyVar.zzl(str, jSONObject2);
        } catch (Exception e3) {
            zzcaoVar.zzd(e3);
        }
        return zzcaoVar;
    }

    public final void zzc(String str, zzbkg zzbkgVar) {
        synchronized (this.zza) {
            this.zzb.put(str, zzbkgVar);
        }
    }
}
