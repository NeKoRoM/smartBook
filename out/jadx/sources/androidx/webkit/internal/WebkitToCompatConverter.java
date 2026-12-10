package androidx.webkit.internal;

import android.webkit.SafeBrowsingResponse;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes12.dex */
public class WebkitToCompatConverter {

    /* JADX INFO: renamed from: a */
    private final WebkitToCompatConverterBoundaryInterface f48452a;

    public WebkitToCompatConverter(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f48452a = webkitToCompatConverterBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public SafeBrowsingResponse m41577a(InvocationHandler invocationHandler) {
        return AbstractC3550k1.m41615a(this.f48452a.convertSafeBrowsingResponse(invocationHandler));
    }

    /* JADX INFO: renamed from: b */
    public InvocationHandler m41578b(SafeBrowsingResponse safeBrowsingResponse) {
        return this.f48452a.convertSafeBrowsingResponse(safeBrowsingResponse);
    }

    /* JADX INFO: renamed from: c */
    public WebMessagePort m41579c(InvocationHandler invocationHandler) {
        return AbstractC3556m1.m41621a(this.f48452a.convertWebMessagePort(invocationHandler));
    }

    /* JADX INFO: renamed from: d */
    public InvocationHandler m41580d(WebMessagePort webMessagePort) {
        return this.f48452a.convertWebMessagePort(webMessagePort);
    }

    /* JADX INFO: renamed from: e */
    public WebResourceError m41581e(InvocationHandler invocationHandler) {
        return AbstractC3553l1.m41618a(this.f48452a.convertWebResourceError(invocationHandler));
    }

    /* JADX INFO: renamed from: f */
    public InvocationHandler m41582f(WebResourceError webResourceError) {
        return this.f48452a.convertWebResourceError(webResourceError);
    }
}
