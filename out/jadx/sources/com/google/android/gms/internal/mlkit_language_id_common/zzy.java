package com.google.android.gms.internal.mlkit_language_id_common;

/* JADX INFO: loaded from: classes4.dex */
final class zzy extends zzu {
    static final zzu zza = new zzy(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    zzy(Object[] objArr, int i3) {
        this.zzb = objArr;
        this.zzc = i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzk.zza(i3, this.zzc, "index");
        Object obj = this.zzb[i3];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzu, com.google.android.gms.internal.mlkit_language_id_common.zzq
    final int zza(Object[] objArr, int i3) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzq
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzq
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzq
    final Object[] zze() {
        return this.zzb;
    }
}
