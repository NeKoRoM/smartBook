package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzcry implements zzeiw {
    public final List zza;

    public zzcry(zzcrq zzcrqVar) {
        this.zza = Collections.singletonList(zzgei.zzh(zzcrqVar));
    }

    public zzcry(List list) {
        this.zza = list;
    }

    @Override // com.google.android.gms.internal.ads.zzeiw
    public final void zzr() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            zzgei.zzr((ListenableFuture) it.next(), new zzcrx(this), zzgey.zzb());
        }
    }
}
