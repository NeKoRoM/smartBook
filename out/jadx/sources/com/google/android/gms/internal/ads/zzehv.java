package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.PlatformVersion;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C13371cr;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class zzehv implements zzehp {
    private final zzdhj zza;
    private final zzges zzb;
    private final zzdlr zzc;
    private final zzfgn zzd;
    private final zzdoi zze;
    private final zzdsh zzf;

    public zzehv(zzdhj zzdhjVar, zzges zzgesVar, zzdlr zzdlrVar, zzfgn zzfgnVar, zzdoi zzdoiVar, zzdsh zzdshVar) {
        this.zza = zzdhjVar;
        this.zzb = zzgesVar;
        this.zzc = zzdlrVar;
        this.zzd = zzfgnVar;
        this.zze = zzdoiVar;
        this.zzf = zzdshVar;
    }

    private final ListenableFuture zzg(final zzfff zzfffVar, final zzfet zzfetVar, final JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzck)).booleanValue()) {
            this.zzf.zza().putLong(zzdrv.RENDERING_WEBVIEW_CREATION_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzfgn zzfgnVar = this.zzd;
        zzdlr zzdlrVar = this.zzc;
        final ListenableFuture listenableFutureZza = zzfgnVar.zza();
        final ListenableFuture listenableFutureZza2 = zzdlrVar.zza(zzfffVar, zzfetVar, jSONObject);
        return zzgei.zzc(listenableFutureZza, listenableFutureZza2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzehq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc(listenableFutureZza2, listenableFutureZza, zzfffVar, zzfetVar, jSONObject);
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzefb
    public final ListenableFuture zza(final zzfff zzfffVar, final zzfet zzfetVar) {
        return zzgei.zzn(zzgei.zzn(this.zzd.zza(), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzehs
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zze(zzfetVar, (zzdoc) obj);
            }
        }, this.zzb), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzeht
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzf(zzfffVar, zzfetVar, (JSONArray) obj);
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzefb
    public final boolean zzb(zzfff zzfffVar, zzfet zzfetVar) {
        zzfey zzfeyVar = zzfetVar.zzs;
        return (zzfeyVar == null || zzfeyVar.zzc == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzdit zzc(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, zzfff zzfffVar, zzfet zzfetVar, JSONObject jSONObject) throws Exception {
        zzdiy zzdiyVar = (zzdiy) listenableFuture.get();
        zzdoc zzdocVar = (zzdoc) listenableFuture2.get();
        zzbce zzbceVar = zzbcn.zzck;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            this.zzf.zza().putLong(zzdrv.RENDERING_WEBVIEW_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzdiz zzdizVarZzd = this.zza.zzd(new zzcsg(zzfffVar, zzfetVar, null), new zzdjk(zzdiyVar), new zzdhw(jSONObject, zzdocVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
            this.zzf.zza().putLong(zzdrv.RENDERING_AD_COMPONENT_CREATION_END.zza(), jCurrentTimeMillis);
            this.zzf.zza().putLong(zzdrv.RENDERING_CONFIGURE_WEBVIEW_START.zza(), jCurrentTimeMillis);
        }
        zzdizVarZzd.zzh().zzb();
        zzdizVarZzd.zzi().zza(zzdocVar);
        zzdizVarZzd.zzg().zza(zzdiyVar.zzs());
        zzdizVarZzd.zzl().zza(this.zze, zzdiyVar.zzq());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            this.zzf.zza().putLong(zzdrv.RENDERING_CONFIGURE_WEBVIEW_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        return zzdizVarZzd.zza();
    }

    final /* synthetic */ ListenableFuture zzd(zzdoc zzdocVar, JSONObject jSONObject) throws Exception {
        this.zzd.zzb(zzgei.zzh(zzdocVar));
        if (jSONObject.optBoolean("success")) {
            return zzgei.zzh(jSONObject.getJSONObject("json").getJSONArray(AbstractC16378b.JSON_KEY_ADS));
        }
        throw new zzbnx("process json failed");
    }

    final /* synthetic */ ListenableFuture zze(zzfet zzfetVar, final zzdoc zzdocVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNonagon", true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzim)).booleanValue() && PlatformVersion.isAtLeastR()) {
            jSONObject.put("skipDeepLinkValidation", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(C13371cr.f99728n, zzfetVar.zzs.zzc);
        jSONObject2.put("sdk_params", jSONObject);
        return zzgei.zzn(zzdocVar.zzg("google.afma.nativeAds.preProcessJson", jSONObject2), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzehr
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzd(zzdocVar, (JSONObject) obj);
            }
        }, this.zzb);
    }

    final /* synthetic */ ListenableFuture zzf(zzfff zzfffVar, zzfet zzfetVar, JSONArray jSONArray) throws Exception {
        if (jSONArray.length() == 0) {
            return zzgei.zzg(new zzdwn(3));
        }
        if (zzfffVar.zza.zza.zzk <= 1) {
            return zzgei.zzm(zzg(zzfffVar, zzfetVar, jSONArray.getJSONObject(0)), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzehu
                @Override // com.google.android.gms.internal.ads.zzfwh
                public final Object apply(Object obj) {
                    return Collections.singletonList(zzgei.zzh((zzdit) obj));
                }
            }, this.zzb);
        }
        int length = jSONArray.length();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcl)).booleanValue()) {
            this.zzf.zzc("nsl", String.valueOf(length));
        }
        this.zzd.zzc(Math.min(length, zzfffVar.zza.zza.zzk));
        ArrayList arrayList = new ArrayList(zzfffVar.zza.zza.zzk);
        for (int i3 = 0; i3 < zzfffVar.zza.zza.zzk; i3++) {
            if (i3 < length) {
                arrayList.add(zzg(zzfffVar, zzfetVar, jSONArray.getJSONObject(i3)));
            } else {
                arrayList.add(zzgei.zzg(new zzdwn(3)));
            }
        }
        return zzgei.zzh(arrayList);
    }
}
