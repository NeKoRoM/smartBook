package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes12.dex */
public class zzbdx {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    protected zzbdx(String str, Object obj, int i3) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i3;
    }

    public static zzbdx zza(String str, double d3) {
        return new zzbdx(str, Double.valueOf(d3), 3);
    }

    public static zzbdx zzb(String str, long j3) {
        return new zzbdx(str, Long.valueOf(j3), 2);
    }

    public static zzbdx zzc(String str, String str2) {
        return new zzbdx("gad:dynamite_module:experiment_id", "", 4);
    }

    public static zzbdx zzd(String str, boolean z2) {
        return new zzbdx(str, Boolean.valueOf(z2), 1);
    }

    public final Object zze() {
        zzbfc zzbfcVarZza = zzbfe.zza();
        if (zzbfcVarZza == null) {
            if (zzbfe.zzb() != null) {
                zzbfe.zzb().zza();
            }
            return this.zzb;
        }
        int i3 = this.zzc - 1;
        if (i3 == 0) {
            return zzbfcVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (i3 != 1) {
            return i3 != 2 ? zzbfcVarZza.zzd(this.zza, (String) this.zzb) : zzbfcVarZza.zzb(this.zza, ((Double) this.zzb).doubleValue());
        }
        return zzbfcVarZza.zzc(this.zza, ((Long) this.zzb).longValue());
    }
}
