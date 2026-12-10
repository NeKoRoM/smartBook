package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C14170v8;
import com.json.C14207w8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zzdlr {
    private final zzges zza;
    private final zzdmg zzb;
    private final zzdml zzc;

    public zzdlr(zzges zzgesVar, zzdmg zzdmgVar, zzdml zzdmlVar) {
        this.zza = zzgesVar;
        this.zzb = zzdmgVar;
        this.zzc = zzdmlVar;
    }

    public final ListenableFuture zza(final zzfff zzfffVar, final zzfet zzfetVar, final JSONObject jSONObject) {
        final ListenableFuture listenableFutureZzh;
        JSONObject jSONObjectOptJSONObject;
        ListenableFuture listenableFutureZzh2;
        final ListenableFuture listenableFutureZzb = this.zza.zzb(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzdlm
            @Override // java.util.concurrent.Callable
            public final Object call() throws zzeiz {
                zzdiy zzdiyVar = new zzdiy();
                JSONObject jSONObject2 = jSONObject;
                zzdiyVar.zzaa(jSONObject2.optInt("template_id", -1));
                zzdiyVar.zzK(jSONObject2.optString("custom_template_id"));
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("omid_settings");
                String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("omid_partner_name") : null;
                zzfff zzfffVar2 = zzfffVar;
                zzdiyVar.zzV(strOptString);
                zzffo zzffoVar = zzfffVar2.zza.zza;
                if (!zzffoVar.zzg.contains(Integer.toString(zzdiyVar.zzc()))) {
                    throw new zzeiz(1, "Invalid template ID: " + zzdiyVar.zzc());
                }
                if (zzdiyVar.zzc() == 3) {
                    if (zzdiyVar.zzA() == null) {
                        throw new zzeiz(1, "No custom template id for custom template ad response.");
                    }
                    if (!zzffoVar.zzh.contains(zzdiyVar.zzA())) {
                        throw new zzeiz(1, "Unexpected custom template id in the response.");
                    }
                }
                zzfet zzfetVar2 = zzfetVar;
                zzdiyVar.zzY(jSONObject2.optDouble(CampaignEx.JSON_KEY_STAR, -1.0d));
                String strOptString2 = jSONObject2.optString("headline", null);
                if (zzfetVar2.zzM) {
                    com.google.android.gms.ads.internal.zzv.zzq();
                    strOptString2 = com.google.android.gms.ads.internal.util.zzs.zzy() + " : " + strOptString2;
                }
                zzdiyVar.zzZ("headline", strOptString2);
                zzdiyVar.zzZ("body", jSONObject2.optString("body", null));
                zzdiyVar.zzZ("call_to_action", jSONObject2.optString("call_to_action", null));
                zzdiyVar.zzZ("store", jSONObject2.optString("store", null));
                zzdiyVar.zzZ("price", jSONObject2.optString("price", null));
                zzdiyVar.zzZ(C14170v8.h.f104136F0, jSONObject2.optString(C14170v8.h.f104136F0, null));
                return zzdiyVar;
            }
        });
        final ListenableFuture listenableFutureZzf = this.zzb.zzf(jSONObject, "images");
        zzfew zzfewVar = zzfffVar.zzb.zzb;
        zzdmg zzdmgVar = this.zzb;
        final ListenableFuture listenableFutureZzg = zzdmgVar.zzg(jSONObject, "images", zzfetVar, zzfewVar);
        final ListenableFuture listenableFutureZze = zzdmgVar.zze(jSONObject, "secondary_image");
        final ListenableFuture listenableFutureZze2 = zzdmgVar.zze(jSONObject, "app_icon");
        final ListenableFuture listenableFutureZzd = zzdmgVar.zzd(jSONObject, C14207w8.ATTRIBUTION);
        final ListenableFuture listenableFutureZzh3 = this.zzb.zzh(jSONObject, zzfetVar, zzfffVar.zzb.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzmF)).booleanValue() && ((Integer) Optional.ofNullable(jSONObject.optJSONObject("video")).map(new Function() { // from class: com.google.android.gms.internal.ads.zzdln
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((JSONObject) obj).optJSONArray("flags");
            }
        }).map(new Function() { // from class: com.google.android.gms.internal.ads.zzdlo
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject2.optString(C14170v8.h.f104159W).equals("afma_video_player_type")) {
                        return jSONObjectOptJSONObject2.optString("value");
                    }
                }
                return null;
            }
        }).map(new Function() { // from class: com.google.android.gms.internal.ads.zzdlp
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(Integer.parseInt((String) obj));
            }
        }).orElse(0)).intValue() == 3) {
            zzdmg zzdmgVar2 = this.zzb;
            zzcao zzcaoVar = new zzcao();
            zzgei.zzr(listenableFutureZzh3, new zzdmf(zzdmgVar2, zzcaoVar), zzcaj.zze);
            listenableFutureZzh = zzcaoVar;
        } else {
            listenableFutureZzh = zzgei.zzh(new Bundle());
        }
        final ListenableFuture listenableFutureZza = this.zzc.zza(jSONObject, "custom_assets");
        final zzdmg zzdmgVar3 = this.zzb;
        if (jSONObject.optBoolean("enable_omid") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings")) != null) {
            final String strOptString = jSONObjectOptJSONObject.optString("omid_html");
            listenableFutureZzh2 = TextUtils.isEmpty(strOptString) ? zzgei.zzh(null) : zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdlt
                @Override // com.google.android.gms.internal.ads.zzgdp
                public final ListenableFuture zza(Object obj) {
                    return zzdmgVar3.zzc(strOptString, obj);
                }
            }, zzcaj.zze);
        } else {
            listenableFutureZzh2 = zzgei.zzh(null);
        }
        final ListenableFuture listenableFuture = listenableFutureZzh2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(listenableFutureZzb);
        arrayList.add(listenableFutureZzf);
        arrayList.add(listenableFutureZzg);
        arrayList.add(listenableFutureZze);
        arrayList.add(listenableFutureZze2);
        arrayList.add(listenableFutureZzd);
        arrayList.add(listenableFutureZzh3);
        arrayList.add(listenableFutureZzh);
        arrayList.add(listenableFutureZza);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfk)).booleanValue()) {
            arrayList.add(listenableFuture);
        }
        return zzgei.zza(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdlq
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                zzdiy zzdiyVar = (zzdiy) listenableFutureZzb.get();
                zzdiyVar.zzP((List) listenableFutureZzf.get());
                zzdiyVar.zzM((zzbfy) listenableFutureZze2.get());
                zzdiyVar.zzQ((zzbfy) listenableFutureZze.get());
                zzdiyVar.zzJ((zzbfr) listenableFutureZzd.get());
                JSONObject jSONObject2 = jSONObject;
                zzdiyVar.zzS(zzdmg.zzj(jSONObject2));
                zzdiyVar.zzL(zzdmg.zzi(jSONObject2));
                zzcfk zzcfkVar = (zzcfk) listenableFutureZzh3.get();
                if (zzcfkVar != null) {
                    zzdiyVar.zzad(zzcfkVar);
                    zzdiyVar.zzac(zzcfkVar.zzF());
                    zzdiyVar.zzab(zzcfkVar.zzq());
                }
                ListenableFuture listenableFuture2 = listenableFutureZzh;
                ListenableFuture listenableFuture3 = listenableFutureZzg;
                zzdiyVar.zzd().putAll((Bundle) listenableFuture2.get());
                zzcfk zzcfkVar2 = (zzcfk) listenableFuture3.get();
                if (zzcfkVar2 != null) {
                    zzdiyVar.zzO(zzcfkVar2);
                    zzdiyVar.zzae(zzcfkVar2.zzF());
                }
                ListenableFuture listenableFuture4 = listenableFuture;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfk)).booleanValue()) {
                    zzdiyVar.zzU(listenableFuture4);
                    zzdiyVar.zzX(new zzcao());
                } else {
                    zzcfk zzcfkVar3 = (zzcfk) listenableFuture4.get();
                    if (zzcfkVar3 != null) {
                        zzdiyVar.zzT(zzcfkVar3);
                    }
                }
                for (zzdmk zzdmkVar : (List) listenableFutureZza.get()) {
                    if (zzdmkVar.zza != 1) {
                        zzdiyVar.zzN(zzdmkVar.zzb, zzdmkVar.zzd);
                    } else {
                        zzdiyVar.zzZ(zzdmkVar.zzb, zzdmkVar.zzc);
                    }
                }
                return zzdiyVar;
            }
        }, this.zza);
    }
}
