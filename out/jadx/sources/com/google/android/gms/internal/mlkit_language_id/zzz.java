package com.google.android.gms.internal.mlkit_language_id;

import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
final class zzz extends zzv {
    private final transient zzu zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    zzz(zzu zzuVar, Object[] objArr, int i3, int i4) {
        this.zza = zzuVar;
        this.zzb = objArr;
        this.zzc = i4;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.zza.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzv, com.google.android.gms.internal.mlkit_language_id.zzo, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return zzf().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo
    final int zza(Object[] objArr, int i3) {
        return zzf().zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzv, com.google.android.gms.internal.mlkit_language_id.zzo
    /* JADX INFO: renamed from: zzd */
    public final zzae iterator() {
        return zzf().listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzv
    final zzs zzg() {
        return new zzy(this);
    }
}
