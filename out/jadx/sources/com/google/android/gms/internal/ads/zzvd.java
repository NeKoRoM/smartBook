package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes6.dex */
final class zzvd implements zzyd {
    private final zzyd zza;
    private final zzbw zzb;

    public zzvd(zzyd zzydVar, zzbw zzbwVar) {
        this.zza = zzydVar;
        this.zzb = zzbwVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzvd)) {
            return false;
        }
        zzvd zzvdVar = (zzvd) obj;
        return this.zza.equals(zzvdVar.zza) && this.zzb.equals(zzvdVar.zzb);
    }

    public final int hashCode() {
        return ((this.zzb.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.zza.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final int zza(int i3) {
        return this.zza.zza(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final int zzb(int i3) {
        return this.zza.zzb(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final int zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final zzad zzd(int i3) {
        return this.zzb.zzb(this.zza.zza(i3));
    }

    @Override // com.google.android.gms.internal.ads.zzyh
    public final zzbw zze() {
        return this.zzb;
    }
}
