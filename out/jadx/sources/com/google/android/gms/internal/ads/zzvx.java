package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
public final class zzvx extends zztq implements zzvo {
    private final zzgc zza;
    private final zzrp zzb;
    private final int zzc;
    private boolean zzd = true;
    private long zze = C16907C.TIME_UNSET;
    private boolean zzf;
    private boolean zzg;

    @Nullable
    private zzhd zzh;

    @GuardedBy
    private zzaw zzi;
    private final zzvu zzj;
    private final zzyw zzk;

    /* synthetic */ zzvx(zzaw zzawVar, zzgc zzgcVar, zzvu zzvuVar, zzrp zzrpVar, zzyw zzywVar, int i3, zzvw zzvwVar) {
        this.zzi = zzawVar;
        this.zza = zzgcVar;
        this.zzj = zzvuVar;
        this.zzb = zzrpVar;
        this.zzk = zzywVar;
        this.zzc = i3;
    }

    private final void zzw() {
        long j3 = this.zze;
        boolean z2 = this.zzf;
        boolean z3 = this.zzg;
        zzaw zzawVarZzJ = zzJ();
        zzwk zzwkVar = new zzwk(C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, j3, j3, 0L, 0L, z2, false, false, null, zzawVarZzJ, z3 ? zzawVarZzJ.zzc : null);
        zzo(this.zzd ? new zzvt(this, zzwkVar) : zzwkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzG(zzup zzupVar) {
        ((zzvs) zzupVar).zzN();
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final zzup zzI(zzur zzurVar, zzys zzysVar, long j3) {
        zzgd zzgdVarZza = this.zza.zza();
        zzhd zzhdVar = this.zzh;
        if (zzhdVar != null) {
            zzgdVarZza.zzf(zzhdVar);
        }
        zzar zzarVar = zzJ().zzb;
        zzarVar.getClass();
        Uri uri = zzarVar.zza;
        zzvu zzvuVar = this.zzj;
        zzb();
        return new zzvs(uri, zzgdVarZza, new zztt(zzvuVar.zza), this.zzb, zzc(zzurVar), this.zzk, zze(zzurVar), this, zzysVar, null, this.zzc, zzen.zzs(C16907C.TIME_UNSET));
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final synchronized zzaw zzJ() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzvo
    public final void zza(long j3, boolean z2, boolean z3) {
        if (j3 == C16907C.TIME_UNSET) {
            j3 = this.zze;
        }
        if (!this.zzd && this.zze == j3 && this.zzf == z2 && this.zzg == z3) {
            return;
        }
        this.zze = j3;
        this.zzf = z2;
        this.zzg = z3;
        this.zzd = false;
        zzw();
    }

    @Override // com.google.android.gms.internal.ads.zztq
    protected final void zzn(@Nullable zzhd zzhdVar) {
        this.zzh = zzhdVar;
        Looper.myLooper().getClass();
        zzb();
        zzw();
    }

    @Override // com.google.android.gms.internal.ads.zztq
    protected final void zzq() {
    }

    @Override // com.google.android.gms.internal.ads.zztq, com.google.android.gms.internal.ads.zzut
    public final synchronized void zzt(zzaw zzawVar) {
        this.zzi = zzawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzz() {
    }
}
