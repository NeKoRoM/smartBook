package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes6.dex */
final class zzfoa extends BroadcastReceiver {
    final /* synthetic */ zzfob zza;

    zzfoa(zzfob zzfobVar) {
        this.zza = zzfobVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            zzfob zzfobVar = this.zza;
            zzfobVar.zzd(true, zzfobVar.zzd);
            this.zza.zzc = true;
        } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            zzfob zzfobVar2 = this.zza;
            zzfobVar2.zzd(false, zzfobVar2.zzd);
            this.zza.zzc = false;
        }
    }
}
