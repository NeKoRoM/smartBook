package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
final class zztu implements zzwg {
    public final zzwg zza;
    final /* synthetic */ zztv zzb;
    private boolean zzc;

    public zztu(zztv zztvVar, zzwg zzwgVar) {
        this.zzb = zztvVar;
        this.zza = zzwgVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    @Override // com.google.android.gms.internal.ads.zzwg
    public final int zza(zzkj zzkjVar, zzhm zzhmVar, int i3) {
        zztv zztvVar = this.zzb;
        if (zztvVar.zzq()) {
            return -3;
        }
        if (this.zzc) {
            zzhmVar.zzc(4);
            return -4;
        }
        long jZzb = zztvVar.zzb();
        int iZza = this.zza.zza(zzkjVar, zzhmVar, i3);
        if (iZza != -5) {
            long j3 = this.zzb.zzb;
            if (j3 == Long.MIN_VALUE || ((iZza != -4 || zzhmVar.zze < j3) && !(iZza == -3 && jZzb == Long.MIN_VALUE && !zzhmVar.zzd))) {
                return iZza;
            }
            zzhmVar.zzb();
            zzhmVar.zzc(4);
            this.zzc = true;
            return -4;
        }
        zzad zzadVar = zzkjVar.zza;
        zzadVar.getClass();
        int i4 = zzadVar.zzF;
        if (i4 != 0) {
            int i5 = this.zzb.zzb == Long.MIN_VALUE ? zzadVar.zzG : 0;
            zzab zzabVarZzb = zzadVar.zzb();
            zzabVarZzb.zzG(i4);
            zzabVarZzb.zzH(i5);
            zzkjVar.zza = zzabVarZzb.zzaf();
        } else if (zzadVar.zzG != 0) {
            i4 = 0;
            if (this.zzb.zzb == Long.MIN_VALUE) {
            }
            zzab zzabVarZzb2 = zzadVar.zzb();
            zzabVarZzb2.zzG(i4);
            zzabVarZzb2.zzH(i5);
            zzkjVar.zza = zzabVarZzb2.zzaf();
        }
        return -5;
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final int zzb(long j3) {
        if (this.zzb.zzq()) {
            return -3;
        }
        return this.zza.zzb(j3);
    }

    public final void zzc() {
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final boolean zze() {
        return !this.zzb.zzq() && this.zza.zze();
    }
}
