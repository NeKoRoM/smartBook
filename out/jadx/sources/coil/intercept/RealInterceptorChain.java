package coil.intercept;

import coil.EventListener;
import coil.p512size.Size;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.NullRequestData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b&\u0010,R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0019\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, m150671d2 = {"Lcoil/intercept/RealInterceptorChain;", "Lcoil/intercept/Interceptor$Chain;", "Lcoil/request/ImageRequest;", "initialRequest", "", "Lcoil/intercept/Interceptor;", "interceptors", "", "index", "request", "Lcoil/size/Size;", "size", "Lcoil/EventListener;", "eventListener", "", "isPlaceholderCached", "<init>", "(Lcoil/request/ImageRequest;Ljava/util/List;ILcoil/request/ImageRequest;Lcoil/size/Size;Lcoil/EventListener;Z)V", "interceptor", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/request/ImageRequest;Lcoil/intercept/Interceptor;)V", "c", "(ILcoil/request/ImageRequest;Lcoil/size/Size;)Lcoil/intercept/RealInterceptorChain;", "Lcoil/request/ImageResult;", "g", "(Lcoil/request/ImageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcoil/request/ImageRequest;", "getInitialRequest", "()Lcoil/request/ImageRequest;", "Ljava/util/List;", "getInterceptors", "()Ljava/util/List;", "I", "getIndex", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Lcoil/size/Size;", "getSize", "()Lcoil/size/Size;", "f", "Lcoil/EventListener;", "()Lcoil/EventListener;", "Z", "()Z", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class RealInterceptorChain implements Interceptor.Chain {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ImageRequest initialRequest;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List interceptors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ImageRequest request;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Size size;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final EventListener eventListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean isPlaceholderCached;

    public RealInterceptorChain(ImageRequest imageRequest, List list, int i3, ImageRequest imageRequest2, Size size, EventListener eventListener, boolean z2) {
        this.initialRequest = imageRequest;
        this.interceptors = list;
        this.index = i3;
        this.request = imageRequest2;
        this.size = size;
        this.eventListener = eventListener;
        this.isPlaceholderCached = z2;
    }

    /* JADX INFO: renamed from: b */
    private final void m43040b(ImageRequest request, Interceptor interceptor) {
        if (request.getContext() != this.initialRequest.getContext()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's context.").toString());
        }
        if (request.getData() == NullRequestData.f50375a) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot set the request's data to null.").toString());
        }
        if (request.getTarget() != this.initialRequest.getTarget()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's target.").toString());
        }
        if (request.getLifecycle() != this.initialRequest.getLifecycle()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's lifecycle.").toString());
        }
        if (request.getSizeResolver() == this.initialRequest.getSizeResolver()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX INFO: renamed from: c */
    private final RealInterceptorChain m43041c(int index, ImageRequest request, Size size) {
        return new RealInterceptorChain(this.initialRequest, this.interceptors, index, request, size, this.eventListener, this.isPlaceholderCached);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ RealInterceptorChain m43042d(RealInterceptorChain realInterceptorChain, int i3, ImageRequest imageRequest, Size size, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = realInterceptorChain.index;
        }
        if ((i4 & 2) != 0) {
            imageRequest = realInterceptorChain.getRequest();
        }
        if ((i4 & 4) != 0) {
            size = realInterceptorChain.getSize();
        }
        return realInterceptorChain.m43041c(i3, imageRequest, size);
    }

    @Override // coil.intercept.Interceptor.Chain
    /* JADX INFO: renamed from: a, reason: from getter */
    public ImageRequest getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final EventListener getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsPlaceholderCached() {
        return this.isPlaceholderCached;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public Object m43045g(ImageRequest imageRequest, Continuation continuation) {
        RealInterceptorChain$proceed$1 realInterceptorChain$proceed$1;
        RealInterceptorChain realInterceptorChain;
        Interceptor interceptor;
        if (continuation instanceof RealInterceptorChain$proceed$1) {
            realInterceptorChain$proceed$1 = (RealInterceptorChain$proceed$1) continuation;
            int i3 = realInterceptorChain$proceed$1.f50177p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                realInterceptorChain$proceed$1.f50177p = i3 - Integer.MIN_VALUE;
            } else {
                realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuation);
            }
        } else {
            realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuation);
        }
        Object obj = realInterceptorChain$proceed$1.f50175n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = realInterceptorChain$proceed$1.f50177p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            int i5 = this.index;
            if (i5 > 0) {
                m43040b(imageRequest, (Interceptor) this.interceptors.get(i5 - 1));
            }
            Interceptor interceptor2 = (Interceptor) this.interceptors.get(this.index);
            RealInterceptorChain realInterceptorChainM43042d = m43042d(this, this.index + 1, imageRequest, null, 4, null);
            realInterceptorChain$proceed$1.f50173l = this;
            realInterceptorChain$proceed$1.f50174m = interceptor2;
            realInterceptorChain$proceed$1.f50177p = 1;
            Object objMo43031a = interceptor2.mo43031a(realInterceptorChainM43042d, realInterceptorChain$proceed$1);
            if (objMo43031a == objF) {
                return objF;
            }
            realInterceptorChain = this;
            obj = objMo43031a;
            interceptor = interceptor2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interceptor = (Interceptor) realInterceptorChain$proceed$1.f50174m;
            realInterceptorChain = (RealInterceptorChain) realInterceptorChain$proceed$1.f50173l;
            ResultKt.m150695b(obj);
        }
        ImageResult imageResult = (ImageResult) obj;
        realInterceptorChain.m43040b(imageResult.getRequest(), interceptor);
        return imageResult;
    }

    @Override // coil.intercept.Interceptor.Chain
    public Size getSize() {
        return this.size;
    }
}
