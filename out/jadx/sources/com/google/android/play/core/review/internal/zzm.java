package com.google.android.play.core.review.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes7.dex */
final class zzm extends zzj {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f85682c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ zzj f85683d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ zzt f85684f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzm(zzt zztVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, zzj zzjVar) {
        super(taskCompletionSource);
        this.f85682c = taskCompletionSource2;
        this.f85683d = zzjVar;
        this.f85684f = zztVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    /* JADX INFO: renamed from: a */
    public final void mo79037a() {
        synchronized (this.f85684f.f85696f) {
            try {
                zzt.m79051n(this.f85684f, this.f85682c);
                if (this.f85684f.f85701k.getAndIncrement() > 0) {
                    this.f85684f.f85692b.m79035c("Already connected to the service.", new Object[0]);
                }
                zzt.m79053p(this.f85684f, this.f85683d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
