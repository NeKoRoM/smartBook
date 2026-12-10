package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes10.dex */
final class zzfxs extends zzgah {
    final /* synthetic */ zzfxu zza;

    zzfxs(zzfxu zzfxuVar) {
        this.zza = zzfxuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgah, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        return zzfyn.zza(this.zza.zza.entrySet(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzfxt(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgah, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        zzfxu zzfxuVar = this.zza;
        zzfyh.zzo(zzfxuVar.zzb, entry.getKey());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgah
    final Map zza() {
        return this.zza;
    }
}
