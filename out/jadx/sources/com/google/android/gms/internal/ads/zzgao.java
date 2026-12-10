package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
final class zzgao extends zzgas {
    final /* synthetic */ Comparator zza;

    zzgao(Comparator comparator) {
        this.zza = comparator;
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    final Map zza() {
        return new TreeMap(this.zza);
    }
}
