package com.google.android.gms.internal.mlkit_translate;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzaf extends zzt {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    zzaf(Object[] objArr, int i3, int i4) {
        this.zza = objArr;
        this.zzb = i3;
        this.zzc = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzf.zza(i3, this.zzc, "index");
        Object obj = this.zza[i3 + i3 + this.zzb];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }
}
