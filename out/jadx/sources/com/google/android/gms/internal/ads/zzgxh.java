package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
final class zzgxh extends zzgxi {
    final /* synthetic */ zzgxp zza;
    private int zzb = 0;
    private final int zzc;

    zzgxh(zzgxp zzgxpVar) {
        this.zza = zzgxpVar;
        this.zzc = zzgxpVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final byte zza() {
        int i3 = this.zzb;
        if (i3 >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i3 + 1;
        return this.zza.zzb(i3);
    }
}
