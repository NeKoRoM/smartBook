package androidx.webkit.internal;

import androidx.webkit.TracingController;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;

/* JADX INFO: loaded from: classes10.dex */
public class TracingControllerImpl extends TracingController {

    /* JADX INFO: renamed from: a */
    private android.webkit.TracingController f48359a;

    /* JADX INFO: renamed from: b */
    private TracingControllerBoundaryInterface f48360b;

    public TracingControllerImpl() {
        ApiFeature.C3505P c3505p = WebViewFeatureInternal.f48384L;
        if (c3505p.mo41474b()) {
            this.f48359a = ApiHelperForP.m41519a();
            this.f48360b = null;
        } else {
            if (!c3505p.mo41475c()) {
                throw WebViewFeatureInternal.m41562a();
            }
            this.f48359a = null;
            this.f48360b = WebViewGlueCommunicator.m41568d().getTracingController();
        }
    }
}
