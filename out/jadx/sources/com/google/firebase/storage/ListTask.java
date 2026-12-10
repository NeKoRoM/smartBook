package com.google.firebase.storage;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import com.google.firebase.storage.network.ListNetworkRequest;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
class ListTask implements Runnable {

    /* JADX INFO: renamed from: b */
    private final StorageReference f92403b;

    /* JADX INFO: renamed from: c */
    private final TaskCompletionSource f92404c;

    /* JADX INFO: renamed from: d */
    private final ExponentialBackoffSender f92405d;

    /* JADX INFO: renamed from: f */
    private final String f92406f;

    /* JADX INFO: renamed from: g */
    private final Integer f92407g;

    ListTask(StorageReference storageReference, Integer num, String str, TaskCompletionSource taskCompletionSource) {
        Preconditions.checkNotNull(storageReference);
        Preconditions.checkNotNull(taskCompletionSource);
        this.f92403b = storageReference;
        this.f92407g = num;
        this.f92406f = str;
        this.f92404c = taskCompletionSource;
        FirebaseStorage firebaseStorageM86915e = storageReference.m86915e();
        this.f92405d = new ExponentialBackoffSender(firebaseStorageM86915e.m86854a().m82279k(), firebaseStorageM86915e.m86856c(), firebaseStorageM86915e.m86855b(), firebaseStorageM86915e.m86858f());
    }

    @Override // java.lang.Runnable
    public void run() {
        ListResult listResultM86862a;
        ListNetworkRequest listNetworkRequest = new ListNetworkRequest(this.f92403b.m86916g(), this.f92403b.m86914d(), this.f92407g, this.f92406f);
        this.f92405d.m87005d(listNetworkRequest);
        if (listNetworkRequest.m87049v()) {
            try {
                listResultM86862a = ListResult.m86862a(this.f92403b.m86915e(), listNetworkRequest.m87042n());
            } catch (JSONException e3) {
                Log.e("ListTask", "Unable to parse response body. " + listNetworkRequest.m87041m(), e3);
                this.f92404c.setException(StorageException.m86869d(e3));
                return;
            }
        } else {
            listResultM86862a = null;
        }
        TaskCompletionSource taskCompletionSource = this.f92404c;
        if (taskCompletionSource != null) {
            listNetworkRequest.m87035a(taskCompletionSource, listResultM86862a);
        }
    }
}
