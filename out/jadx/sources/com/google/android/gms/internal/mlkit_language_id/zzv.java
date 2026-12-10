package com.google.android.gms.internal.mlkit_language_id;

import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzv extends zzo implements Set {

    @CheckForNull
    private transient zzs zza;

    zzv() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzad.zza(this);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: zzd */
    public abstract zzae iterator();

    public final zzs zzf() {
        zzs zzsVar = this.zza;
        if (zzsVar != null) {
            return zzsVar;
        }
        zzs zzsVarZzg = zzg();
        this.zza = zzsVarZzg;
        return zzsVarZzg;
    }

    zzs zzg() {
        return zzs.zzg(toArray());
    }
}
