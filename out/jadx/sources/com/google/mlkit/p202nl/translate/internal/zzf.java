package com.google.mlkit.p202nl.translate.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
final class zzf extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ zzh f93591a;

    zzf(zzh zzhVar, zzh zzhVar2) {
        this.f93591a = zzhVar2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Handler handlerM87745a = MLTaskExecutor.m87742b().m87745a();
        final zzh zzhVar = this.f93591a;
        Objects.requireNonNull(zzhVar);
        handlerM87745a.post(new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zze
            @Override // java.lang.Runnable
            public final void run() {
                zzhVar.m87937g();
            }
        });
    }
}
