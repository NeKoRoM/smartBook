package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzdml {
    private final Executor zza;
    private final zzdmg zzb;

    public zzdml(Executor executor, zzdmg zzdmgVar) {
        this.zza = executor;
        this.zzb = zzdmgVar;
    }

    public final ListenableFuture zza(JSONObject jSONObject, String str) {
        ListenableFuture listenableFutureZzh;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray == null) {
            return zzgei.zzh(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject == null) {
                listenableFutureZzh = zzgei.zzh(null);
            } else {
                final String strOptString = jSONObjectOptJSONObject.optString("name");
                if (strOptString == null) {
                    listenableFutureZzh = zzgei.zzh(null);
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("type");
                    listenableFutureZzh = "string".equals(strOptString2) ? zzgei.zzh(new zzdmk(strOptString, jSONObjectOptJSONObject.optString("string_value"))) : "image".equals(strOptString2) ? zzgei.zzm(this.zzb.zze(jSONObjectOptJSONObject, "image_value"), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzdmi
                        @Override // com.google.android.gms.internal.ads.zzfwh
                        public final Object apply(Object obj) {
                            return new zzdmk(strOptString, (zzbfl) obj);
                        }
                    }, this.zza) : zzgei.zzh(null);
                }
            }
            arrayList.add(listenableFutureZzh);
        }
        return zzgei.zzm(zzgei.zzd(arrayList), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzdmj
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (zzdmk zzdmkVar : (List) obj) {
                    if (zzdmkVar != null) {
                        arrayList2.add(zzdmkVar);
                    }
                }
                return arrayList2;
            }
        }, this.zza);
    }
}
