package com.google.android.gms.internal.ads;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcol {
    private final zzdsm zza;
    private final zzfff zzb;

    zzcol(zzdsm zzdsmVar, zzfff zzfffVar) {
        this.zza = zzdsmVar;
        this.zzb = zzfffVar;
    }

    public final void zza(long j3, int i3) {
        String str;
        zzdsl zzdslVarZza = this.zza.zza();
        zzdslVarZza.zzd(this.zzb.zzb.zzb);
        zzdslVarZza.zzb("action", "ad_closed");
        zzdslVarZza.zzb("show_time", String.valueOf(j3));
        zzdslVarZza.zzb("ad_format", "app_open_ad");
        int i4 = i3 - 1;
        if (i4 == 0) {
            str = "h";
        } else if (i4 == 1) {
            str = "bb";
        } else if (i4 == 2) {
            str = "cc";
        } else if (i4 != 3) {
            str = i4 != 4 ? "u" : CampaignEx.KEY_ACTIVITY_PATH_AND_NAME;
        } else {
            str = "cb";
        }
        zzdslVarZza.zzb("acr", str);
        zzdslVarZza.zzf();
    }
}
