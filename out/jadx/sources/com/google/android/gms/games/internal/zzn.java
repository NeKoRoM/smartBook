package com.google.android.gms.games.internal;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.games.VideosClient;

/* JADX INFO: loaded from: classes13.dex */
final class zzn extends zzaw {
    zzn(ListenerHolder listenerHolder) {
        super(listenerHolder);
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzcb
    public final void zzd(final int i3) {
        zzw(new zzbq() { // from class: com.google.android.gms.games.internal.zzm
            @Override // com.google.android.gms.games.internal.zzbq
            public final void zza(Object obj) {
                ((VideosClient.OnCaptureOverlayStateListener) obj).onCaptureOverlayStateChanged(i3);
            }
        });
    }
}
