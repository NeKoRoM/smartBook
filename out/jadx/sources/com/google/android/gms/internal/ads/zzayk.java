package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes7.dex */
final class zzayk extends BroadcastReceiver {
    final /* synthetic */ zzayn zza;

    zzayk(zzayn zzaynVar) {
        this.zza = zzaynVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.zza.zzj(3);
    }
}
