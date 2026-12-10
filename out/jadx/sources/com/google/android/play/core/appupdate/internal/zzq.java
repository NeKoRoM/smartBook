package com.google.android.play.core.appupdate.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes13.dex */
final class zzq extends zzn {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f85547c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ zzn f85548d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ zzx f85549f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzq(zzx zzxVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, zzn zznVar) {
        super(taskCompletionSource);
        this.f85549f = zzxVar;
        this.f85547c = taskCompletionSource2;
        this.f85548d = zznVar;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzn
    /* JADX INFO: renamed from: a */
    public final void mo78951a() {
        synchronized (this.f85549f.f85561f) {
            try {
                zzx.m78965n(this.f85549f, this.f85547c);
                if (this.f85549f.f85566k.getAndIncrement() > 0) {
                    this.f85549f.f85557b.m78949d("Already connected to the service.", new Object[0]);
                }
                zzx.m78967p(this.f85549f, this.f85548d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
