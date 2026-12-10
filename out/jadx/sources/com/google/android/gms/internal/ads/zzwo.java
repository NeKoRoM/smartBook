package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
final class zzwo implements zzup, zzuo {
    private final zzup zza;
    private final long zzb;
    private zzuo zzc;

    public zzwo(zzup zzupVar, long j3) {
        this.zza = zzupVar;
        this.zzb = j3;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zza(long j3, zzls zzlsVar) {
        long j4 = this.zzb;
        return this.zza.zza(j3 - j4, zzlsVar) + j4;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final long zzb() {
        long jZzb = this.zza.zzb();
        if (jZzb == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzb + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final long zzc() {
        long jZzc = this.zza.zzc();
        if (jZzc == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzc + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zzd() {
        long jZzd = this.zza.zzd();
        return jZzd == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : jZzd + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zze(long j3) {
        long j4 = this.zzb;
        return this.zza.zze(j3 - j4) + j4;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zzf(zzyd[] zzydVarArr, boolean[] zArr, zzwg[] zzwgVarArr, boolean[] zArr2, long j3) {
        zzwg[] zzwgVarArr2 = new zzwg[zzwgVarArr.length];
        int i3 = 0;
        while (true) {
            zzwg zzwgVarZzc = null;
            if (i3 >= zzwgVarArr.length) {
                break;
            }
            zzwn zzwnVar = (zzwn) zzwgVarArr[i3];
            if (zzwnVar != null) {
                zzwgVarZzc = zzwnVar.zzc();
            }
            zzwgVarArr2[i3] = zzwgVarZzc;
            i3++;
        }
        long jZzf = this.zza.zzf(zzydVarArr, zArr, zzwgVarArr2, zArr2, j3 - this.zzb);
        for (int i4 = 0; i4 < zzwgVarArr.length; i4++) {
            zzwg zzwgVar = zzwgVarArr2[i4];
            if (zzwgVar == null) {
                zzwgVarArr[i4] = null;
            } else {
                zzwg zzwgVar2 = zzwgVarArr[i4];
                if (zzwgVar2 == null || ((zzwn) zzwgVar2).zzc() != zzwgVar) {
                    zzwgVarArr[i4] = new zzwn(zzwgVar, this.zzb);
                }
            }
        }
        return jZzf + this.zzb;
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
        this.zza.zzj(j3 - this.zzb, false);
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzk() throws IOException {
        this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzl(zzuo zzuoVar, long j3) {
        this.zzc = zzuoVar;
        this.zza.zzl(this, j3 - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final void zzm(long j3) {
        this.zza.zzm(j3 - this.zzb);
    }

    public final zzup zzn() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final boolean zzo(zzko zzkoVar) {
        long j3 = zzkoVar.zza;
        long j4 = this.zzb;
        zzkm zzkmVarZza = zzkoVar.zza();
        zzkmVarZza.zze(j3 - j4);
        return this.zza.zzo(zzkmVarZza.zzg());
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final boolean zzp() {
        return this.zza.zzp();
    }
}
