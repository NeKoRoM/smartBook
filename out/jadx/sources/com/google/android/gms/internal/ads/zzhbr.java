package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes11.dex */
final class zzhbr extends zzhbt {
    zzhbr(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final byte zza(long j3) {
        return Memory.peekByte((int) j3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final double zzb(Object obj, long j3) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j3));
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final float zzc(Object obj, long j3) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j3));
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final void zzd(long j3, byte[] bArr, long j4, long j5) {
        Memory.peekByteArray((int) j3, bArr, (int) j4, (int) j5);
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final void zze(Object obj, long j3, boolean z2) {
        if (zzhbu.zzb) {
            zzhbu.zzG(obj, j3, z2 ? (byte) 1 : (byte) 0);
        } else {
            zzhbu.zzH(obj, j3, z2 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final void zzf(Object obj, long j3, byte b3) {
        if (zzhbu.zzb) {
            zzhbu.zzG(obj, j3, b3);
        } else {
            zzhbu.zzH(obj, j3, b3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final void zzg(Object obj, long j3, double d3) {
        this.zza.putLong(obj, j3, Double.doubleToLongBits(d3));
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final void zzh(Object obj, long j3, float f3) {
        this.zza.putInt(obj, j3, Float.floatToIntBits(f3));
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final boolean zzi(Object obj, long j3) {
        return zzhbu.zzb ? zzhbu.zzw(obj, j3) : zzhbu.zzx(obj, j3);
    }
}
