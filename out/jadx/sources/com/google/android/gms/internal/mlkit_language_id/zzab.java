package com.google.android.gms.internal.mlkit_language_id;

/* JADX INFO: loaded from: classes4.dex */
final class zzab extends zzs {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    zzab(Object[] objArr, int i3, int i4) {
        this.zza = objArr;
        this.zzb = i3;
        this.zzc = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzi.zza(i3, this.zzc, "index");
        Object obj = this.zza[i3 + i3 + this.zzb];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }
}
