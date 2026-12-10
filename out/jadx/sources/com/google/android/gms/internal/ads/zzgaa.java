package com.google.android.gms.internal.ads;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes6.dex */
final class zzgaa extends zzgbt {
    final /* synthetic */ zzgab zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgaa(zzgab zzgabVar, ListIterator listIterator) {
        super(listIterator);
        this.zza = zzgabVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    final Object zza(Object obj) {
        return this.zza.zzb.apply(obj);
    }
}
