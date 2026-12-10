package com.google.android.gms.games.internal;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes13.dex */
class zzaw extends zza {
    private final ListenerHolder zza;

    zzaw(ListenerHolder listenerHolder) {
        this.zza = (ListenerHolder) Preconditions.checkNotNull(listenerHolder, "Callback must not be null");
    }

    final void zzw(zzbq zzbqVar) {
        ListenerHolder listenerHolder = this.zza;
        int i3 = zzbz.zze;
        listenerHolder.notifyListener(new zzr(zzbqVar));
    }
}
