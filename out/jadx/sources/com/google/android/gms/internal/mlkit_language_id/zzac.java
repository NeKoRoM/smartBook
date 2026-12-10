package com.google.android.gms.internal.mlkit_language_id;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes11.dex */
final class zzac extends zzu {
    static final zzu zza = new zzac(null, new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    private zzac(@CheckForNull Object obj, Object[] objArr, int i3) {
        this.zzb = objArr;
        this.zzc = i3;
    }

    static zzac zzg(int i3, Object[] objArr, zzt zztVar) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        zzl.zza(obj, obj2);
        return new zzac(null, objArr, 1);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    @Override // com.google.android.gms.internal.mlkit_language_id.zzu, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        Object obj2;
        Object[] objArr = this.zzb;
        int i3 = this.zzc;
        if (obj != null && i3 == 1) {
            Object obj3 = objArr[0];
            obj3.getClass();
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
            } else {
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzu
    final zzo zza() {
        return new zzab(this.zzb, 1, this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzu
    final zzv zzd() {
        return new zzz(this, this.zzb, 0, this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzu
    final zzv zze() {
        return new zzaa(this, new zzab(this.zzb, 0, this.zzc));
    }
}
