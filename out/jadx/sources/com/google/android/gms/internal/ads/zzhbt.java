package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
abstract class zzhbt {
    final Unsafe zza;

    zzhbt(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract byte zza(long j3);

    public abstract double zzb(Object obj, long j3);

    public abstract float zzc(Object obj, long j3);

    public abstract void zzd(long j3, byte[] bArr, long j4, long j5);

    public abstract void zze(Object obj, long j3, boolean z2);

    public abstract void zzf(Object obj, long j3, byte b3);

    public abstract void zzg(Object obj, long j3, double d3);

    public abstract void zzh(Object obj, long j3, float f3);

    public abstract boolean zzi(Object obj, long j3);
}
