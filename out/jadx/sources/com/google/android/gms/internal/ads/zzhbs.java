package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes8.dex */
final class zzhbs extends zzhbt {
    zzhbs(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final byte zza(long j3) {
        return Memory.peekByte(j3);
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
        Memory.peekByteArray(j3, bArr, (int) j4, (int) j5);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzhbu.zzk(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzhbu.zzl(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z2' boolean)' in method call: com.google.android.gms.internal.ads.zzhbu.zzk(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z2' boolean)' in method call: com.google.android.gms.internal.ads.zzhbu.zzl(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.ads.zzhbt
    public final void zze(Object obj, long j3, boolean z2) {
        if (zzhbu.zzb) {
            zzhbu.zzk(obj, j3, z2);
        } else {
            zzhbu.zzl(obj, j3, z2);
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
