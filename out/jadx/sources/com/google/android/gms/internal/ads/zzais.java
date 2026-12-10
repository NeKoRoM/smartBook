package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class zzais {
    public final zzadx zza;
    public zzajh zzd;
    public zzaio zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    private boolean zzl;
    public final zzajg zzb = new zzajg();
    public final zzed zzc = new zzed();
    private final zzed zzj = new zzed(1);
    private final zzed zzk = new zzed();

    public zzais(zzadx zzadxVar, zzajh zzajhVar, zzaio zzaioVar) {
        this.zza = zzadxVar;
        this.zzd = zzajhVar;
        this.zze = zzaioVar;
        zzh(zzajhVar, zzaioVar);
    }

    public final int zza() {
        int i3;
        if (this.zzl) {
            i3 = this.zzb.zzj[this.zzf] ? 1 : 0;
        } else {
            i3 = this.zzd.zzg[this.zzf];
        }
        return zzf() != null ? i3 | 1073741824 : i3;
    }

    public final int zzb() {
        return !this.zzl ? this.zzd.zzd[this.zzf] : this.zzb.zzh[this.zzf];
    }

    public final int zzc(int i3, int i4) {
        zzed zzedVar;
        zzajf zzajfVarZzf = zzf();
        if (zzajfVarZzf == null) {
            return 0;
        }
        int i5 = zzajfVarZzf.zzd;
        if (i5 != 0) {
            zzedVar = this.zzb.zzn;
        } else {
            byte[] bArr = zzajfVarZzf.zze;
            int i6 = zzen.zza;
            zzed zzedVar2 = this.zzk;
            int length = bArr.length;
            zzedVar2.zzJ(bArr, length);
            zzedVar = this.zzk;
            i5 = length;
        }
        boolean zZzb = this.zzb.zzb(this.zzf);
        boolean z2 = zZzb || i4 != 0;
        zzed zzedVar3 = this.zzj;
        zzedVar3.zzN()[0] = (byte) ((true != z2 ? 0 : 128) | i5);
        zzedVar3.zzL(0);
        this.zza.zzr(this.zzj, 1, 1);
        this.zza.zzr(zzedVar, i5, 1);
        if (!z2) {
            return i5 + 1;
        }
        if (!zZzb) {
            this.zzc.zzI(8);
            zzed zzedVar4 = this.zzc;
            byte[] bArrZzN = zzedVar4.zzN();
            bArrZzN[0] = 0;
            bArrZzN[1] = 1;
            bArrZzN[2] = 0;
            bArrZzN[3] = (byte) i4;
            bArrZzN[4] = (byte) ((i3 >> 24) & 255);
            bArrZzN[5] = (byte) ((i3 >> 16) & 255);
            bArrZzN[6] = (byte) ((i3 >> 8) & 255);
            bArrZzN[7] = (byte) (i3 & 255);
            this.zza.zzr(zzedVar4, 8, 1);
            return i5 + 9;
        }
        int i7 = i5 + 1;
        zzed zzedVar5 = this.zzb.zzn;
        int iZzq = zzedVar5.zzq();
        zzedVar5.zzM(-2);
        int i8 = (iZzq * 6) + 2;
        if (i4 != 0) {
            this.zzc.zzI(i8);
            byte[] bArrZzN2 = this.zzc.zzN();
            zzedVar5.zzH(bArrZzN2, 0, i8);
            int i9 = (((bArrZzN2[2] & 255) << 8) | (bArrZzN2[3] & 255)) + i4;
            bArrZzN2[2] = (byte) ((i9 >> 8) & 255);
            bArrZzN2[3] = (byte) (i9 & 255);
            zzedVar5 = this.zzc;
        }
        this.zza.zzr(zzedVar5, i8, 1);
        return i7 + i8;
    }

    public final long zzd() {
        return !this.zzl ? this.zzd.zzc[this.zzf] : this.zzb.zzf[this.zzh];
    }

    public final long zze() {
        if (!this.zzl) {
            return this.zzd.zzf[this.zzf];
        }
        zzajg zzajgVar = this.zzb;
        return zzajgVar.zzi[this.zzf];
    }

    @Nullable
    public final zzajf zzf() {
        if (!this.zzl) {
            return null;
        }
        zzajg zzajgVar = this.zzb;
        zzaio zzaioVar = zzajgVar.zza;
        int i3 = zzen.zza;
        int i4 = zzaioVar.zza;
        zzajf zzajfVarZza = zzajgVar.zzm;
        if (zzajfVarZza == null) {
            zzajfVarZza = this.zzd.zza.zza(i4);
        }
        if (zzajfVarZza == null || !zzajfVarZza.zza) {
            return null;
        }
        return zzajfVarZza;
    }

    public final void zzh(zzajh zzajhVar, zzaio zzaioVar) {
        this.zzd = zzajhVar;
        this.zze = zzaioVar;
        this.zza.zzl(zzajhVar.zza.zzf);
        zzi();
    }

    public final void zzi() {
        zzajg zzajgVar = this.zzb;
        zzajgVar.zzd = 0;
        zzajgVar.zzp = 0L;
        zzajgVar.zzq = false;
        zzajgVar.zzk = false;
        zzajgVar.zzo = false;
        zzajgVar.zzm = null;
        this.zzf = 0;
        this.zzh = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzl = false;
    }

    public final boolean zzk() {
        this.zzf++;
        if (!this.zzl) {
            return false;
        }
        int i3 = this.zzg + 1;
        this.zzg = i3;
        int[] iArr = this.zzb.zzg;
        int i4 = this.zzh;
        if (i3 != iArr[i4]) {
            return true;
        }
        this.zzh = i4 + 1;
        this.zzg = 0;
        return false;
    }
}
