package androidx.webkit.internal;

import android.webkit.WebResourceError;
import androidx.webkit.WebResourceErrorCompat;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes8.dex */
public class WebResourceErrorImpl extends WebResourceErrorCompat {

    /* JADX INFO: renamed from: a */
    private WebResourceError f48371a;

    /* JADX INFO: renamed from: b */
    private WebResourceErrorBoundaryInterface f48372b;

    public WebResourceErrorImpl(WebResourceError webResourceError) {
        this.f48371a = webResourceError;
    }

    public WebResourceErrorImpl(InvocationHandler invocationHandler) {
        this.f48372b = (WebResourceErrorBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    /* JADX INFO: renamed from: c */
    private WebResourceErrorBoundaryInterface m41560c() {
        if (this.f48372b == null) {
            this.f48372b = (WebResourceErrorBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(WebResourceErrorBoundaryInterface.class, WebViewGlueCommunicator.m41567c().m41582f(this.f48371a));
        }
        return this.f48372b;
    }

    /* JADX INFO: renamed from: d */
    private WebResourceError m41561d() {
        if (this.f48371a == null) {
            this.f48371a = WebViewGlueCommunicator.m41567c().m41581e(Proxy.getInvocationHandler(this.f48372b));
        }
        return this.f48371a;
    }

    @Override // androidx.webkit.WebResourceErrorCompat
    /* JADX INFO: renamed from: a */
    public CharSequence mo41450a() {
        ApiFeature.C3502M c3502m = WebViewFeatureInternal.f48426v;
        if (c3502m.mo41474b()) {
            return ApiHelperForM.m41482e(m41561d());
        }
        if (c3502m.mo41475c()) {
            return m41560c().getDescription();
        }
        throw WebViewFeatureInternal.m41562a();
    }

    @Override // androidx.webkit.WebResourceErrorCompat
    /* JADX INFO: renamed from: b */
    public int mo41451b() {
        ApiFeature.C3502M c3502m = WebViewFeatureInternal.f48427w;
        if (c3502m.mo41474b()) {
            return ApiHelperForM.m41483f(m41561d());
        }
        if (c3502m.mo41475c()) {
            return m41560c().getErrorCode();
        }
        throw WebViewFeatureInternal.m41562a();
    }
}
