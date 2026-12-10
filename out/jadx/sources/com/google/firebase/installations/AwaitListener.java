package com.google.firebase.installations;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
final class AwaitListener implements OnCompleteListener<Void> {

    /* JADX INFO: renamed from: a */
    private final CountDownLatch f90998a;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task<Void> task) {
        this.f90998a.countDown();
    }
}
