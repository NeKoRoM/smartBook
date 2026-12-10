package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes11.dex */
final class zzc extends ResultReceiver {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ TaskCompletionSource f85712b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzc(zzd zzdVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f85712b = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i3, Bundle bundle) {
        this.f85712b.trySetResult(null);
    }
}
