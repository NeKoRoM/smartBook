package com.google.android.gms.internal.mlkit_translate;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
final class zzac extends zzt {
    final /* synthetic */ zzad zza;

    zzac(zzad zzadVar) {
        this.zza = zzadVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i3) {
        zzf.zza(i3, this.zza.zzc, "index");
        int i4 = i3 + i3;
        Object obj = this.zza.zzb[i4];
        Objects.requireNonNull(obj);
        Object obj2 = this.zza.zzb[i4 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }
}
