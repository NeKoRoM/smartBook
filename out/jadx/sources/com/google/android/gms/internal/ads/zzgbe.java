package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
final class zzgbe extends zzfzo {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    zzgbe(Object[] objArr, int i3, int i4) {
        this.zza = objArr;
        this.zzb = i3;
        this.zzc = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzfwq.zza(i3, this.zzc, "index");
        Object obj = this.zza[i3 + i3 + this.zzb];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    final boolean zzf() {
        return true;
    }
}
