package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
class zzo extends com.google.android.play.core.appupdate.internal.zzg {

    /* JADX INFO: renamed from: b */
    final com.google.android.play.core.appupdate.internal.zzm f85606b;

    /* JADX INFO: renamed from: c */
    final TaskCompletionSource f85607c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ zzr f85608d;

    zzo(zzr zzrVar, com.google.android.play.core.appupdate.internal.zzm zzmVar, TaskCompletionSource taskCompletionSource) {
        this.f85608d = zzrVar;
        this.f85606b = zzmVar;
        this.f85607c = taskCompletionSource;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzh
    /* JADX INFO: renamed from: r */
    public void mo78938r(Bundle bundle) {
        this.f85608d.f85613a.m78976u(this.f85607c);
        this.f85606b.m78949d("onRequestInfo", new Object[0]);
    }

    @Override // com.google.android.play.core.appupdate.internal.zzh
    public void zzb(Bundle bundle) {
        this.f85608d.f85613a.m78976u(this.f85607c);
        this.f85606b.m78949d("onCompleteUpdate", new Object[0]);
    }
}
