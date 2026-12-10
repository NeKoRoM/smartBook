package androidx.webkit.internal;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes12.dex */
public class WebMessagePortImpl extends WebMessagePortCompat {

    /* JADX INFO: renamed from: a */
    private WebMessagePort f48369a;

    /* JADX INFO: renamed from: b */
    private WebMessagePortBoundaryInterface f48370b;

    public WebMessagePortImpl(WebMessagePort webMessagePort) {
        this.f48369a = webMessagePort;
    }

    public WebMessagePortImpl(InvocationHandler invocationHandler) {
        this.f48370b = (WebMessagePortBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(WebMessagePortBoundaryInterface.class, invocationHandler);
    }

    /* JADX INFO: renamed from: c */
    public static WebMessagePort[] m41555c(WebMessagePortCompat[] webMessagePortCompatArr) {
        if (webMessagePortCompatArr == null) {
            return null;
        }
        int length = webMessagePortCompatArr.length;
        WebMessagePort[] webMessagePortArr = new WebMessagePort[length];
        for (int i3 = 0; i3 < length; i3++) {
            webMessagePortArr[i3] = webMessagePortCompatArr[i3].mo41447a();
        }
        return webMessagePortArr;
    }

    /* JADX INFO: renamed from: d */
    public static WebMessageCompat m41556d(WebMessage webMessage) {
        return ApiHelperForM.m41481d(webMessage);
    }

    /* JADX INFO: renamed from: e */
    private WebMessagePortBoundaryInterface m41557e() {
        if (this.f48370b == null) {
            this.f48370b = (WebMessagePortBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(WebMessagePortBoundaryInterface.class, WebViewGlueCommunicator.m41567c().m41580d(this.f48369a));
        }
        return this.f48370b;
    }

    /* JADX INFO: renamed from: f */
    private WebMessagePort m41558f() {
        if (this.f48369a == null) {
            this.f48369a = WebViewGlueCommunicator.m41567c().m41579c(Proxy.getInvocationHandler(this.f48370b));
        }
        return this.f48369a;
    }

    /* JADX INFO: renamed from: g */
    public static WebMessagePortCompat[] m41559g(WebMessagePort[] webMessagePortArr) {
        if (webMessagePortArr == null) {
            return null;
        }
        WebMessagePortCompat[] webMessagePortCompatArr = new WebMessagePortCompat[webMessagePortArr.length];
        for (int i3 = 0; i3 < webMessagePortArr.length; i3++) {
            webMessagePortCompatArr[i3] = new WebMessagePortImpl(webMessagePortArr[i3]);
        }
        return webMessagePortCompatArr;
    }

    @Override // androidx.webkit.WebMessagePortCompat
    /* JADX INFO: renamed from: a */
    public WebMessagePort mo41447a() {
        return m41558f();
    }

    @Override // androidx.webkit.WebMessagePortCompat
    /* JADX INFO: renamed from: b */
    public InvocationHandler mo41448b() {
        return Proxy.getInvocationHandler(m41557e());
    }
}
