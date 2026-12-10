package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes11.dex */
final class zze extends ResultReceiver {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ TaskCompletionSource f85587b;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i3, Bundle bundle) {
        if (i3 == 1) {
            this.f85587b.trySetResult(-1);
        } else if (i3 != 2) {
            this.f85587b.trySetResult(1);
        } else {
            this.f85587b.trySetResult(0);
        }
    }
}
