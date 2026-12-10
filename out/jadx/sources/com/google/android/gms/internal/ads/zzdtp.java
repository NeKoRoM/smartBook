package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.json.mediationsdk.utils.IronSourceConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final class zzdtp {

    @Nullable
    private Long zza;
    private final String zzb;

    @Nullable
    private String zzc;

    @Nullable
    private Integer zzd;

    @Nullable
    private String zze;

    @Nullable
    private Integer zzf;

    /* synthetic */ zzdtp(String str, zzdtq zzdtqVar) {
        this.zzb = str;
    }

    static /* bridge */ /* synthetic */ String zza(zzdtp zzdtpVar) {
        String str = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", zzdtpVar.zza);
            jSONObject.put("eventCategory", zzdtpVar.zzb);
            jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, zzdtpVar.zzc);
            jSONObject.putOpt("errorCode", zzdtpVar.zzd);
            jSONObject.putOpt("rewardType", zzdtpVar.zze);
            jSONObject.putOpt(IronSourceConstants.EVENTS_REWARD_AMOUNT, zzdtpVar.zzf);
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not convert parameters to JSON.");
        }
        return str + "(\"h5adsEvent\"," + jSONObject.toString() + ");";
    }
}
