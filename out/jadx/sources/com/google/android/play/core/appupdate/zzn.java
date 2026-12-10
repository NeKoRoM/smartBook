package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes11.dex */
final class zzn extends com.google.android.play.core.appupdate.internal.zzn {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f85603c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f85604d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ zzr f85605f;

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.appupdate.internal.zzf] */
    @Override // com.google.android.play.core.appupdate.internal.zzn
    /* JADX INFO: renamed from: a */
    protected final void mo78951a() {
        try {
            this.f85605f.f85613a.m78973e().mo78936z(this.f85605f.f85614b, zzr.m78994h(), new zzp(this.f85605f, this.f85603c));
        } catch (RemoteException e3) {
            zzr.f85611e.m78948c(e3, "completeUpdate(%s)", this.f85604d);
            this.f85603c.trySetException(new RuntimeException(e3));
        }
    }
}
