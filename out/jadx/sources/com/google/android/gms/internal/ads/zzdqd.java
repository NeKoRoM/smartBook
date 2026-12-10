package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdqd {
    private final zzfgk zza;
    private final zzdqa zzb;

    zzdqd(zzfgk zzfgkVar, zzdqa zzdqaVar) {
        this.zza = zzfgkVar;
        this.zzb = zzdqaVar;
    }

    @VisibleForTesting
    final zzbpg zza() throws RemoteException {
        zzbpg zzbpgVarZzb = this.zza.zzb();
        if (zzbpgVarZzb != null) {
            return zzbpgVarZzb;
        }
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unexpected call to adapter creator.");
        throw new RemoteException();
    }

    public final zzbrf zzb(String str) throws RemoteException {
        zzbrf zzbrfVarZzc = zza().zzc(str);
        this.zzb.zzd(str, zzbrfVarZzc);
        return zzbrfVarZzc;
    }

    public final zzfgm zzc(String str, JSONObject jSONObject) throws zzffv {
        zzbpj zzbpjVarZzb;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                zzbpjVarZzb = new zzbqh(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                zzbpjVarZzb = new zzbqh(new zzbry());
            } else {
                zzbpg zzbpgVarZza = zza();
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        if (zzbpgVarZza.zze(string)) {
                            zzbpjVarZzb = zzbpgVarZza.zzb("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                        } else {
                            zzbpjVarZzb = zzbpgVarZza.zzd(string) ? zzbpgVarZza.zzb(string) : zzbpgVarZza.zzb("com.google.ads.mediation.customevent.CustomEventAdapter");
                        }
                    } catch (JSONException e3) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzh("Invalid custom event.", e3);
                        zzbpjVarZzb = zzbpgVarZza.zzb(str);
                    }
                } else {
                    zzbpjVarZzb = zzbpgVarZza.zzb(str);
                }
            }
            zzfgm zzfgmVar = new zzfgm(zzbpjVarZzb);
            this.zzb.zzc(str, zzfgmVar);
            return zzfgmVar;
        } catch (Throwable th) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziW)).booleanValue()) {
                this.zzb.zzc(str, null);
            }
            throw new zzffv(th);
        }
    }

    public final boolean zzd() {
        return this.zza.zzb() != null;
    }
}
