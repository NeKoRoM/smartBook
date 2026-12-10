package com.google.android.gms.internal.mlkit_language_id;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
final class zzaa extends zzv {
    private final transient zzu zza;
    private final transient zzs zzb;

    zzaa(zzu zzuVar, zzs zzsVar) {
        this.zza = zzuVar;
        this.zzb = zzsVar;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzv, com.google.android.gms.internal.mlkit_language_id.zzo, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo
    final int zza(Object[] objArr, int i3) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzv, com.google.android.gms.internal.mlkit_language_id.zzo
    /* JADX INFO: renamed from: zzd */
    public final zzae iterator() {
        return this.zzb.listIterator(0);
    }
}
