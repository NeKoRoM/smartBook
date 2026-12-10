package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzgdq extends zzgds {
    zzgdq(zzfzj zzfzjVar, boolean z2) {
        super(zzfzjVar, z2);
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzgds
    public final /* bridge */ /* synthetic */ Object zzG(List list) {
        ArrayList arrayListZza = zzgae.zza(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgdr zzgdrVar = (zzgdr) it.next();
            arrayListZza.add(zzgdrVar != null ? zzgdrVar.zza : null);
        }
        return Collections.unmodifiableList(arrayListZza);
    }
}
