package com.google.firebase.storage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import com.google.firebase.storage.network.GetMetadataNetworkRequest;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
class GetDownloadUrlTask implements Runnable {

    /* JADX INFO: renamed from: b */
    private StorageReference f92393b;

    /* JADX INFO: renamed from: c */
    private TaskCompletionSource f92394c;

    /* JADX INFO: renamed from: d */
    private ExponentialBackoffSender f92395d;

    /* JADX INFO: renamed from: a */
    private Uri m86861a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("downloadTokens");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        String str = strOptString.split(StringUtils.COMMA, -1)[0];
        Uri.Builder builderBuildUpon = this.f92393b.m86916g().m87014c().buildUpon();
        builderBuildUpon.appendQueryParameter("alt", C14170v8.h.f104142I0);
        builderBuildUpon.appendQueryParameter("token", str);
        return builderBuildUpon.build();
    }

    @Override // java.lang.Runnable
    public void run() {
        GetMetadataNetworkRequest getMetadataNetworkRequest = new GetMetadataNetworkRequest(this.f92393b.m86916g(), this.f92393b.m86914d());
        this.f92395d.m87005d(getMetadataNetworkRequest);
        Uri uriM86861a = getMetadataNetworkRequest.m87049v() ? m86861a(getMetadataNetworkRequest.m87042n()) : null;
        TaskCompletionSource taskCompletionSource = this.f92394c;
        if (taskCompletionSource != null) {
            getMetadataNetworkRequest.m87035a(taskCompletionSource, uriM86861a);
        }
    }
}
