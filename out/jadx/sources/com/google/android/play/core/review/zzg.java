package com.google.android.play.core.review;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzt;

/* JADX INFO: loaded from: classes.dex */
class zzg extends com.google.android.play.core.review.internal.zzg {

    /* JADX INFO: renamed from: b */
    final com.google.android.play.core.review.internal.zzi f85717b;

    /* JADX INFO: renamed from: c */
    final TaskCompletionSource f85718c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ zzi f85719d;

    zzg(zzi zziVar, com.google.android.play.core.review.internal.zzi zziVar2, TaskCompletionSource taskCompletionSource) {
        this.f85719d = zziVar;
        this.f85717b = zziVar2;
        this.f85718c = taskCompletionSource;
    }

    @Override // com.google.android.play.core.review.internal.zzh
    public void zzb(Bundle bundle) {
        zzt zztVar = this.f85719d.f85721a;
        if (zztVar != null) {
            zztVar.m79062u(this.f85718c);
        }
        this.f85717b.m79035c("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
