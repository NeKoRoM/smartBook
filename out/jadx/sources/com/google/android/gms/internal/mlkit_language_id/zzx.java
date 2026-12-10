package com.google.android.gms.internal.mlkit_language_id;

/* JADX INFO: loaded from: classes8.dex */
final class zzx extends zzs {
    static final zzs zza = new zzx(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    zzx(Object[] objArr, int i3) {
        this.zzb = objArr;
        this.zzc = i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzi.zza(i3, this.zzc, "index");
        Object obj = this.zzb[i3];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzs, com.google.android.gms.internal.mlkit_language_id.zzo
    final int zza(Object[] objArr, int i3) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzo
    final Object[] zze() {
        return this.zzb;
    }
}
