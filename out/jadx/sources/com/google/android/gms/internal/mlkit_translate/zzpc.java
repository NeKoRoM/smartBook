package com.google.android.gms.internal.mlkit_translate;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class zzpc {
    private final String zza;
    private final zzpa zzc;
    private final String zze;
    private final zzoz zzf;
    private final String zzb = null;
    private final String zzd = null;
    private final Long zzg = null;
    private final Boolean zzh = null;
    private final Boolean zzi = null;

    /* synthetic */ zzpc(zzoy zzoyVar, zzpb zzpbVar) {
        this.zza = zzoyVar.zza;
        this.zzc = zzoyVar.zzb;
        this.zze = zzoyVar.zzc;
        this.zzf = zzoyVar.zzd;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzpc)) {
            return false;
        }
        zzpc zzpcVar = (zzpc) obj;
        return Objects.equal(this.zza, zzpcVar.zza) && Objects.equal(null, null) && Objects.equal(this.zzc, zzpcVar.zzc) && Objects.equal(null, null) && Objects.equal(this.zze, zzpcVar.zze) && Objects.equal(this.zzf, zzpcVar.zzf) && Objects.equal(null, null) && Objects.equal(null, null) && Objects.equal(null, null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze, this.zzf, null, null, null);
    }

    @Nullable
    @zzbs(zza = 6)
    public final zzoz zza() {
        return this.zzf;
    }

    @Nullable
    @zzbs(zza = 3)
    public final zzpa zzb() {
        return this.zzc;
    }

    @Nullable
    @zzbs(zza = 5)
    public final String zzc() {
        return this.zze;
    }

    @Nullable
    @zzbs(zza = 1)
    public final String zzd() {
        return this.zza;
    }
}
