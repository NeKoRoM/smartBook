package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes13.dex */
public final class zzdv {
    private int zza;
    private int zzb;
    private long[] zzc;
    private int zzd;

    public zzdv() {
        throw null;
    }

    public zzdv(int i3) {
        int i4 = 16;
        if (Integer.bitCount(16) != 1) {
            int iHighestOneBit = Integer.highestOneBit(15);
            i4 = iHighestOneBit + iHighestOneBit;
        }
        this.zza = 0;
        this.zzb = 0;
        long[] jArr = new long[i4];
        this.zzc = jArr;
        this.zzd = jArr.length - 1;
    }

    public final long zza() {
        if (this.zzb != 0) {
            return this.zzc[this.zza];
        }
        throw new NoSuchElementException();
    }

    public final long zzb() {
        int i3 = this.zzb;
        if (i3 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.zzc;
        int i4 = this.zza;
        long j3 = jArr[i4];
        this.zza = this.zzd & (i4 + 1);
        this.zzb = i3 - 1;
        return j3;
    }

    public final void zzc() {
        this.zza = 0;
        this.zzb = 0;
    }

    public final boolean zzd() {
        return this.zzb == 0;
    }
}
