package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
final class zzawl extends BroadcastReceiver {
    final /* synthetic */ zzawm zza;

    zzawl(zzawm zzawmVar) {
        this.zza = zzawmVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.zza.zzf();
    }
}
