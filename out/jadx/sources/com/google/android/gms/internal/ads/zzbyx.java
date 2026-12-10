package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzbyx {
    @VisibleForTesting
    static Uri zza(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i3 = iIndexOf + 1;
        return Uri.parse(str.substring(0, i3) + str2 + C14170v8.i.f104242b + str3 + C14170v8.i.f104244c + str.substring(i3));
    }

    public static String zzb(Uri uri, Context context, Map map) {
        String strZza;
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(context) && (strZza = com.google.android.gms.ads.internal.zzv.zzo().zza(context)) != null) {
            String str = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzap);
            String string = uri.toString();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzao)).booleanValue() && string.contains(str)) {
                com.google.android.gms.ads.internal.zzv.zzo().zzj(context, strZza, (Map) map.get("_ac"));
                return zzd(string, context).replace(str, strZza);
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter("fbs_aeid"))) {
                return string;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzan)).booleanValue()) {
                return string;
            }
            String string2 = zza(zzd(string, context), "fbs_aeid", strZza).toString();
            com.google.android.gms.ads.internal.zzv.zzo().zzj(context, strZza, (Map) map.get("_ac"));
            return string2;
        }
        return uri.toString();
    }

    public static String zzc(String str, Context context, boolean z2, Map map) {
        String strZza;
        if ((((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaw)).booleanValue() && !z2) || !com.google.android.gms.ads.internal.zzv.zzo().zzp(context) || TextUtils.isEmpty(str) || (strZza = com.google.android.gms.ads.internal.zzv.zzo().zza(context)) == null) {
            return str;
        }
        String str2 = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzap);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzao)).booleanValue() && str.contains(str2)) {
            if (com.google.android.gms.ads.internal.zzv.zzq().zzi(str)) {
                com.google.android.gms.ads.internal.zzv.zzo().zzj(context, strZza, (Map) map.get("_ac"));
                return zzd(str, context).replace(str2, strZza);
            }
            if (!com.google.android.gms.ads.internal.zzv.zzq().zzj(str)) {
                return str;
            }
            com.google.android.gms.ads.internal.zzv.zzo().zzk(context, strZza, (Map) map.get("_ai"));
            return zzd(str, context).replace(str2, strZza);
        }
        if (str.contains("fbs_aeid")) {
            return str;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzan)).booleanValue()) {
            return str;
        }
        if (com.google.android.gms.ads.internal.zzv.zzq().zzi(str)) {
            com.google.android.gms.ads.internal.zzv.zzo().zzj(context, strZza, (Map) map.get("_ac"));
            return zza(zzd(str, context), "fbs_aeid", strZza).toString();
        }
        if (!com.google.android.gms.ads.internal.zzv.zzq().zzj(str)) {
            return str;
        }
        com.google.android.gms.ads.internal.zzv.zzo().zzk(context, strZza, (Map) map.get("_ai"));
        return zza(zzd(str, context), "fbs_aeid", strZza).toString();
    }

    private static String zzd(String str, Context context) {
        String strZzd = com.google.android.gms.ads.internal.zzv.zzo().zzd(context);
        String strZzb = com.google.android.gms.ads.internal.zzv.zzo().zzb(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(strZzd)) {
            str = zza(str, "gmp_app_id", strZzd).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(strZzb)) ? str : zza(str, "fbs_aiid", strZzb).toString();
    }
}
