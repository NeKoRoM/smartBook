package com.google.firebase.storage;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import com.google.firebase.storage.network.DeleteNetworkRequest;

/* JADX INFO: loaded from: classes13.dex */
class DeleteStorageTask implements Runnable {

    /* JADX INFO: renamed from: b */
    private StorageReference f92372b;

    /* JADX INFO: renamed from: c */
    private TaskCompletionSource f92373c;

    /* JADX INFO: renamed from: d */
    private ExponentialBackoffSender f92374d;

    @Override // java.lang.Runnable
    public void run() {
        DeleteNetworkRequest deleteNetworkRequest = new DeleteNetworkRequest(this.f92372b.m86916g(), this.f92372b.m86914d());
        this.f92374d.m87005d(deleteNetworkRequest);
        deleteNetworkRequest.m87035a(this.f92373c, null);
    }
}
