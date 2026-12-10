package com.google.android.gms.internal.mlkit_translate;

import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
final class zzab extends zzt {
    static final zzt zza = new zzab(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    zzab(Object[] objArr, int i3) {
        this.zzb = objArr;
        this.zzc = i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzf.zza(i3, this.zzc, "index");
        Object obj = this.zzb[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzt, com.google.android.gms.internal.mlkit_translate.zzp
    final int zza(Object[] objArr, int i3) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzp
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzp
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzp
    final Object[] zze() {
        return this.zzb;
    }
}
