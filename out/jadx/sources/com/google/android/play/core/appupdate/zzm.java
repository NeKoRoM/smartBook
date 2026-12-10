package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes13.dex */
final class zzm extends com.google.android.play.core.appupdate.internal.zzn {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f85600c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ TaskCompletionSource f85601d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ zzr f85602f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzm(zzr zzrVar, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f85602f = zzrVar;
        this.f85600c = str;
        this.f85601d = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.appupdate.internal.zzf] */
    @Override // com.google.android.play.core.appupdate.internal.zzn
    /* JADX INFO: renamed from: a */
    protected final void mo78951a() {
        try {
            ?? M78973e = this.f85602f.f85613a.m78973e();
            zzr zzrVar = this.f85602f;
            M78973e.mo78935B(zzrVar.f85614b, zzr.m78989b(zzrVar, this.f85600c), new zzq(this.f85602f, this.f85601d, this.f85600c));
        } catch (RemoteException e3) {
            zzr.f85611e.m78948c(e3, "requestUpdateInfo(%s)", this.f85600c);
            this.f85601d.trySetException(new RuntimeException(e3));
        }
    }
}
