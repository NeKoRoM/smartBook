package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexx implements zzevy {

    @Nullable
    @VisibleForTesting
    final String zza;

    @VisibleForTesting
    final int zzb;

    public zzexx(@Nullable String str, int i3) {
        this.zza = str;
        this.zzb = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzevy
    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (TextUtils.isEmpty(this.zza) || this.zzb == -1) {
            return;
        }
        try {
            JSONObject jSONObjectZzg = com.google.android.gms.ads.internal.util.zzbr.zzg(jSONObject, "pii");
            jSONObjectZzg.put("pvid", this.zza);
            jSONObjectZzg.put("pvid_s", this.zzb);
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.util.zze.zzb("Failed putting gms core app set ID info.", e3);
        }
    }
}
