package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public final class zztv implements zzup, zzuo {
    public final zzup zza;
    long zzb;

    @Nullable
    private zzuo zzc;
    private zztu[] zzd = new zztu[0];
    private long zze = 0;

    public zztv(zzup zzupVar, boolean z2, long j3, long j4) {
        this.zza = zzupVar;
        this.zzb = j4;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zza(long j3, zzls zzlsVar) {
        if (j3 == 0) {
            return 0L;
        }
        long jMax = Math.max(0L, Math.min(zzlsVar.zzc, j3));
        long j4 = zzlsVar.zzd;
        long j5 = this.zzb;
        long jMax2 = Math.max(0L, Math.min(j4, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j3));
        if (jMax != zzlsVar.zzc || jMax2 != zzlsVar.zzd) {
            zzlsVar = new zzls(jMax, jMax2);
        }
        return this.zza.zza(j3, zzlsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final long zzb() {
        long jZzb = this.zza.zzb();
        if (jZzb != Long.MIN_VALUE) {
            long j3 = this.zzb;
            if (j3 == Long.MIN_VALUE || jZzb < j3) {
                return jZzb;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final long zzc() {
        long jZzc = this.zza.zzc();
        if (jZzc != Long.MIN_VALUE) {
            long j3 = this.zzb;
            if (j3 == Long.MIN_VALUE || jZzc < j3) {
                return jZzc;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zzd() {
        if (zzq()) {
            long j3 = this.zze;
            this.zze = C16907C.TIME_UNSET;
            long jZzd = zzd();
            return jZzd != C16907C.TIME_UNSET ? jZzd : j3;
        }
        long jZzd2 = this.zza.zzd();
        if (jZzd2 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        zzdb.zzf(jZzd2 >= 0);
        long j4 = this.zzb;
        zzdb.zzf(j4 == Long.MIN_VALUE || jZzd2 <= j4);
        return jZzd2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    @Override // com.google.android.gms.internal.ads.zzup
    public final long zze(long j3) {
        this.zze = C16907C.TIME_UNSET;
        boolean z2 = false;
        for (zztu zztuVar : this.zzd) {
            if (zztuVar != null) {
                zztuVar.zzc();
            }
        }
        long jZze = this.zza.zze(j3);
        if (jZze == j3) {
            z2 = true;
        } else if (jZze >= 0) {
            long j4 = this.zzb;
            if (j4 == Long.MIN_VALUE || jZze <= j4) {
                z2 = true;
            }
        }
        zzdb.zzf(z2);
        return jZze;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    @Override // com.google.android.gms.internal.ads.zzup
    public final long zzf(zzyd[] zzydVarArr, boolean[] zArr, zzwg[] zzwgVarArr, boolean[] zArr2, long j3) {
        int length = zzwgVarArr.length;
        this.zzd = new zztu[length];
        zzwg[] zzwgVarArr2 = new zzwg[length];
        int i3 = 0;
        while (true) {
            zzwg zzwgVar = null;
            if (i3 >= zzwgVarArr.length) {
                break;
            }
            zztu[] zztuVarArr = this.zzd;
            zztu zztuVar = (zztu) zzwgVarArr[i3];
            zztuVarArr[i3] = zztuVar;
            if (zztuVar != null) {
                zzwgVar = zztuVar.zza;
            }
            zzwgVarArr2[i3] = zzwgVar;
            i3++;
        }
        long jZzf = this.zza.zzf(zzydVarArr, zArr, zzwgVarArr2, zArr2, j3);
        long j4 = (zzq() && j3 == 0) ? 0L : j3;
        this.zze = C16907C.TIME_UNSET;
        boolean z2 = true;
        if (jZzf != j4) {
            if (jZzf >= 0) {
                long j5 = this.zzb;
                if (j5 != Long.MIN_VALUE && jZzf > j5) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        }
        zzdb.zzf(z2);
        for (int i4 = 0; i4 < zzwgVarArr.length; i4++) {
            zzwg zzwgVar2 = zzwgVarArr2[i4];
            if (zzwgVar2 == null) {
                this.zzd[i4] = null;
            } else {
                zztu[] zztuVarArr2 = this.zzd;
                zztu zztuVar2 = zztuVarArr2[i4];
                if (zztuVar2 == null || zztuVar2.zza != zzwgVar2) {
                    zztuVarArr2[i4] = new zztu(this, zzwgVar2);
                }
            }
            zzwgVarArr[i4] = this.zzd[i4];
        }
        return jZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzwh
    public final /* bridge */ /* synthetic */ void zzg(zzwi zzwiVar) {
        zzuo zzuoVar = this.zzc;
        zzuoVar.getClass();
        zzuoVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final zzwr zzh() {
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    public final void zzi(zzup zzupVar) {
        zzuo zzuoVar = this.zzc;
        zzuoVar.getClass();
        zzuoVar.zzi(this);
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzj(long j3, boolean z2) {
        this.zza.zzj(j3, false);
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzk() throws IOException {
        this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzl(zzuo zzuoVar, long j3) {
        this.zzc = zzuoVar;
        this.zza.zzl(this, j3);
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final void zzm(long j3) {
        this.zza.zzm(j3);
    }

    public final void zzn(long j3, long j4) {
        this.zzb = j4;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final boolean zzo(zzko zzkoVar) {
        return this.zza.zzo(zzkoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final boolean zzp() {
        return this.zza.zzp();
    }

    final boolean zzq() {
        return this.zze != C16907C.TIME_UNSET;
    }
}
