package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbol implements zzbkg {
    final /* synthetic */ zzbom zza;
    private final zzbno zzb;
    private final zzcao zzc;

    public zzbol(zzbom zzbomVar, zzbno zzbnoVar, zzcao zzcaoVar) {
        this.zza = zzbomVar;
        this.zzb = zzbnoVar;
        this.zzc = zzcaoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkg
    public final void zza(@Nullable String str) {
        try {
            if (str == null) {
                this.zzc.zzd(new zzbnx());
            } else {
                this.zzc.zzd(new zzbnx(str));
            }
        } catch (IllegalStateException unused) {
        } finally {
            this.zzb.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbkg
    public final void zzb(JSONObject jSONObject) {
        try {
            try {
                this.zzc.zzc(this.zza.zza.zza(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e3) {
                this.zzc.zzd(e3);
            }
        } finally {
            this.zzb.zzb();
        }
    }
}
