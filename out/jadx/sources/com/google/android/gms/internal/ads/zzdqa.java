package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class zzdqa {
    private final Map zza = new HashMap();

    zzdqa() {
    }

    @Nullable
    public final synchronized zzdpz zza(String str) {
        return (zzdpz) this.zza.get(str);
    }

    public final String zzb(String str) {
        zzbru zzbruVar;
        zzdpz zzdpzVarZza = zza(str);
        return (zzdpzVarZza == null || (zzbruVar = zzdpzVarZza.zzb) == null) ? "" : zzbruVar.toString();
    }

    final synchronized void zzc(String str, @Nullable zzfgm zzfgmVar) {
        zzbru zzbruVarZze;
        if (this.zza.containsKey(str)) {
            return;
        }
        zzbru zzbruVarZzf = null;
        if (zzfgmVar == null) {
            zzbruVarZze = null;
        } else {
            try {
                zzbruVarZze = zzfgmVar.zze();
            } catch (zzffv unused) {
                zzbruVarZze = null;
            }
        }
        if (zzfgmVar != null) {
            try {
                zzbruVarZzf = zzfgmVar.zzf();
            } catch (zzffv unused2) {
            }
        }
        boolean z2 = true;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziW)).booleanValue()) {
            if (zzfgmVar == null) {
                z2 = false;
            } else {
                try {
                    zzfgmVar.zzC();
                } catch (zzffv unused3) {
                    z2 = false;
                }
            }
        }
        this.zza.put(str, new zzdpz(str, zzbruVarZze, zzbruVarZzf, z2));
    }

    final synchronized void zzd(String str, zzbrf zzbrfVar) {
        if (this.zza.containsKey(str)) {
            return;
        }
        try {
            this.zza.put(str, new zzdpz(str, zzbrfVar.zzf(), zzbrfVar.zzg(), true));
        } catch (Throwable unused) {
        }
    }
}
