package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzcaj;
import com.google.android.gms.internal.ads.zzdsh;
import com.google.android.gms.internal.ads.zzdsr;
import com.google.android.gms.internal.ads.zzffo;
import com.google.android.gms.internal.ads.zzfkq;
import com.json.C14332zm;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes13.dex */
public final class zzv {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    public static zzfkq zza(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string = bundle.getString("query_info_type");
        if (TextUtils.isEmpty(string)) {
            return zzfkq.SCAR_REQUEST_TYPE_UNSPECIFIED;
        }
        switch (string) {
            case "requester_type_0":
                return zzfkq.SCAR_REQUEST_TYPE_ADMOB;
            case "requester_type_1":
                return zzfkq.SCAR_REQUEST_TYPE_INBOUND_MEDIATION;
            case "requester_type_2":
                return zzfkq.SCAR_REQUEST_TYPE_GBID;
            case "requester_type_3":
                return zzfkq.SCAR_REQUEST_TYPE_GOLDENEYE;
            case "requester_type_4":
                return zzfkq.SCAR_REQUEST_TYPE_YAVIN;
            case "requester_type_5":
                return zzfkq.SCAR_REQUEST_TYPE_UNITY;
            case "requester_type_6":
                return zzfkq.SCAR_REQUEST_TYPE_PAW;
            case "requester_type_7":
                return zzfkq.SCAR_REQUEST_TYPE_GUILDER;
            case "requester_type_8":
                return zzfkq.SCAR_REQUEST_TYPE_GAM_S2S;
            default:
                return zzfkq.SCAR_REQUEST_TYPE_UNSPECIFIED;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    public static String zzb(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str) {
            case "requester_type_0":
                return "0";
            case "requester_type_1":
                return "1";
            case "requester_type_2":
                return "2";
            case "requester_type_3":
                return "3";
            case "requester_type_4":
                return "4";
            case "requester_type_5":
                return CampaignEx.CLICKMODE_ON;
            case "requester_type_6":
                return "6";
            case "requester_type_7":
                return C14332zm.f104889e;
            case "requester_type_8":
                return "8";
            default:
                return str;
        }
    }

    @Nullable
    public static String zzc(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        Bundle bundle;
        return (zzmVar == null || (bundle = zzmVar.zzc) == null) ? "unspecified" : bundle.getString("query_info_type");
    }

    public static void zzd(final zzdsr zzdsrVar, @Nullable zzdsh zzdshVar, final String str, final Pair... pairArr) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgO)).booleanValue()) {
            final zzdsh zzdshVar2 = null;
            zzcaj.zza.execute(new Runnable(zzdshVar2, str, pairArr) { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzu
                public final /* synthetic */ String zzb;
                public final /* synthetic */ Pair[] zzc;

                {
                    this.zzb = str;
                    this.zzc = pairArr;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzv.zze(this.zza, null, this.zzb, this.zzc);
                }
            });
        }
    }

    @VisibleForTesting
    static void zze(zzdsr zzdsrVar, @Nullable zzdsh zzdshVar, String str, Pair... pairArr) {
        ConcurrentHashMap concurrentHashMapZzc = zzdsrVar.zzc();
        zzg(concurrentHashMapZzc, "action", str);
        for (Pair pair : pairArr) {
            zzg(concurrentHashMapZzc, (String) pair.first, (String) pair.second);
        }
        zzdsrVar.zzf(concurrentHashMapZzc);
    }

    public static int zzf(zzffo zzffoVar) {
        if (zzffoVar.zzr) {
            return 2;
        }
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzffoVar.zzd;
        com.google.android.gms.ads.internal.client.zzc zzcVar = zzmVar.zzs;
        if (zzcVar == null && zzmVar.zzx == null) {
            return 1;
        }
        if (zzcVar == null || zzmVar.zzx == null) {
            return zzcVar != null ? 3 : 4;
        }
        return 5;
    }

    private static void zzg(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }
}
