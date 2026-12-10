package com.google.firebase.storage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import com.google.firebase.storage.network.GetMetadataNetworkRequest;
import org.json.JSONException;

/* JADX INFO: loaded from: classes12.dex */
class GetMetadataTask implements Runnable {

    /* JADX INFO: renamed from: b */
    private StorageReference f92396b;

    /* JADX INFO: renamed from: c */
    private TaskCompletionSource f92397c;

    /* JADX INFO: renamed from: d */
    private StorageMetadata f92398d;

    /* JADX INFO: renamed from: f */
    private ExponentialBackoffSender f92399f;

    @Override // java.lang.Runnable
    public void run() {
        GetMetadataNetworkRequest getMetadataNetworkRequest = new GetMetadataNetworkRequest(this.f92396b.m86916g(), this.f92396b.m86914d());
        this.f92399f.m87005d(getMetadataNetworkRequest);
        if (getMetadataNetworkRequest.m87049v()) {
            try {
                this.f92398d = new StorageMetadata.Builder(getMetadataNetworkRequest.m87042n(), this.f92396b).m86899a();
            } catch (JSONException e3) {
                Log.e("GetMetadataTask", "Unable to parse resulting metadata. " + getMetadataNetworkRequest.m87041m(), e3);
                this.f92397c.setException(StorageException.m86869d(e3));
                return;
            }
        }
        TaskCompletionSource taskCompletionSource = this.f92397c;
        if (taskCompletionSource != null) {
            getMetadataNetworkRequest.m87035a(taskCompletionSource, this.f92398d);
        }
    }
}
