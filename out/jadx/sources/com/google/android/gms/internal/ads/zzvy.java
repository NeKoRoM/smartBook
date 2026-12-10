package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class zzvy implements zzym {
    public long zza;
    public long zzb;

    @Nullable
    public zzyl zzc;

    @Nullable
    public zzvy zzd;

    public zzvy(long j3, int i3) {
        zze(j3, 65536);
    }

    public final int zza(long j3) {
        long j4 = j3 - this.zza;
        int i3 = this.zzc.zzb;
        return (int) j4;
    }

    public final zzvy zzb() {
        this.zzc = null;
        zzvy zzvyVar = this.zzd;
        this.zzd = null;
        return zzvyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzym
    public final zzyl zzc() {
        zzyl zzylVar = this.zzc;
        zzylVar.getClass();
        return zzylVar;
    }

    @Override // com.google.android.gms.internal.ads.zzym
    @Nullable
    public final zzym zzd() {
        zzvy zzvyVar = this.zzd;
        if (zzvyVar == null || zzvyVar.zzc == null) {
            return null;
        }
        return zzvyVar;
    }

    public final void zze(long j3, int i3) {
        zzdb.zzf(this.zzc == null);
        this.zza = j3;
        this.zzb = j3 + PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
    }
}
