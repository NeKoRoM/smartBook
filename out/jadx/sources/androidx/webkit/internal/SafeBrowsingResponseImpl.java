package androidx.webkit.internal;

import android.webkit.SafeBrowsingResponse;
import androidx.webkit.SafeBrowsingResponseCompat;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes.dex */
public class SafeBrowsingResponseImpl extends SafeBrowsingResponseCompat {

    /* JADX INFO: renamed from: a */
    private SafeBrowsingResponse f48348a;

    /* JADX INFO: renamed from: b */
    private SafeBrowsingResponseBoundaryInterface f48349b;

    public SafeBrowsingResponseImpl(SafeBrowsingResponse safeBrowsingResponse) {
        this.f48348a = safeBrowsingResponse;
    }

    public SafeBrowsingResponseImpl(InvocationHandler invocationHandler) {
        this.f48349b = (SafeBrowsingResponseBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    /* JADX INFO: renamed from: b */
    private SafeBrowsingResponseBoundaryInterface m41549b() {
        if (this.f48349b == null) {
            this.f48349b = (SafeBrowsingResponseBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(SafeBrowsingResponseBoundaryInterface.class, WebViewGlueCommunicator.m41567c().m41578b(this.f48348a));
        }
        return this.f48349b;
    }

    /* JADX INFO: renamed from: c */
    private SafeBrowsingResponse m41550c() {
        if (this.f48348a == null) {
            this.f48348a = WebViewGlueCommunicator.m41567c().m41577a(Proxy.getInvocationHandler(this.f48349b));
        }
        return this.f48348a;
    }

    @Override // androidx.webkit.SafeBrowsingResponseCompat
    /* JADX INFO: renamed from: a */
    public void mo41436a(boolean z2) {
        ApiFeature.O_MR1 o_mr1 = WebViewFeatureInternal.f48430z;
        if (o_mr1.mo41474b()) {
            ApiHelperForOMR1.m41517e(m41550c(), z2);
        } else {
            if (!o_mr1.mo41475c()) {
                throw WebViewFeatureInternal.m41562a();
            }
            m41549b().showInterstitial(z2);
        }
    }
}
