package com.google.android.gms.internal.mlkit_language_id;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes14.dex */
final class zzy extends zzs {
    final /* synthetic */ zzz zza;

    zzy(zzz zzzVar) {
        this.zza = zzzVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i3) {
        zzi.zza(i3, this.zza.zzc, "index");
        zzz zzzVar = this.zza;
        int i4 = i3 + i3;
        Object obj = zzzVar.zzb[i4];
        obj.getClass();
        Object obj2 = zzzVar.zzb[i4 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }
}
