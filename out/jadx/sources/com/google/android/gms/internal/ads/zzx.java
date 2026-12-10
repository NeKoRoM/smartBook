package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes3.dex */
public final class zzx {
    private final SparseBooleanArray zza = new SparseBooleanArray();
    private boolean zzb;

    public final zzx zza(int i3) {
        zzdb.zzf(!this.zzb);
        this.zza.append(i3, true);
        return this;
    }

    public final zzz zzb() {
        zzdb.zzf(!this.zzb);
        this.zzb = true;
        return new zzz(this.zza, null);
    }
}
