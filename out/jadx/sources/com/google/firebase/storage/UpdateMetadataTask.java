package com.google.firebase.storage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import com.google.firebase.storage.network.UpdateMetadataNetworkRequest;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
class UpdateMetadataTask implements Runnable {

    /* JADX INFO: renamed from: b */
    private final StorageReference f92493b;

    /* JADX INFO: renamed from: c */
    private final TaskCompletionSource f92494c;

    /* JADX INFO: renamed from: d */
    private final StorageMetadata f92495d;

    /* JADX INFO: renamed from: f */
    private StorageMetadata f92496f;

    /* JADX INFO: renamed from: g */
    private ExponentialBackoffSender f92497g;

    @Override // java.lang.Runnable
    public void run() {
        UpdateMetadataNetworkRequest updateMetadataNetworkRequest = new UpdateMetadataNetworkRequest(this.f92493b.m86916g(), this.f92493b.m86914d(), this.f92495d.m86891q());
        this.f92497g.m87005d(updateMetadataNetworkRequest);
        if (updateMetadataNetworkRequest.m87049v()) {
            try {
                this.f92496f = new StorageMetadata.Builder(updateMetadataNetworkRequest.m87042n(), this.f92493b).m86899a();
            } catch (JSONException e3) {
                Log.e("UpdateMetadataTask", "Unable to parse a valid JSON object from resulting metadata:" + updateMetadataNetworkRequest.m87041m(), e3);
                this.f92494c.setException(StorageException.m86869d(e3));
                return;
            }
        }
        TaskCompletionSource taskCompletionSource = this.f92494c;
        if (taskCompletionSource != null) {
            updateMetadataNetworkRequest.m87035a(taskCompletionSource, this.f92496f);
        }
    }
}
