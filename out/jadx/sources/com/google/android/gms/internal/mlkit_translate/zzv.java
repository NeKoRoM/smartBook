package com.google.android.gms.internal.mlkit_translate;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class zzv {
    Object[] zza = new Object[8];
    int zzb = 0;
    zzu zzc;

    public final zzv zza(Object obj, Object obj2) {
        int i3 = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i4 = i3 + i3;
        if (i4 > length) {
            this.zza = Arrays.copyOf(objArr, zzo.zzb(length, i4));
        }
        zzl.zza(obj, obj2);
        Object[] objArr2 = this.zza;
        int i5 = this.zzb;
        int i6 = i5 + i5;
        objArr2[i6] = obj;
        objArr2[i6 + 1] = obj2;
        this.zzb = i5 + 1;
        return this;
    }

    public final zzw zzb() {
        zzu zzuVar = this.zzc;
        if (zzuVar != null) {
            throw zzuVar.zza();
        }
        zzag zzagVarZzi = zzag.zzi(this.zzb, this.zza, this);
        zzu zzuVar2 = this.zzc;
        if (zzuVar2 == null) {
            return zzagVarZzi;
        }
        throw zzuVar2.zza();
    }
}
