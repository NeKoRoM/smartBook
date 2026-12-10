package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public final class zzejq implements zzefd {
    private final Map zza = new HashMap();
    private final zzdqd zzb;

    public zzejq(zzdqd zzdqdVar) {
        this.zzb = zzdqdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzefd
    @Nullable
    public final zzefe zza(String str, JSONObject jSONObject) throws zzffv {
        zzefe zzefeVar;
        synchronized (this) {
            try {
                zzefeVar = (zzefe) this.zza.get(str);
                if (zzefeVar == null) {
                    zzefeVar = new zzefe(this.zzb.zzc(str, jSONObject), new zzegy(), str);
                    this.zza.put(str, zzefeVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzefeVar;
    }
}
