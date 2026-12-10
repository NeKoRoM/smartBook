package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes9.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbcz {
    private final long zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final zzbcz zzc;

    public zzbcz(long j3, @Nullable String str, @Nullable zzbcz zzbczVar) {
        this.zza = j3;
        this.zzb = str;
        this.zzc = zzbczVar;
    }

    public final long zza() {
        return this.zza;
    }

    @Nullable
    public final zzbcz zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zzb;
    }
}
