package androidx.webkit.internal;

import android.webkit.ServiceWorkerController;
import androidx.webkit.ServiceWorkerControllerCompat;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;

/* JADX INFO: loaded from: classes11.dex */
public class ServiceWorkerControllerImpl extends ServiceWorkerControllerCompat {

    /* JADX INFO: renamed from: a */
    private ServiceWorkerController f48351a;

    /* JADX INFO: renamed from: b */
    private ServiceWorkerControllerBoundaryInterface f48352b;

    /* JADX INFO: renamed from: c */
    private final ServiceWorkerWebSettingsCompat f48353c;

    public ServiceWorkerControllerImpl() {
        ApiFeature.C3503N c3503n = WebViewFeatureInternal.f48415k;
        if (c3503n.mo41474b()) {
            this.f48351a = ApiHelperForN.m41497g();
            this.f48352b = null;
            this.f48353c = ApiHelperForN.m41499i(m41551a());
        } else {
            if (!c3503n.mo41475c()) {
                throw WebViewFeatureInternal.m41562a();
            }
            this.f48351a = null;
            ServiceWorkerControllerBoundaryInterface serviceWorkerController = WebViewGlueCommunicator.m41568d().getServiceWorkerController();
            this.f48352b = serviceWorkerController;
            this.f48353c = new ServiceWorkerWebSettingsImpl(serviceWorkerController.getServiceWorkerWebSettings());
        }
    }

    /* JADX INFO: renamed from: a */
    private ServiceWorkerController m41551a() {
        if (this.f48351a == null) {
            this.f48351a = ApiHelperForN.m41497g();
        }
        return this.f48351a;
    }
}
