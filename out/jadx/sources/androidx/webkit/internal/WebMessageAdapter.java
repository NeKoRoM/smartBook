package androidx.webkit.internal;

import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes7.dex */
public class WebMessageAdapter implements WebMessageBoundaryInterface {

    /* JADX INFO: renamed from: c */
    private static final String[] f48362c = {"WEB_MESSAGE_ARRAY_BUFFER"};

    /* JADX INFO: renamed from: b */
    private WebMessageCompat f48363b;

    /* JADX INFO: renamed from: a */
    private static WebMessagePortCompat[] m41552a(InvocationHandler[] invocationHandlerArr) {
        WebMessagePortCompat[] webMessagePortCompatArr = new WebMessagePortCompat[invocationHandlerArr.length];
        for (int i3 = 0; i3 < invocationHandlerArr.length; i3++) {
            webMessagePortCompatArr[i3] = new WebMessagePortImpl(invocationHandlerArr[i3]);
        }
        return webMessagePortCompatArr;
    }

    /* JADX INFO: renamed from: b */
    public static WebMessageCompat m41553b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        WebMessagePortCompat[] webMessagePortCompatArrM41552a = m41552a(webMessageBoundaryInterface.getPorts());
        if (!WebViewFeatureInternal.f48375C.mo41475c()) {
            return new WebMessageCompat(webMessageBoundaryInterface.getData(), webMessagePortCompatArrM41552a);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new WebMessageCompat(webMessagePayloadBoundaryInterface.getAsString(), webMessagePortCompatArrM41552a);
        }
        if (type != 1) {
            return null;
        }
        return new WebMessageCompat(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), webMessagePortCompatArrM41552a);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public String getData() {
        return this.f48363b.m41444c();
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler getMessagePayload() {
        WebMessagePayloadAdapter webMessagePayloadAdapter;
        int iM41446e = this.f48363b.m41446e();
        if (iM41446e == 0) {
            webMessagePayloadAdapter = new WebMessagePayloadAdapter(this.f48363b.m41444c());
        } else {
            if (iM41446e != 1) {
                throw new IllegalStateException("Unknown web message payload type: " + this.f48363b.m41446e());
            }
            byte[] bArrM41443b = this.f48363b.m41443b();
            Objects.requireNonNull(bArrM41443b);
            webMessagePayloadAdapter = new WebMessagePayloadAdapter(bArrM41443b);
        }
        return BoundaryInterfaceReflectionUtil.m163604c(webMessagePayloadAdapter);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler[] getPorts() {
        WebMessagePortCompat[] webMessagePortCompatArrM41445d = this.f48363b.m41445d();
        if (webMessagePortCompatArrM41445d == null) {
            return null;
        }
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[webMessagePortCompatArrM41445d.length];
        for (int i3 = 0; i3 < webMessagePortCompatArrM41445d.length; i3++) {
            invocationHandlerArr[i3] = webMessagePortCompatArrM41445d[i3].mo41448b();
        }
        return invocationHandlerArr;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return f48362c;
    }
}
