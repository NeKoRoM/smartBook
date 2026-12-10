package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes13.dex */
final class zzot extends BroadcastReceiver {
    final /* synthetic */ zzov zza;

    /* synthetic */ zzot(zzov zzovVar, zzou zzouVar) {
        this.zza = zzovVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (isInitialStickyBroadcast()) {
            return;
        }
        zzov zzovVar = this.zza;
        zzovVar.zzj(zzop.zzd(context, intent, zzovVar.zzh, zzovVar.zzg));
    }
}
