package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
final class zzgba extends zzfzo {
    static final zzfzo zza = new zzgba(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    zzgba(Object[] objArr, int i3) {
        this.zzb = objArr;
        this.zzc = i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzfwq.zza(i3, this.zzc, "index");
        Object obj = this.zzb[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfzo, com.google.android.gms.internal.ads.zzfzj
    final int zza(Object[] objArr, int i3) {
        System.arraycopy(this.zzb, 0, objArr, i3, this.zzc);
        return i3 + this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    final Object[] zzg() {
        return this.zzb;
    }
}
