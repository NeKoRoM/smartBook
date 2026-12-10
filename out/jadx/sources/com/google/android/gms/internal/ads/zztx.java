package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zztx implements zzvb, zzrl {
    final /* synthetic */ zztz zza;
    private final Object zzb;
    private zzva zzc;
    private zzrk zzd;

    public zztx(zztz zztzVar, Object obj) {
        this.zza = zztzVar;
        this.zzc = zztzVar.zze(null);
        this.zzd = zztzVar.zzc(null);
        this.zzb = obj;
    }

    private final zzun zzf(zzun zzunVar, @Nullable zzur zzurVar) {
        zztz zztzVar = this.zza;
        Object obj = this.zzb;
        long j3 = zzunVar.zzc;
        zztzVar.zzx(obj, j3, zzurVar);
        zztz zztzVar2 = this.zza;
        Object obj2 = this.zzb;
        long j4 = zzunVar.zzd;
        zztzVar2.zzx(obj2, j4, zzurVar);
        return (j3 == zzunVar.zzc && j4 == zzunVar.zzd) ? zzunVar : new zzun(1, zzunVar.zza, zzunVar.zzb, 0, null, j3, j4);
    }

    private final boolean zzg(int i3, @Nullable zzur zzurVar) {
        zzur zzurVarZzy;
        if (zzurVar != null) {
            zzurVarZzy = this.zza.zzy(this.zzb, zzurVar);
            if (zzurVarZzy == null) {
                return false;
            }
        } else {
            zzurVarZzy = null;
        }
        this.zza.zzw(this.zzb, 0);
        zzva zzvaVar = this.zzc;
        int i4 = zzvaVar.zza;
        if (!Objects.equals(zzvaVar.zzb, zzurVarZzy)) {
            this.zzc = this.zza.zzf(0, zzurVarZzy);
        }
        zzrk zzrkVar = this.zzd;
        int i5 = zzrkVar.zza;
        if (Objects.equals(zzrkVar.zzb, zzurVarZzy)) {
            return true;
        }
        this.zzd = this.zza.zzd(0, zzurVarZzy);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzvb
    public final void zzaf(int i3, @Nullable zzur zzurVar, zzun zzunVar) {
        if (zzg(0, zzurVar)) {
            this.zzc.zzc(zzf(zzunVar, zzurVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvb
    public final void zzag(int i3, @Nullable zzur zzurVar, zzui zzuiVar, zzun zzunVar) {
        if (zzg(0, zzurVar)) {
            this.zzc.zzd(zzuiVar, zzf(zzunVar, zzurVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvb
    public final void zzah(int i3, @Nullable zzur zzurVar, zzui zzuiVar, zzun zzunVar) {
        if (zzg(0, zzurVar)) {
            this.zzc.zze(zzuiVar, zzf(zzunVar, zzurVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvb
    public final void zzai(int i3, @Nullable zzur zzurVar, zzui zzuiVar, zzun zzunVar, IOException iOException, boolean z2) {
        if (zzg(0, zzurVar)) {
            this.zzc.zzf(zzuiVar, zzf(zzunVar, zzurVar), iOException, z2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvb
    public final void zzaj(int i3, @Nullable zzur zzurVar, zzui zzuiVar, zzun zzunVar) {
        if (zzg(0, zzurVar)) {
            this.zzc.zzg(zzuiVar, zzf(zzunVar, zzurVar));
        }
    }
}
