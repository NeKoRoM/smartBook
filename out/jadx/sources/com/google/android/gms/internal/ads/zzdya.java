package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C13371cr;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class zzdya {
    private final zzchk zza;
    private final Context zzb;
    private final VersionInfoParcel zzc;
    private final zzffo zzd;
    private final Executor zze;
    private final String zzf;
    private final zzfkl zzg;
    private final zzdsh zzh;
    private final Object zzi = new Object();

    public zzdya(zzchk zzchkVar, Context context, VersionInfoParcel versionInfoParcel, zzffo zzffoVar, Executor executor, String str, zzfkl zzfklVar, zzdsh zzdshVar) {
        this.zza = zzchkVar;
        this.zzb = context;
        this.zzc = versionInfoParcel;
        this.zzd = zzffoVar;
        this.zze = executor;
        this.zzf = str;
        this.zzg = zzfklVar;
        zzchkVar.zzx();
        this.zzh = zzdshVar;
    }

    private final ListenableFuture zzc(final String str, final String str2) {
        zzfka zzfkaVarZza = zzfjz.zza(this.zzb, 11);
        zzfkaVarZza.zzi();
        zzboi zzboiVarZza = com.google.android.gms.ads.internal.zzv.zzg().zza(this.zzb, this.zzc, this.zza.zzz());
        zzboc zzbocVar = zzbof.zza;
        final zzbny zzbnyVarZza = zzboiVarZza.zza("google.afma.response.normalize", zzbocVar, zzbocVar);
        ListenableFuture listenableFutureZzn = zzgei.zzn(zzgei.zzn(zzgei.zzn(zzgei.zzh(""), new zzgdp(this) { // from class: com.google.android.gms.internal.ads.zzdxx
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str3 = str;
                String str4 = str2;
                try {
                    jSONObject3.put("headers", new JSONObject());
                    jSONObject3.put("body", str3);
                    jSONObject2.put("base_url", "");
                    jSONObject2.put("signals", new JSONObject(str4));
                    jSONObject.put("request", jSONObject2);
                    jSONObject.put(C13371cr.f99728n, jSONObject3);
                    jSONObject.put("flags", new JSONObject());
                    return zzgei.zzh(jSONObject);
                } catch (JSONException e3) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e3.getCause())));
                }
            }
        }, this.zze), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdxy
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzbnyVarZza.zzb((JSONObject) obj);
            }
        }, this.zze), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdxz
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzb((JSONObject) obj);
            }
        }, this.zze);
        zzfkk.zza(listenableFutureZzn, this.zzg, zzfkaVarZza);
        return listenableFutureZzn;
    }

    private final String zzd(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzf));
            }
            return jSONObject.toString();
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to update the ad types for rendering. ".concat(e3.toString()));
            return str;
        }
    }

    private static final String zze(String str) {
        try {
            return new JSONObject(str).optString(CommonUrlParts.REQUEST_ID, "");
        } catch (JSONException unused) {
            return "";
        }
    }

    private static final String zzf(String str, String str2, String str3, zzdsh zzdshVar) {
        Boolean bool;
        if (!TextUtils.isEmpty(str3)) {
            try {
                bool = new JSONObject(str3).optString("is_gbid").equals(C13781a.f101796g) ? Boolean.TRUE : Boolean.FALSE;
            } catch (JSONException unused) {
            }
            if (bool.booleanValue()) {
                int iLastIndexOf = str.lastIndexOf(C14170v8.i.f104244c);
                String string = null;
                String strSubstring = iLastIndexOf != -1 ? str.substring(0, iLastIndexOf) : null;
                if (!TextUtils.isEmpty(strSubstring)) {
                    try {
                        byte[] bArrDecode = Base64.decode(strSubstring, 11);
                        byte[] bytes = str2.getBytes(C16907C.UTF8_NAME);
                        try {
                            string = new JSONObject(str3).getString("arek");
                        } catch (JSONException e3) {
                            com.google.android.gms.ads.internal.util.zze.zza("Failed to get key from QueryJSONMap".concat(e3.toString()));
                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "CryptoUtils.getKeyFromQueryJsonMap");
                        }
                        return zzfgd.zzb(bArrDecode, bytes, string, zzdshVar);
                    } catch (UnsupportedEncodingException e4) {
                        com.google.android.gms.ads.internal.util.zze.zza("Failed to decode the adResponse. ".concat(e4.toString()));
                        com.google.android.gms.ads.internal.zzv.zzp().zzw(e4, "PreloadedLoader.decryptAdResponseIfNecessary");
                    }
                }
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0134 A[Catch: all -> 0x0086, TryCatch #2 {, blocks: (B:20:0x0063, B:22:0x007f, B:26:0x0089, B:27:0x008e, B:29:0x0099, B:32:0x00a3, B:36:0x00c7, B:38:0x00dc, B:39:0x00ef, B:35:0x00b1, B:40:0x00fc, B:43:0x0119, B:45:0x011f, B:46:0x012c, B:48:0x012e, B:51:0x0137, B:50:0x0134), top: B:82:0x0063, inners: #0 }] */
    public final ListenableFuture zza() {
        String strZzb;
        String strOptString;
        String strZzf = this.zzd.zzd.zzx;
        if (!TextUtils.isEmpty(strZzf)) {
            String strZze = zze(strZzf);
            zzbce zzbceVar = zzbcn.zzgT;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue() && strZze.isEmpty()) {
                int iLastIndexOf = strZzf.lastIndexOf("&request_id=");
                strZze = iLastIndexOf != -1 ? strZzf.substring(iLastIndexOf + 12) : "";
            }
            if (TextUtils.isEmpty(strZze)) {
                return zzgei.zzg(new zzeiz(15, "Invalid ad string."));
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhj)).booleanValue()) {
                synchronized (this.zzi) {
                    com.google.android.gms.ads.nonagon.signalgeneration.zzq zzqVarZzo = this.zza.zzo();
                    strZzb = zzqVarZzo.zzb(strZze, this.zzh);
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
                        strZzf = zzf(strZzf, strZze, strZzb, this.zzh);
                    }
                    try {
                        strOptString = new JSONObject(strZzf).optString("render_id", "");
                    } catch (JSONException unused) {
                        strOptString = "";
                    }
                    String str = null;
                    int i3 = 0;
                    if (!TextUtils.isEmpty(strOptString)) {
                        String str2 = "";
                        try {
                            str2 = new String(Base64.decode(strOptString, 0), StandardCharsets.UTF_8);
                        } catch (IllegalArgumentException e3) {
                            com.google.android.gms.ads.internal.util.zze.zza("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(strOptString)));
                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "PreloadedLoader.decodeRenderId");
                        }
                        List listZze = zzfxd.zzb(zzfwf.zzc(':')).zze(str2);
                        if (listZze.size() == 2) {
                            str = (String) listZze.get(0);
                            i3 = Integer.parseInt((String) listZze.get(1));
                        } else {
                            com.google.android.gms.ads.internal.util.zze.zza("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(strOptString)));
                        }
                    }
                    Pair pair = new Pair(str, Integer.valueOf(i3));
                    String str3 = (String) pair.first;
                    int iIntValue = ((Integer) pair.second).intValue();
                    if (TextUtils.isEmpty(str3) || iIntValue <= 0) {
                        zzqVarZzo.zzf(strZze);
                    } else {
                        if (zzqVarZzo.zzh(strZze, str3)) {
                            return zzgei.zzg(new zzeiz(10, "The ad has already been shown."));
                        }
                        if (!zzqVarZzo.zzg(strZze, str3, iIntValue)) {
                            zzqVarZzo.zzf(strZze);
                        }
                    }
                }
            } else {
                strZzb = this.zza.zzo().zzb(strZze, this.zzh);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
                    strZzf = zzf(strZzf, strZze, strZzb, this.zzh);
                }
            }
            if (!TextUtils.isEmpty(strZzb)) {
                return zzc(strZzf, zzd(strZzb));
            }
        }
        com.google.android.gms.ads.internal.client.zzc zzcVar = this.zzd.zzd.zzs;
        if (zzcVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgL)).booleanValue()) {
                String str4 = zzcVar.zza;
                String str5 = zzcVar.zzb;
                String strZze2 = zze(str4);
                String strZze3 = zze(str5);
                if (TextUtils.isEmpty(strZze3) || !strZze2.equals(strZze3)) {
                    this.zzh.zzb().put("ridmm", C13781a.f101796g);
                } else {
                    this.zza.zzo().zzf(strZze2);
                    this.zzh.zzb().put(CommonUrlParts.REQUEST_ID, strZze2);
                }
            }
            return zzc(zzcVar.zza, zzd(zzcVar.zzb));
        }
        return zzgei.zzg(new zzeiz(14, "Mismatch request IDs."));
    }

    final /* synthetic */ ListenableFuture zzb(JSONObject jSONObject) throws Exception {
        return zzgei.zzh(new zzfff(new zzffc(this.zzd), zzffe.zza(new StringReader(jSONObject.toString()), null)));
    }
}
