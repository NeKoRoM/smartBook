package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdu {
    private int zza;
    private long[] zzb;

    public zzdu() {
        throw null;
    }

    public zzdu(int i3) {
        this.zzb = new long[i3];
    }

    public final int zza() {
        return this.zza;
    }

    public final long zzb(int i3) {
        if (i3 >= 0 && i3 < this.zza) {
            return this.zzb[i3];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i3 + ", size is " + this.zza);
    }

    public final void zzc(long j3) {
        int i3 = this.zza;
        long[] jArr = this.zzb;
        if (i3 == jArr.length) {
            this.zzb = Arrays.copyOf(jArr, i3 + i3);
        }
        long[] jArr2 = this.zzb;
        int i4 = this.zza;
        this.zza = i4 + 1;
        jArr2[i4] = j3;
    }

    public final void zzd(long[] jArr) {
        int i3 = this.zza;
        int length = jArr.length;
        int i4 = i3 + length;
        long[] jArr2 = this.zzb;
        int length2 = jArr2.length;
        if (i4 > length2) {
            this.zzb = Arrays.copyOf(jArr2, Math.max(length2 + length2, i4));
        }
        System.arraycopy(jArr, 0, this.zzb, this.zza, length);
        this.zza = i4;
    }
}
