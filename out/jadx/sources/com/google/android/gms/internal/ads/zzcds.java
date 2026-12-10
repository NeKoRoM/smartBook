package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class zzcds implements zzbjr {
    @Nullable
    private static final Integer zzb(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache invalid numeric parameter '" + str + "': " + ((String) map.get(str)));
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcdr zzcduVar;
        zzcdj zzcdjVarZza;
        zzccf zzccfVar = (zzccf) obj;
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            com.google.android.gms.ads.internal.util.client.zzm.zze("Precache GMSG: ".concat(jSONObject.toString()));
        }
        zzcdk zzcdkVarZzz = com.google.android.gms.ads.internal.zzv.zzz();
        if (map.containsKey("abort")) {
            if (zzcdkVarZzz.zzd(zzccfVar)) {
                return;
            }
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numZzb = zzb(map, "periodicReportIntervalMs");
        Integer numZzb2 = zzb(map, "exoPlayerRenderingIntervalMs");
        Integer numZzb3 = zzb(map, "exoPlayerIdleIntervalMs");
        zzcce zzcceVar = new zzcce((String) map.get("flags"));
        boolean z2 = zzcceVar.zzk;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        strArr2[i3] = jSONArray.getString(i3);
                    }
                    strArr = strArr2;
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Malformed demuxed URL list for precache: ".concat(str2));
                    strArr = null;
                }
            }
            if (strArr == null) {
                strArr = new String[]{str};
            }
            if (z2) {
                Iterator it = zzcdkVarZzz.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zzcdjVarZza = null;
                        break;
                    }
                    zzcdj zzcdjVar = (zzcdj) it.next();
                    if (zzcdjVar.zza == zzccfVar && str.equals(zzcdjVar.zze())) {
                        zzcdjVarZza = zzcdjVar;
                        break;
                    }
                }
            } else {
                zzcdjVarZza = zzcdkVarZzz.zza(zzccfVar);
            }
            if (zzcdjVarZza != null) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache task is already running.");
                return;
            }
            if (zzccfVar.zzj() == null) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache requires a dependency provider.");
                return;
            }
            Integer numZzb4 = zzb(map, "player");
            if (numZzb4 == null) {
                numZzb4 = 0;
            }
            if (numZzb != null) {
                zzccfVar.zzA(numZzb.intValue());
            }
            if (numZzb2 != null) {
                zzccfVar.zzy(numZzb2.intValue());
            }
            if (numZzb3 != null) {
                zzccfVar.zzx(numZzb3.intValue());
            }
            int iIntValue = numZzb4.intValue();
            zzcdc zzcdcVar = zzccfVar.zzj().zzb;
            if (iIntValue > 0) {
                int i4 = zzcceVar.zzg;
                int iZzu = zzcbw.zzu();
                if (iZzu < i4) {
                    zzcduVar = new zzcea(zzccfVar, zzcceVar);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzn)).booleanValue()) {
                        iZzu = zzcdx.zzi();
                    }
                    zzcduVar = iZzu < zzcceVar.zzb ? new zzcdx(zzccfVar, zzcceVar) : new zzcdv(zzccfVar);
                }
            } else {
                zzcduVar = new zzcdu(zzccfVar);
            }
            new zzcdj(zzccfVar, zzcduVar, str, strArr).zzb();
        } else {
            zzcdj zzcdjVarZza2 = zzcdkVarZzz.zza(zzccfVar);
            if (zzcdjVarZza2 == null) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache must specify a source.");
                return;
            }
            zzcduVar = zzcdjVarZza2.zzb;
        }
        Integer numZzb5 = zzb(map, "minBufferMs");
        if (numZzb5 != null) {
            zzcduVar.zzs(numZzb5.intValue());
        }
        Integer numZzb6 = zzb(map, "maxBufferMs");
        if (numZzb6 != null) {
            zzcduVar.zzr(numZzb6.intValue());
        }
        Integer numZzb7 = zzb(map, "bufferForPlaybackMs");
        if (numZzb7 != null) {
            zzcduVar.zzp(numZzb7.intValue());
        }
        Integer numZzb8 = zzb(map, "bufferForPlaybackAfterRebufferMs");
        if (numZzb8 != null) {
            zzcduVar.zzq(numZzb8.intValue());
        }
    }
}
