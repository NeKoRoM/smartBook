package com.google.android.gms.games.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zzr extends zzay {
    final /* synthetic */ zzbq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzr(zzbq zzbqVar) {
        super(null);
        this.zza = zzbqVar;
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void notifyListener(Object obj) {
        this.zza.zza(obj);
    }
}
