package com.google.android.gms.internal.mlkit_language_id_common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class zzo extends zzp {
    Object[] zza = new Object[4];
    int zzb = 0;
    boolean zzc;

    zzo(int i3) {
    }

    private final void zzb(int i3) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (length >= i3) {
            if (this.zzc) {
                this.zza = (Object[]) objArr.clone();
                this.zzc = false;
                return;
            }
            return;
        }
        int i4 = length + (length >> 1) + 1;
        if (i4 < i3) {
            int iHighestOneBit = Integer.highestOneBit(i3 - 1);
            i4 = iHighestOneBit + iHighestOneBit;
        }
        if (i4 < 0) {
            i4 = Integer.MAX_VALUE;
        }
        this.zza = Arrays.copyOf(objArr, i4);
        this.zzc = false;
    }

    public final zzo zza(Object obj) {
        obj.getClass();
        zzb(this.zzb + 1);
        Object[] objArr = this.zza;
        int i3 = this.zzb;
        this.zzb = i3 + 1;
        objArr[i3] = obj;
        return this;
    }
}
