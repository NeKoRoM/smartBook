package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class zzekg implements zzefd {
    private final zzelk zza;
    private final zzdqd zzb;

    zzekg(zzelk zzelkVar, zzdqd zzdqdVar) {
        this.zza = zzelkVar;
        this.zzb = zzdqdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzefd
    @Nullable
    public final zzefe zza(String str, JSONObject jSONObject) throws zzffv {
        zzbrf zzbrfVarZzb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbK)).booleanValue()) {
            try {
                zzbrfVarZzb = this.zzb.zzb(str);
            } catch (RemoteException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("Coundn't create RTB adapter: ", e3);
                zzbrfVarZzb = null;
            }
        } else {
            zzbrfVarZzb = this.zza.zza(str);
        }
        if (zzbrfVarZzb == null) {
            return null;
        }
        return new zzefe(zzbrfVarZzb, new zzegx(), str);
    }
}
