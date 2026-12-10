package androidx.webkit.internal;

import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.annotation.RequiresApi;
import androidx.webkit.ServiceWorkerClientCompat;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
public class FrameworkServiceWorkerClient extends ServiceWorkerClient {

    /* JADX INFO: renamed from: a */
    private final ServiceWorkerClientCompat f48344a;

    public FrameworkServiceWorkerClient(ServiceWorkerClientCompat serviceWorkerClientCompat) {
        this.f48344a = serviceWorkerClientCompat;
    }

    @Override // android.webkit.ServiceWorkerClient
    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return this.f48344a.m41437a(webResourceRequest);
    }
}
