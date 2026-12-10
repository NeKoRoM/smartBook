package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzjo {
    private int zznz;
    private int zzoa;
    private boolean zzob;

    private zzjo() {
        this.zznz = 100;
        this.zzoa = Integer.MAX_VALUE;
        this.zzob = false;
    }

    static zzjo zza(byte[] bArr, int i3, int i4, boolean z2) {
        zzjq zzjqVar = new zzjq(bArr, 0, i4, false);
        try {
            zzjqVar.zzv(i4);
            return zzjqVar;
        } catch (zzkq e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public static long zzk(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    public static int zzw(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    public abstract int zzbz();

    public abstract int zzv(int i3) throws zzkq;
}
