package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C14207w8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdmg {
    private final Context zza;
    private final zzdlk zzb;
    private final zzavc zzc;
    private final VersionInfoParcel zzd;
    private final com.google.android.gms.ads.internal.zza zze;
    private final zzbbl zzf;
    private final Executor zzg;
    private final zzbfn zzh;
    private final zzdmy zzi;
    private final zzdpn zzj;
    private final ScheduledExecutorService zzk;
    private final zzdoi zzl;
    private final zzdsm zzm;
    private final zzflr zzn;
    private final zzedp zzo;
    private final zzeea zzp;
    private final zzffs zzq;

    public zzdmg(Context context, zzdlk zzdlkVar, zzavc zzavcVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzbbl zzbblVar, Executor executor, zzffo zzffoVar, zzdmy zzdmyVar, zzdpn zzdpnVar, ScheduledExecutorService scheduledExecutorService, zzdsm zzdsmVar, zzflr zzflrVar, zzedp zzedpVar, zzdoi zzdoiVar, zzeea zzeeaVar, zzffs zzffsVar) {
        this.zza = context;
        this.zzb = zzdlkVar;
        this.zzc = zzavcVar;
        this.zzd = versionInfoParcel;
        this.zze = zzaVar;
        this.zzf = zzbblVar;
        this.zzg = executor;
        this.zzh = zzffoVar.zzi;
        this.zzi = zzdmyVar;
        this.zzj = zzdpnVar;
        this.zzk = scheduledExecutorService;
        this.zzm = zzdsmVar;
        this.zzn = zzflrVar;
        this.zzo = zzedpVar;
        this.zzl = zzdoiVar;
        this.zzp = zzeeaVar;
        this.zzq = zzffsVar;
    }

    @Nullable
    public static final com.google.android.gms.ads.internal.client.zzez zzi(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("default_reason")) == null) {
            return null;
        }
        return zzr(jSONObjectOptJSONObject);
    }

    public static final List zzj(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        if (jSONObjectOptJSONObject == null) {
            return zzfzo.zzn();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("reasons");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzfzo.zzn();
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            com.google.android.gms.ads.internal.client.zzez zzezVarZzr = zzr(jSONArrayOptJSONArray.optJSONObject(i3));
            if (zzezVarZzr != null) {
                arrayList.add(zzezVarZzr);
            }
        }
        return zzfzo.zzl(arrayList);
    }

    private final com.google.android.gms.ads.internal.client.zzs zzk(int i3, int i4) {
        if (i3 == 0) {
            if (i4 == 0) {
                return com.google.android.gms.ads.internal.client.zzs.zzc();
            }
            i3 = 0;
        }
        return new com.google.android.gms.ads.internal.client.zzs(this.zza, new AdSize(i3, i4));
    }

    private static ListenableFuture zzl(ListenableFuture listenableFuture, Object obj) {
        final Object obj2 = null;
        return zzgei.zzf(listenableFuture, Exception.class, new zzgdp(obj2) { // from class: com.google.android.gms.internal.ads.zzdmc
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj3) {
                com.google.android.gms.ads.internal.util.zze.zzb("Error during loading assets.", (Exception) obj3);
                return zzgei.zzh(null);
            }
        }, zzcaj.zzf);
    }

    private static ListenableFuture zzm(boolean z2, final ListenableFuture listenableFuture, Object obj) {
        return z2 ? zzgei.zzn(listenableFuture, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdmd
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj2) {
                return obj2 != null ? listenableFuture : zzgei.zzg(new zzeiz(1, "Retrieve required value in native ad response failed."));
            }
        }, zzcaj.zzf) : zzl(listenableFuture, null);
    }

    private final ListenableFuture zzn(@Nullable JSONObject jSONObject, boolean z2) {
        if (jSONObject == null) {
            return zzgei.zzh(null);
        }
        final String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            return zzgei.zzh(null);
        }
        final double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        final int iOptInt = jSONObject.optInt("width", -1);
        final int iOptInt2 = jSONObject.optInt("height", -1);
        if (z2) {
            return zzgei.zzh(new zzbfl(null, Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2));
        }
        return zzm(jSONObject.optBoolean("require"), zzgei.zzm(this.zzb.zzb(strOptString, dOptDouble, zOptBoolean), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzdlu
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                return new zzbfl(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2);
            }
        }, this.zzg), null);
    }

    private final ListenableFuture zzo(@Nullable JSONArray jSONArray, boolean z2, boolean z3) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return zzgei.zzh(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = z3 ? jSONArray.length() : 1;
        for (int i3 = 0; i3 < length; i3++) {
            arrayList.add(zzn(jSONArray.optJSONObject(i3), z2));
        }
        return zzgei.zzm(zzgei.zzd(arrayList), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzdlz
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (zzbfl zzbflVar : (List) obj) {
                    if (zzbflVar != null) {
                        arrayList2.add(zzbflVar);
                    }
                }
                return arrayList2;
            }
        }, this.zzg);
    }

    private final ListenableFuture zzp(JSONObject jSONObject, zzfet zzfetVar, zzfew zzfewVar) {
        final ListenableFuture listenableFutureZzb = this.zzi.zzb(jSONObject.optString("base_url"), jSONObject.optString("html"), zzfetVar, zzfewVar, zzk(jSONObject.optInt("width", 0), jSONObject.optInt("height", 0)));
        return zzgei.zzn(listenableFutureZzb, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdlv
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) throws zzeiz {
                zzcfk zzcfkVar = (zzcfk) obj;
                if (zzcfkVar == null || zzcfkVar.zzq() == null) {
                    throw new zzeiz(1, "Retrieve video view in html5 ad response failed.");
                }
                return listenableFutureZzb;
            }
        }, zzcaj.zzf);
    }

    @Nullable
    private static Integer zzq(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Nullable
    private static final com.google.android.gms.ads.internal.client.zzez zzr(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("reason");
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new com.google.android.gms.ads.internal.client.zzez(strOptString, strOptString2);
    }

    final /* synthetic */ zzbfi zza(JSONObject jSONObject, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String strOptString = jSONObject.optString("text");
        Integer numZzq = zzq(jSONObject, "bg_color");
        Integer numZzq2 = zzq(jSONObject, "text_color");
        int iOptInt = jSONObject.optInt("text_size", -1);
        boolean zOptBoolean = jSONObject.optBoolean("allow_pub_rendering");
        int iOptInt2 = jSONObject.optInt("animation_ms", 1000);
        return new zzbfi(strOptString, list, numZzq, numZzq2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject.optInt("presentation_ms", 4000) + iOptInt2, this.zzh.zze, zOptBoolean);
    }

    final /* synthetic */ ListenableFuture zzb(com.google.android.gms.ads.internal.client.zzs zzsVar, zzfet zzfetVar, zzfew zzfewVar, String str, String str2, Object obj) throws Exception {
        zzcfk zzcfkVarZza = this.zzj.zza(zzsVar, zzfetVar, zzfewVar);
        final zzcan zzcanVarZza = zzcan.zza(zzcfkVarZza);
        zzdof zzdofVarZzb = this.zzl.zzb();
        zzcfkVarZza.zzN().zzU(zzdofVarZzb, zzdofVarZzb, zzdofVarZzb, zzdofVarZzb, zzdofVarZzb, false, null, new com.google.android.gms.ads.internal.zzb(this.zza, null, null), null, null, this.zzo, this.zzn, this.zzm, null, zzdofVarZzb, null, null, null, null);
        zzcfkVarZza.zzag("/getNativeAdViewSignals", zzbjq.zzs);
        zzcfkVarZza.zzag("/getNativeClickMeta", zzbjq.zzt);
        zzcfkVarZza.zzN().zzE(true);
        zzcfkVarZza.zzN().zzB(new zzcha() { // from class: com.google.android.gms.internal.ads.zzdly
            @Override // com.google.android.gms.internal.ads.zzcha
            public final void zza(boolean z2, int i3, String str3, String str4) {
                zzcan zzcanVar = zzcanVarZza;
                if (z2) {
                    zzcanVar.zzb();
                    return;
                }
                zzcanVar.zzd(new zzeiz(1, "Image Web View failed to load. Error code: " + i3 + ", Description: " + str3 + ", Failing URL: " + str4));
            }
        });
        zzcfkVarZza.zzae(str, str2, null);
        return zzcanVarZza;
    }

    final /* synthetic */ ListenableFuture zzc(String str, Object obj) throws Exception {
        com.google.android.gms.ads.internal.zzv.zzA();
        zzcfk zzcfkVarZza = zzcfx.zza(this.zza, zzche.zza(), "native-omid", false, false, this.zzc, null, this.zzd, null, null, this.zze, this.zzf, null, null, this.zzp, this.zzq);
        final zzcan zzcanVarZza = zzcan.zza(zzcfkVarZza);
        zzcfkVarZza.zzN().zzB(new zzcha() { // from class: com.google.android.gms.internal.ads.zzdma
            @Override // com.google.android.gms.internal.ads.zzcha
            public final void zza(boolean z2, int i3, String str2, String str3) {
                zzcanVarZza.zzb();
            }
        });
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfh)).booleanValue()) {
            zzcfkVarZza.loadData(Base64.encodeToString(str.getBytes(), 1), "text/html", "base64");
        } else {
            zzcfkVarZza.loadData(str, "text/html", C16907C.UTF8_NAME);
        }
        return zzcanVarZza;
    }

    public final ListenableFuture zzd(JSONObject jSONObject, String str) {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C14207w8.ATTRIBUTION);
        if (jSONObjectOptJSONObject == null) {
            return zzgei.zzh(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("images");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("image");
        if (jSONArrayOptJSONArray == null && jSONObjectOptJSONObject2 != null) {
            jSONArrayOptJSONArray = new JSONArray();
            jSONArrayOptJSONArray.put(jSONObjectOptJSONObject2);
        }
        return zzm(jSONObjectOptJSONObject.optBoolean("require"), zzgei.zzm(zzo(jSONArrayOptJSONArray, false, true), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzdmb
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                return this.zza.zza(jSONObjectOptJSONObject, (List) obj);
            }
        }, this.zzg), null);
    }

    public final ListenableFuture zze(JSONObject jSONObject, String str) {
        return zzn(jSONObject.optJSONObject(str), this.zzh.zzb);
    }

    public final ListenableFuture zzf(JSONObject jSONObject, String str) {
        zzbfn zzbfnVar = this.zzh;
        return zzo(jSONObject.optJSONArray("images"), zzbfnVar.zzb, zzbfnVar.zzd);
    }

    public final ListenableFuture zzg(JSONObject jSONObject, String str, final zzfet zzfetVar, final zzfew zzfewVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjH)).booleanValue()) {
            return zzgei.zzh(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzgei.zzh(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return zzgei.zzh(null);
        }
        final String strOptString = jSONObjectOptJSONObject.optString("base_url");
        final String strOptString2 = jSONObjectOptJSONObject.optString("html");
        final com.google.android.gms.ads.internal.client.zzs zzsVarZzk = zzk(jSONObjectOptJSONObject.optInt("width", 0), jSONObjectOptJSONObject.optInt("height", 0));
        if (TextUtils.isEmpty(strOptString2)) {
            return zzgei.zzh(null);
        }
        final ListenableFuture listenableFutureZzn = zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdlw
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzb(zzsVarZzk, zzfetVar, zzfewVar, strOptString, strOptString2, obj);
            }
        }, zzcaj.zze);
        return zzgei.zzn(listenableFutureZzn, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdlx
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) throws zzeiz {
                if (((zzcfk) obj) != null) {
                    return listenableFutureZzn;
                }
                throw new zzeiz(1, "Retrieve Web View from image ad response failed.");
            }
        }, zzcaj.zzf);
    }

    public final ListenableFuture zzh(JSONObject jSONObject, zzfet zzfetVar, zzfew zzfewVar) {
        ListenableFuture listenableFutureZza;
        JSONObject jSONObjectZzh = com.google.android.gms.ads.internal.util.zzbr.zzh(jSONObject, "html_containers", "instream");
        if (jSONObjectZzh != null) {
            return zzp(jSONObjectZzh, zzfetVar, zzfewVar);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject == null) {
            return zzgei.zzh(null);
        }
        String strOptString = jSONObjectOptJSONObject.optString("vast_xml");
        boolean z2 = false;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjG)).booleanValue() && jSONObjectOptJSONObject.has("html")) {
            z2 = true;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            if (!z2) {
                listenableFutureZza = this.zzi.zza(jSONObjectOptJSONObject);
            }
            return zzl(zzgei.zzo(listenableFutureZza, ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdR)).intValue(), TimeUnit.SECONDS, this.zzk), null);
        }
        if (!z2) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Required field 'vast_xml' or 'html' is missing");
            return zzgei.zzh(null);
        }
        listenableFutureZza = zzp(jSONObjectOptJSONObject, zzfetVar, zzfewVar);
        return zzl(zzgei.zzo(listenableFutureZza, ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdR)).intValue(), TimeUnit.SECONDS, this.zzk), null);
    }
}
