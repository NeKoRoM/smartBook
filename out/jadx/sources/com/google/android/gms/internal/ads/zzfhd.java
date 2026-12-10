package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes12.dex */
final class zzfhd implements zzfhc {
    private final ConcurrentHashMap zza;
    private final zzfhj zzb;
    private final zzfhf zzc = new zzfhf();

    public zzfhd(zzfhj zzfhjVar) {
        this.zza = new ConcurrentHashMap(zzfhjVar.zzd);
        this.zzb = zzfhjVar;
    }

    private final void zzf() {
        Parcelable.Creator<zzfhj> creator = zzfhj.CREATOR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgi)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.zzb.zzb);
            sb.append(" PoolCollection");
            sb.append(this.zzc.zzb());
            int i3 = 0;
            for (Map.Entry entry : this.zza.entrySet()) {
                i3++;
                sb.append(i3);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(((zzfhm) entry.getKey()).hashCode());
                sb.append("    ");
                for (int i4 = 0; i4 < ((zzfhb) entry.getValue()).zzb(); i4++) {
                    sb.append("[O]");
                }
                for (int iZzb = ((zzfhb) entry.getValue()).zzb(); iZzb < this.zzb.zzd; iZzb++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                sb.append(((zzfhb) entry.getValue()).zzg());
                sb.append("\n");
            }
            while (i3 < this.zzb.zzc) {
                i3++;
                sb.append(i3);
                sb.append(".\n");
            }
            com.google.android.gms.ads.internal.util.client.zzm.zze(sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfhc
    public final zzfhj zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfhc
    @Nullable
    public final synchronized zzfhl zzb(zzfhm zzfhmVar) {
        zzfhl zzfhlVarZze;
        try {
            zzfhb zzfhbVar = (zzfhb) this.zza.get(zzfhmVar);
            if (zzfhbVar != null) {
                zzfhlVarZze = zzfhbVar.zze();
                if (zzfhlVarZze == null) {
                    this.zzc.zze();
                }
                zzfhz zzfhzVarZzf = zzfhbVar.zzf();
                if (zzfhlVarZze != null) {
                    zzbbs.zzb.zzc zzcVarZzd = zzbbs.zzb.zzd();
                    zzbbs.zzb.zza.C28320zza c28320zzaZza = zzbbs.zzb.zza.zza();
                    c28320zzaZza.zzf(zzbbs.zzb.zzd.IN_MEMORY);
                    zzbbs.zzb.zze.zza zzaVarZzb = zzbbs.zzb.zze.zzb();
                    zzaVarZzb.zzd(zzfhzVarZzf.zza);
                    zzaVarZzb.zze(zzfhzVarZzf.zzb);
                    c28320zzaZza.zzg(zzaVarZzb);
                    zzcVarZzd.zzd(c28320zzaZza);
                    zzfhlVarZze.zza.zzb().zzc().zzi(zzcVarZzd.zzbr());
                }
                zzf();
            } else {
                this.zzc.zzf();
                zzf();
                zzfhlVarZze = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzfhlVarZze;
    }

    @Override // com.google.android.gms.internal.ads.zzfhc
    @Deprecated
    public final zzfhm zzc(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, com.google.android.gms.ads.internal.client.zzy zzyVar) {
        return new zzfhn(zzmVar, str, new zzbwa(this.zzb.zza).zza().zzj, this.zzb.zzf, zzyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfhc
    public final synchronized boolean zzd(zzfhm zzfhmVar, zzfhl zzfhlVar) {
        boolean zZzh;
        try {
            zzfhb zzfhbVar = (zzfhb) this.zza.get(zzfhmVar);
            zzfhlVar.zzd = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
            if (zzfhbVar == null) {
                zzfhj zzfhjVar = this.zzb;
                zzfhb zzfhbVar2 = new zzfhb(zzfhjVar.zzd, zzfhjVar.zze * 1000);
                if (this.zza.size() == this.zzb.zzc) {
                    int i3 = this.zzb.zzg;
                    int i4 = i3 - 1;
                    zzfhm zzfhmVar2 = null;
                    if (i3 == 0) {
                        throw null;
                    }
                    long jZzc = Long.MAX_VALUE;
                    if (i4 == 0) {
                        for (Map.Entry entry : this.zza.entrySet()) {
                            if (((zzfhb) entry.getValue()).zzc() < jZzc) {
                                jZzc = ((zzfhb) entry.getValue()).zzc();
                                zzfhmVar2 = (zzfhm) entry.getKey();
                            }
                        }
                        if (zzfhmVar2 != null) {
                            this.zza.remove(zzfhmVar2);
                        }
                    } else if (i4 == 1) {
                        for (Map.Entry entry2 : this.zza.entrySet()) {
                            if (((zzfhb) entry2.getValue()).zzd() < jZzc) {
                                jZzc = ((zzfhb) entry2.getValue()).zzd();
                                zzfhmVar2 = (zzfhm) entry2.getKey();
                            }
                        }
                        if (zzfhmVar2 != null) {
                            this.zza.remove(zzfhmVar2);
                        }
                    } else if (i4 == 2) {
                        int iZza = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : this.zza.entrySet()) {
                            if (((zzfhb) entry3.getValue()).zza() < iZza) {
                                iZza = ((zzfhb) entry3.getValue()).zza();
                                zzfhmVar2 = (zzfhm) entry3.getKey();
                            }
                        }
                        if (zzfhmVar2 != null) {
                            this.zza.remove(zzfhmVar2);
                        }
                    }
                    this.zzc.zzg();
                }
                this.zza.put(zzfhmVar, zzfhbVar2);
                this.zzc.zzd();
                zzfhbVar = zzfhbVar2;
            }
            zZzh = zzfhbVar.zzh(zzfhlVar);
            this.zzc.zzc();
            zzfhe zzfheVarZza = this.zzc.zza();
            zzfhz zzfhzVarZzf = zzfhbVar.zzf();
            zzbbs.zzb.zzc zzcVarZzd = zzbbs.zzb.zzd();
            zzbbs.zzb.zza.C28320zza c28320zzaZza = zzbbs.zzb.zza.zza();
            c28320zzaZza.zzf(zzbbs.zzb.zzd.IN_MEMORY);
            zzbbs.zzb.zzg.zza zzaVarZzb = zzbbs.zzb.zzg.zzb();
            zzaVarZzb.zze(zzfheVarZza.zza);
            zzaVarZzb.zzf(zzfheVarZza.zzb);
            zzaVarZzb.zzg(zzfhzVarZzf.zzb);
            c28320zzaZza.zzi(zzaVarZzb);
            zzcVarZzd.zzd(c28320zzaZza);
            zzfhlVar.zza.zzb().zzc().zzj(zzcVarZzd.zzbr());
            zzf();
        } catch (Throwable th) {
            throw th;
        }
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzfhc
    public final synchronized boolean zze(zzfhm zzfhmVar) {
        zzfhb zzfhbVar = (zzfhb) this.zza.get(zzfhmVar);
        if (zzfhbVar == null) {
            return true;
        }
        return zzfhbVar.zzb() < this.zzb.zzd;
    }
}
