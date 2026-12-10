package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.webkit.WebViewFeature;
import com.json.C14170v8;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class zzdrt implements zzczj, zzcya, zzcwp, zzdex {
    private final zzdsh zza;
    private final zzdsr zzb;

    public zzdrt(zzdsh zzdshVar, zzdsr zzdsrVar) {
        this.zza = zzdshVar;
        this.zzb = zzdsrVar;
    }

    private final void zzc(@Nullable Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            long j3 = bundle.getLong(str);
            if (j3 >= 0) {
                this.zza.zzc(str, String.valueOf(j3));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzd(Bundle bundle, zzfzo zzfzoVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzci)).booleanValue() || bundle == null) {
            return;
        }
        bundle.putLong(zzdrv.PUBLIC_API_CALLBACK.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        this.zza.zzc("ls", true != bundle.getBoolean("ls") ? "0" : "1");
        int size = zzfzoVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            zzdrw zzdrwVar = (zzdrw) zzfzoVar.get(i3);
            long j3 = bundle.getLong(zzdrwVar.zza().zza(), -1L);
            long j4 = bundle.getLong(zzdrwVar.zzb().zza(), -1L);
            if (j3 > 0 && j4 > 0) {
                this.zza.zzc(zzdrwVar.zzc(), String.valueOf(j4 - j3));
            }
        }
        zzc(bundle.getBundle("client_sig_latency_key"));
        zzc(bundle.getBundle("gms_sig_latency_key"));
    }

    @Override // com.google.android.gms.internal.ads.zzcwp
    public final void zzdB(com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza.zzb().put("action", "ftl");
        this.zza.zzc("ftl", String.valueOf(zzeVar.zza));
        this.zza.zzc("ed", zzeVar.zzc);
        this.zzb.zzf(this.zza.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzczj
    public final void zzdn(zzbvx zzbvxVar) {
        this.zza.zze(zzbvxVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzczj
    public final void zzdo(zzfff zzfffVar) {
        this.zza.zzd(zzfffVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zze(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbd zzbdVar) {
        String str;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgO)).booleanValue()) {
            if (zzbdVar == null) {
                this.zza.zzb().put("action", "sgs");
                this.zza.zzb().put(CommonUrlParts.REQUEST_ID, "-1");
                this.zzb.zzf(this.zza.zzb());
                return;
            }
            zzbvx zzbvxVar = zzbdVar.zzc;
            if (zzbvxVar != null) {
                zzd(zzbvxVar.zzm, zzdrw.zza);
            }
            try {
                JSONObject jSONObject = new JSONObject(zzbdVar.zzb);
                this.zza.zzb().put("action", "sgs");
                Map mapZzb = this.zza.zzb();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjl)).booleanValue()) {
                    try {
                        str = jSONObject.getJSONObject("extras").getBoolean("accept_3p_cookie") ? "1" : "0";
                    } catch (JSONException e3) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error retrieving JSONObject from the requestJson, ", e3);
                        str = "na";
                    }
                } else {
                    str = "na";
                }
                mapZzb.put("tpc", str);
                zzbvx zzbvxVar2 = zzbdVar.zzc;
                if (zzbvxVar2 != null) {
                    this.zza.zze(zzbvxVar2.zza);
                }
                this.zzb.zzf(this.zza.zzb());
            } catch (JSONException unused) {
                this.zza.zzb().put("action", "sgf");
                this.zza.zzb().put("sgf_reason", "request_invalid");
                this.zzb.zzf(this.zza.zzb());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzf(@Nullable String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgO)).booleanValue()) {
            this.zza.zzb().put("action", "sgf");
            this.zza.zzc("sgf_reason", str);
            this.zzb.zzf(this.zza.zzb());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcya
    public final void zzs() {
        this.zza.zzb().put("action", C14170v8.h.f104196r);
        zzd(this.zza.zza(), zzdrw.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzmn)).booleanValue()) {
            this.zza.zzb().put("mafe", true != WebViewFeature.m41469a("MUTE_AUDIO") ? "0" : "1");
        }
        this.zzb.zzf(this.zza.zzb());
    }
}
