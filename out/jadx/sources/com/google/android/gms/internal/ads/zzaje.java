package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class zzaje {
    public final int zza;
    public final int zzb;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final zzad zzf;
    public final int zzg;

    @Nullable
    public final long[] zzh;

    @Nullable
    public final long[] zzi;
    public final int zzj;

    @Nullable
    private final zzajf[] zzk;

    public zzaje(int i3, int i4, long j3, long j4, long j5, zzad zzadVar, int i5, @Nullable zzajf[] zzajfVarArr, int i6, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = j3;
        this.zzd = j4;
        this.zze = j5;
        this.zzf = zzadVar;
        this.zzg = i5;
        this.zzk = zzajfVarArr;
        this.zzj = i6;
        this.zzh = jArr;
        this.zzi = jArr2;
    }

    @Nullable
    public final zzajf zza(int i3) {
        return this.zzk[i3];
    }
}
