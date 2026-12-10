package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfzq {
    Object[] zza;
    int zzb;
    zzfzp zzc;

    public zzfzq() {
        this(4);
    }

    zzfzq(int i3) {
        this.zza = new Object[i3 + i3];
        this.zzb = 0;
    }

    private final void zzd(int i3) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i4 = i3 + i3;
        if (i4 > length) {
            this.zza = Arrays.copyOf(objArr, zzfzi.zze(length, i4));
        }
    }

    public final zzfzq zza(Object obj, Object obj2) {
        zzd(this.zzb + 1);
        zzfyl.zzb(obj, obj2);
        Object[] objArr = this.zza;
        int i3 = this.zzb;
        int i4 = i3 + i3;
        objArr[i4] = obj;
        objArr[i4 + 1] = obj2;
        this.zzb = i3 + 1;
        return this;
    }

    public final zzfzq zzb(Iterable iterable) {
        if (iterable instanceof Collection) {
            zzd(this.zzb + ((Collection) iterable).size());
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzfzr zzc() {
        zzfzp zzfzpVar = this.zzc;
        if (zzfzpVar != null) {
            throw zzfzpVar.zza();
        }
        zzgbf zzgbfVarZzj = zzgbf.zzj(this.zzb, this.zza, this);
        zzfzp zzfzpVar2 = this.zzc;
        if (zzfzpVar2 == null) {
            return zzgbfVarZzj;
        }
        throw zzfzpVar2.zza();
    }
}
