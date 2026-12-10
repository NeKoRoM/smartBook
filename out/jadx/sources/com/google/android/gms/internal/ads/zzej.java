package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class zzej {
    private long[] zza;
    private Object[] zzb;
    private int zzc;
    private int zzd;

    public zzej() {
        throw null;
    }

    public zzej(int i3) {
        this.zza = new long[10];
        this.zzb = new Object[10];
    }

    @Nullable
    private final Object zzf() {
        zzdb.zzf(this.zzd > 0);
        Object[] objArr = this.zzb;
        int i3 = this.zzc;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.zzc = (i3 + 1) % objArr.length;
        this.zzd--;
        return obj;
    }

    public final synchronized int zza() {
        return this.zzd;
    }

    @Nullable
    public final synchronized Object zzb() {
        if (this.zzd == 0) {
            return null;
        }
        return zzf();
    }

    @Nullable
    public final synchronized Object zzc(long j3) {
        Object objZzf;
        objZzf = null;
        while (this.zzd > 0 && j3 - this.zza[this.zzc] >= 0) {
            objZzf = zzf();
        }
        return objZzf;
    }

    public final synchronized void zzd(long j3, Object obj) {
        try {
            int i3 = this.zzd;
            if (i3 > 0) {
                if (j3 <= this.zza[((this.zzc + i3) - 1) % this.zzb.length]) {
                    zze();
                }
            }
            int length = this.zzb.length;
            if (this.zzd >= length) {
                int i4 = length + length;
                long[] jArr = new long[i4];
                Object[] objArr = new Object[i4];
                int i5 = this.zzc;
                int i6 = length - i5;
                System.arraycopy(this.zza, i5, jArr, 0, i6);
                System.arraycopy(this.zzb, this.zzc, objArr, 0, i6);
                int i7 = this.zzc;
                if (i7 > 0) {
                    System.arraycopy(this.zza, 0, jArr, i6, i7);
                    System.arraycopy(this.zzb, 0, objArr, i6, this.zzc);
                }
                this.zza = jArr;
                this.zzb = objArr;
                this.zzc = 0;
            }
            int i8 = this.zzc;
            int i9 = this.zzd;
            Object[] objArr2 = this.zzb;
            int length2 = (i8 + i9) % objArr2.length;
            this.zza[length2] = j3;
            objArr2[length2] = obj;
            this.zzd = i9 + 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zze() {
        this.zzc = 0;
        this.zzd = 0;
        Arrays.fill(this.zzb, (Object) null);
    }
}
