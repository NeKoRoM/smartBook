package com.google.android.gms.internal.location;

/* JADX INFO: loaded from: classes6.dex */
final class zzbq<E> extends zzbo<E> {
    private final zzbs<E> zza;

    zzbq(zzbs<E> zzbsVar, int i3) {
        super(zzbsVar.size(), i3);
        this.zza = zzbsVar;
    }

    @Override // com.google.android.gms.internal.location.zzbo
    protected final E zza(int i3) {
        return this.zza.get(i3);
    }
}
