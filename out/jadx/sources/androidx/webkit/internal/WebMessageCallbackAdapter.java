package androidx.webkit.internal;

import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes13.dex */
public class WebMessageCallbackAdapter implements WebMessageCallbackBoundaryInterface {

    /* JADX INFO: renamed from: b */
    private final WebMessagePortCompat.WebMessageCallbackCompat f48364b;

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_CALLBACK_ON_MESSAGE"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface
    public void onMessage(InvocationHandler invocationHandler, InvocationHandler invocationHandler2) {
        WebMessageCompat webMessageCompatM41553b = WebMessageAdapter.m41553b((WebMessageBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(WebMessageBoundaryInterface.class, invocationHandler2));
        if (webMessageCompatM41553b != null) {
            this.f48364b.m41449a(new WebMessagePortImpl(invocationHandler), webMessageCompatM41553b);
        }
    }
}
