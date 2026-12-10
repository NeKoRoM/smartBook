package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes6.dex */
abstract class zzgds extends zzgdi {

    @CheckForNull
    private List zza;

    zzgds(zzfzj zzfzjVar, boolean z2) {
        super(zzfzjVar, z2, true);
        List listEmptyList = zzfzjVar.isEmpty() ? Collections.emptyList() : zzgae.zza(zzfzjVar.size());
        for (int i3 = 0; i3 < zzfzjVar.size(); i3++) {
            listEmptyList.add(null);
        }
        this.zza = listEmptyList;
    }

    abstract Object zzG(List list);

    @Override // com.google.android.gms.internal.ads.zzgdi
    final void zzf(int i3, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i3, new zzgdr(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdi
    final void zzu() {
        List list = this.zza;
        if (list != null) {
            zzc(zzG(list));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdi
    final void zzy(int i3) {
        super.zzy(i3);
        this.zza = null;
    }
}
