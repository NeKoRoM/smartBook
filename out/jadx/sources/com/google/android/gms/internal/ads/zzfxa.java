package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
final class zzfxa implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzfxd zzb;

    zzfxa(zzfxd zzfxdVar, CharSequence charSequence) {
        this.zza = charSequence;
        this.zzb = zzfxdVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zzb.zzf(this.zza);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        zzfwi.zzb(sb, this, ", ");
        sb.append(']');
        return sb.toString();
    }
}
