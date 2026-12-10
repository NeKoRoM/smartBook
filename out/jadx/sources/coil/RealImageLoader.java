package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.p504lifecycle.Lifecycle;
import coil.decode.BitmapFactoryDecoder;
import coil.decode.DataSource;
import coil.fetch.AssetUriFetcher;
import coil.fetch.BitmapFetcher;
import coil.fetch.ByteBufferFetcher;
import coil.fetch.ContentUriFetcher;
import coil.fetch.DrawableFetcher;
import coil.fetch.FileFetcher;
import coil.fetch.HttpUriFetcher;
import coil.fetch.ResourceUriFetcher;
import coil.intercept.EngineInterceptor;
import coil.key.FileKeyer;
import coil.key.UriKeyer;
import coil.map.ByteArrayMapper;
import coil.map.FileUriMapper;
import coil.map.HttpUrlMapper;
import coil.map.ResourceIntMapper;
import coil.map.ResourceUriMapper;
import coil.map.StringMapper;
import coil.memory.MemoryCache;
import coil.p512size.Size;
import coil.p512size.SizeResolver;
import coil.p513util.ImageLoaderOptions;
import coil.p513util.Lifecycles;
import coil.p513util.Logger;
import coil.p513util.SystemCallbacks;
import coil.p513util.Utils;
import coil.request.DefaultRequestOptions;
import coil.request.Disposable;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.NullRequestData;
import coil.request.NullRequestDataException;
import coil.request.OneShotDisposable;
import coil.request.RequestDelegate;
import coil.request.RequestService;
import coil.request.SuccessResult;
import coil.target.Target;
import coil.target.ViewTarget;
import coil.transition.NoneTransition;
import coil.transition.Transition;
import coil.transition.TransitionTarget;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 f2\u00020\u0001:\u0001gBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0083@¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J)\u0010(\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020'2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020$2\u0006\u0010*\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020\u0017H\u0016¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020$2\u0006\u00102\u001a\u00020\u0019H\u0000¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00108\u001a\u0004\b9\u0010:R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010>R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b9\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bL\u0010NR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010SR\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010VR\u001a\u0010Y\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010F\u001a\u0004\bX\u0010HR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001d\u0010e\u001a\u0004\u0018\u00010\u00078VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b;\u0010b*\u0004\bc\u0010d¨\u0006h"}, m150671d2 = {"Lcoil/RealImageLoader;", "Lcoil/ImageLoader;", "Landroid/content/Context;", "context", "Lcoil/request/DefaultRequestOptions;", "defaults", "Lkotlin/Lazy;", "Lcoil/memory/MemoryCache;", "memoryCacheLazy", "Lcoil/disk/DiskCache;", "diskCacheLazy", "Lokhttp3/Call$Factory;", "callFactoryLazy", "Lcoil/EventListener$Factory;", "eventListenerFactory", "Lcoil/ComponentRegistry;", "componentRegistry", "Lcoil/util/ImageLoaderOptions;", "options", "Lcoil/util/Logger;", "logger", "<init>", "(Landroid/content/Context;Lcoil/request/DefaultRequestOptions;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lcoil/EventListener$Factory;Lcoil/ComponentRegistry;Lcoil/util/ImageLoaderOptions;Lcoil/util/Logger;)V", "Lcoil/request/ImageRequest;", "initialRequest", "", "type", "Lcoil/request/ImageResult;", "f", "(Lcoil/request/ImageRequest;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil/request/SuccessResult;", "result", "Lcoil/target/Target;", "target", "Lcoil/EventListener;", "eventListener", "", "m", "(Lcoil/request/SuccessResult;Lcoil/target/Target;Lcoil/EventListener;)V", "Lcoil/request/ErrorResult;", "l", "(Lcoil/request/ErrorResult;Lcoil/target/Target;Lcoil/EventListener;)V", "request", CampaignEx.JSON_KEY_AD_K, "(Lcoil/request/ImageRequest;Lcoil/EventListener;)V", "Lcoil/request/Disposable;", "a", "(Lcoil/request/ImageRequest;)Lcoil/request/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/request/ImageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppLovinEventTypes.USER_COMPLETED_LEVEL, C13832nb.f102296q, "(I)V", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "Lcoil/request/DefaultRequestOptions;", "h", "()Lcoil/request/DefaultRequestOptions;", "c", "Lkotlin/Lazy;", "getMemoryCacheLazy", "()Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getDiskCacheLazy", "e", "getCallFactoryLazy", "Lcoil/EventListener$Factory;", "getEventListenerFactory", "()Lcoil/EventListener$Factory;", "Lcoil/ComponentRegistry;", "getComponentRegistry", "()Lcoil/ComponentRegistry;", "Lcoil/util/ImageLoaderOptions;", "j", "()Lcoil/util/ImageLoaderOptions;", "i", "Lcoil/util/Logger;", "()Lcoil/util/Logger;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcoil/util/SystemCallbacks;", "Lcoil/util/SystemCallbacks;", "systemCallbacks", "Lcoil/request/RequestService;", "Lcoil/request/RequestService;", "requestService", "getComponents", "components", "", "Lcoil/intercept/Interceptor;", "Ljava/util/List;", "interceptors", "Ljava/util/concurrent/atomic/AtomicBoolean;", "o", "Ljava/util/concurrent/atomic/AtomicBoolean;", "shutdown", "()Lcoil/memory/MemoryCache;", "getMemoryCache$delegate", "(Lcoil/RealImageLoader;)Ljava/lang/Object;", "memoryCache", TtmlNode.TAG_P, "Companion", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RealImageLoader implements ImageLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DefaultRequestOptions defaults;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy memoryCacheLazy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy diskCacheLazy;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy callFactoryLazy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final EventListener.Factory eventListenerFactory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ComponentRegistry componentRegistry;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ImageLoaderOptions options;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final CoroutineScope scope = CoroutineScopeKt.m158407a(SupervisorKt.m158647b(null, 1, null).plus(Dispatchers.m158455c().mo158676G0()).plus(new RealImageLoader$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, this)));

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final SystemCallbacks systemCallbacks;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RequestService requestService;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ComponentRegistry components;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final List interceptors;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final AtomicBoolean shutdown;

    public RealImageLoader(Context context, DefaultRequestOptions defaultRequestOptions, Lazy lazy, Lazy lazy2, Lazy lazy3, EventListener.Factory factory, ComponentRegistry componentRegistry, ImageLoaderOptions imageLoaderOptions, Logger logger) {
        this.context = context;
        this.defaults = defaultRequestOptions;
        this.memoryCacheLazy = lazy;
        this.diskCacheLazy = lazy2;
        this.callFactoryLazy = lazy3;
        this.eventListenerFactory = factory;
        this.componentRegistry = componentRegistry;
        this.options = imageLoaderOptions;
        this.logger = logger;
        SystemCallbacks systemCallbacks = new SystemCallbacks(this);
        this.systemCallbacks = systemCallbacks;
        RequestService requestService = new RequestService(this, systemCallbacks, logger);
        this.requestService = requestService;
        this.components = componentRegistry.m42798h().m42804d(new HttpUrlMapper(), HttpUrl.class).m42804d(new StringMapper(), String.class).m42804d(new FileUriMapper(), Uri.class).m42804d(new ResourceUriMapper(), Uri.class).m42804d(new ResourceIntMapper(), Integer.class).m42804d(new ByteArrayMapper(), byte[].class).m42803c(new UriKeyer(), Uri.class).m42803c(new FileKeyer(imageLoaderOptions.getAddLastModifiedToFileCacheKey()), File.class).m42802b(new HttpUriFetcher.Factory(lazy3, lazy2, imageLoaderOptions.getRespectCacheHeaders()), Uri.class).m42802b(new FileFetcher.Factory(), File.class).m42802b(new AssetUriFetcher.Factory(), Uri.class).m42802b(new ContentUriFetcher.Factory(), Uri.class).m42802b(new ResourceUriFetcher.Factory(), Uri.class).m42802b(new DrawableFetcher.Factory(), Drawable.class).m42802b(new BitmapFetcher.Factory(), Bitmap.class).m42802b(new ByteBufferFetcher.Factory(), ByteBuffer.class).m42801a(new BitmapFactoryDecoder.Factory(imageLoaderOptions.getBitmapFactoryMaxParallelism(), imageLoaderOptions.getBitmapFactoryExifOrientationPolicy())).m42805e();
        this.interceptors = CollectionsKt.m151107U0(getComponents().getInterceptors(), new EngineInterceptor(this, systemCallbacks, requestService, logger));
        this.shutdown = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:70:0x0185 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0186  */
    /* JADX WARN: Code duplicated, block: B:74:0x0190 A[Catch: all -> 0x004b, TryCatch #5 {all -> 0x004b, blocks: (B:14:0x0046, B:72:0x018a, B:74:0x0190, B:75:0x019b, B:77:0x019f), top: B:101:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x019b A[Catch: all -> 0x004b, TryCatch #5 {all -> 0x004b, blocks: (B:14:0x0046, B:72:0x018a, B:74:0x0190, B:75:0x019b, B:77:0x019f), top: B:101:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x019f A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #5 {all -> 0x004b, blocks: (B:14:0x0046, B:72:0x018a, B:74:0x0190, B:75:0x019b, B:77:0x019f), top: B:101:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b7 A[Catch: all -> 0x01c8, TRY_LEAVE, TryCatch #3 {all -> 0x01c8, blocks: (B:82:0x01b3, B:84:0x01b7, B:89:0x01ca, B:90:0x01cd), top: B:99:0x01b3 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ca A[Catch: all -> 0x01c8, TRY_ENTER, TryCatch #3 {all -> 0x01c8, blocks: (B:82:0x01b3, B:84:0x01b7, B:89:0x01ca, B:90:0x01cd), top: B:99:0x01b3 }] */
    /* JADX INFO: renamed from: f */
    public final Object m42838f(ImageRequest imageRequest, int i3, Continuation continuation) {
        RealImageLoader$executeMain$1 realImageLoader$executeMain$1;
        RequestDelegate requestDelegateM43262g;
        ImageRequest imageRequestM43214a;
        RealImageLoader realImageLoader;
        RequestDelegate requestDelegate;
        EventListener eventListener;
        RealImageLoader realImageLoader2;
        ImageRequest imageRequest2;
        EventListener eventListener2;
        RequestDelegate requestDelegate2;
        Bitmap bitmap;
        Bitmap bitmap2;
        RealImageLoader realImageLoader3;
        RequestDelegate requestDelegate3;
        ImageRequest imageRequest3;
        ImageResult imageResult;
        if (continuation instanceof RealImageLoader$executeMain$1) {
            realImageLoader$executeMain$1 = (RealImageLoader$executeMain$1) continuation;
            int i4 = realImageLoader$executeMain$1.f49904s;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                realImageLoader$executeMain$1.f49904s = i4 - Integer.MIN_VALUE;
            } else {
                realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(this, continuation);
            }
        } else {
            realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(this, continuation);
        }
        Object objM158288g = realImageLoader$executeMain$1.f49902q;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = realImageLoader$executeMain$1.f49904s;
        try {
            if (i5 == 0) {
                ResultKt.m150695b(objM158288g);
                requestDelegateM43262g = this.requestService.m43262g(imageRequest, JobKt.m158535n(realImageLoader$executeMain$1.getContext()));
                requestDelegateM43262g.mo43127j();
                imageRequestM43214a = ImageRequest.m43165R(imageRequest, null, 1, null).m43216c(getDefaults()).m43214a();
                EventListener eventListenerMo42822a = this.eventListenerFactory.mo42822a(imageRequestM43214a);
                try {
                    if (imageRequestM43214a.getData() == NullRequestData.f50375a) {
                        throw new NullRequestDataException();
                    }
                    requestDelegateM43262g.start();
                    if (i3 == 0) {
                        Lifecycle lifecycle = imageRequestM43214a.getLifecycle();
                        realImageLoader$executeMain$1.f49897l = this;
                        realImageLoader$executeMain$1.f49898m = requestDelegateM43262g;
                        realImageLoader$executeMain$1.f49899n = imageRequestM43214a;
                        realImageLoader$executeMain$1.f49900o = eventListenerMo42822a;
                        realImageLoader$executeMain$1.f49904s = 1;
                        if (Lifecycles.m43329a(lifecycle, realImageLoader$executeMain$1) == objF) {
                            return objF;
                        }
                        realImageLoader2 = this;
                        imageRequest2 = imageRequestM43214a;
                        eventListener2 = eventListenerMo42822a;
                        requestDelegate2 = requestDelegateM43262g;
                        requestDelegateM43262g = requestDelegate2;
                    } else {
                        realImageLoader2 = this;
                        imageRequest2 = imageRequestM43214a;
                        eventListener2 = eventListenerMo42822a;
                    }
                } catch (Throwable th) {
                    th = th;
                    realImageLoader = this;
                    requestDelegate = requestDelegateM43262g;
                    eventListener = eventListenerMo42822a;
                    if (th instanceof CancellationException) {
                        realImageLoader.m42839k(imageRequestM43214a, eventListener);
                        throw th;
                    }
                    ErrorResult errorResultM43259a = realImageLoader.requestService.m43259a(imageRequestM43214a, th);
                    realImageLoader.m42840l(errorResultM43259a, imageRequestM43214a.getTarget(), eventListener);
                    requestDelegate.mo43126b();
                    return errorResultM43259a;
                }
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        Bitmap bitmap3 = (Bitmap) realImageLoader$executeMain$1.f49901p;
                        eventListener2 = (EventListener) realImageLoader$executeMain$1.f49900o;
                        imageRequest3 = (ImageRequest) realImageLoader$executeMain$1.f49899n;
                        requestDelegate3 = (RequestDelegate) realImageLoader$executeMain$1.f49898m;
                        realImageLoader3 = (RealImageLoader) realImageLoader$executeMain$1.f49897l;
                        try {
                            ResultKt.m150695b(objM158288g);
                            bitmap2 = bitmap3;
                            Size size = (Size) objM158288g;
                            eventListener2.mo42818k(imageRequest3, size);
                            CoroutineDispatcher interceptorDispatcher = imageRequest3.getInterceptorDispatcher();
                            RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$1 = new RealImageLoader$executeMain$result$1(imageRequest3, realImageLoader3, size, eventListener2, bitmap2, null);
                            realImageLoader$executeMain$1.f49897l = realImageLoader3;
                            realImageLoader$executeMain$1.f49898m = requestDelegate3;
                            realImageLoader$executeMain$1.f49899n = imageRequest3;
                            realImageLoader$executeMain$1.f49900o = eventListener2;
                            realImageLoader$executeMain$1.f49901p = null;
                            realImageLoader$executeMain$1.f49904s = 3;
                            objM158288g = BuildersKt.m158288g(interceptorDispatcher, realImageLoader$executeMain$result$1, realImageLoader$executeMain$1);
                            if (objM158288g == objF) {
                                return objF;
                            }
                            eventListener = eventListener2;
                            imageRequestM43214a = imageRequest3;
                            requestDelegate = requestDelegate3;
                            realImageLoader = realImageLoader3;
                        } catch (Throwable th2) {
                            th = th2;
                            eventListener = eventListener2;
                            imageRequestM43214a = imageRequest3;
                            requestDelegate = requestDelegate3;
                            realImageLoader = realImageLoader3;
                            if (th instanceof CancellationException) {
                                realImageLoader.m42839k(imageRequestM43214a, eventListener);
                                throw th;
                            }
                            ErrorResult errorResultM43259a2 = realImageLoader.requestService.m43259a(imageRequestM43214a, th);
                            realImageLoader.m42840l(errorResultM43259a2, imageRequestM43214a.getTarget(), eventListener);
                            requestDelegate.mo43126b();
                            return errorResultM43259a2;
                        }
                    } else {
                        if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        eventListener = (EventListener) realImageLoader$executeMain$1.f49900o;
                        imageRequestM43214a = (ImageRequest) realImageLoader$executeMain$1.f49899n;
                        requestDelegate = (RequestDelegate) realImageLoader$executeMain$1.f49898m;
                        realImageLoader = (RealImageLoader) realImageLoader$executeMain$1.f49897l;
                        try {
                            ResultKt.m150695b(objM158288g);
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                if (th instanceof CancellationException) {
                                    realImageLoader.m42839k(imageRequestM43214a, eventListener);
                                    throw th;
                                }
                                ErrorResult errorResultM43259a3 = realImageLoader.requestService.m43259a(imageRequestM43214a, th);
                                realImageLoader.m42840l(errorResultM43259a3, imageRequestM43214a.getTarget(), eventListener);
                                requestDelegate.mo43126b();
                                return errorResultM43259a3;
                            } catch (Throwable th4) {
                                requestDelegate.mo43126b();
                                throw th4;
                            }
                        }
                    }
                    imageResult = (ImageResult) objM158288g;
                    if (imageResult instanceof SuccessResult) {
                        realImageLoader.m42841m((SuccessResult) imageResult, imageRequestM43214a.getTarget(), eventListener);
                    } else if (imageResult instanceof ErrorResult) {
                        realImageLoader.m42840l((ErrorResult) imageResult, imageRequestM43214a.getTarget(), eventListener);
                    }
                    requestDelegate.mo43126b();
                    return imageResult;
                }
                eventListener2 = (EventListener) realImageLoader$executeMain$1.f49900o;
                imageRequest2 = (ImageRequest) realImageLoader$executeMain$1.f49899n;
                requestDelegate2 = (RequestDelegate) realImageLoader$executeMain$1.f49898m;
                realImageLoader2 = (RealImageLoader) realImageLoader$executeMain$1.f49897l;
                try {
                    ResultKt.m150695b(objM158288g);
                    requestDelegateM43262g = requestDelegate2;
                } catch (Throwable th5) {
                    th = th5;
                    eventListener = eventListener2;
                    imageRequestM43214a = imageRequest2;
                    requestDelegate = requestDelegate2;
                    realImageLoader = realImageLoader2;
                    if (th instanceof CancellationException) {
                        realImageLoader.m42839k(imageRequestM43214a, eventListener);
                        throw th;
                    }
                    ErrorResult errorResultM43259a4 = realImageLoader.requestService.m43259a(imageRequestM43214a, th);
                    realImageLoader.m42840l(errorResultM43259a4, imageRequestM43214a.getTarget(), eventListener);
                    requestDelegate.mo43126b();
                    return errorResultM43259a4;
                }
            }
            MemoryCache memoryCacheMo42825c = realImageLoader2.mo42825c();
            if (memoryCacheMo42825c == null) {
                bitmap = null;
            } else {
                MemoryCache.Key placeholderMemoryCacheKey = imageRequest2.getPlaceholderMemoryCacheKey();
                MemoryCache.Value valueMo43066b = placeholderMemoryCacheKey != null ? memoryCacheMo42825c.mo43066b(placeholderMemoryCacheKey) : null;
                if (valueMo43066b != null) {
                    bitmap = valueMo43066b.getBitmap();
                } else {
                    bitmap = null;
                }
            }
            Drawable bitmapDrawable = bitmap != null ? new BitmapDrawable(imageRequest2.getContext().getResources(), bitmap) : imageRequest2.m43177F();
            Target target = imageRequest2.getTarget();
            if (target != null) {
                target.mo43231c(bitmapDrawable);
            }
            eventListener2.onStart(imageRequest2);
            ImageRequest.Listener listener = imageRequest2.getListener();
            if (listener != null) {
                listener.onStart(imageRequest2);
            }
            eventListener2.mo42821n(imageRequest2);
            SizeResolver sizeResolver = imageRequest2.getSizeResolver();
            realImageLoader$executeMain$1.f49897l = realImageLoader2;
            realImageLoader$executeMain$1.f49898m = requestDelegateM43262g;
            realImageLoader$executeMain$1.f49899n = imageRequest2;
            realImageLoader$executeMain$1.f49900o = eventListener2;
            realImageLoader$executeMain$1.f49901p = bitmap;
            realImageLoader$executeMain$1.f49904s = 2;
            Object objMo43283b = sizeResolver.mo43283b(realImageLoader$executeMain$1);
            if (objMo43283b == objF) {
                return objF;
            }
            bitmap2 = bitmap;
            realImageLoader3 = realImageLoader2;
            ImageRequest imageRequest4 = imageRequest2;
            requestDelegate3 = requestDelegateM43262g;
            objM158288g = objMo43283b;
            imageRequest3 = imageRequest4;
            Size size2 = (Size) objM158288g;
            eventListener2.mo42818k(imageRequest3, size2);
            CoroutineDispatcher interceptorDispatcher2 = imageRequest3.getInterceptorDispatcher();
            RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$2 = new RealImageLoader$executeMain$result$1(imageRequest3, realImageLoader3, size2, eventListener2, bitmap2, null);
            realImageLoader$executeMain$1.f49897l = realImageLoader3;
            realImageLoader$executeMain$1.f49898m = requestDelegate3;
            realImageLoader$executeMain$1.f49899n = imageRequest3;
            realImageLoader$executeMain$1.f49900o = eventListener2;
            realImageLoader$executeMain$1.f49901p = null;
            realImageLoader$executeMain$1.f49904s = 3;
            objM158288g = BuildersKt.m158288g(interceptorDispatcher2, realImageLoader$executeMain$result$2, realImageLoader$executeMain$1);
            if (objM158288g == objF) {
                return objF;
            }
            eventListener = eventListener2;
            imageRequestM43214a = imageRequest3;
            requestDelegate = requestDelegate3;
            realImageLoader = realImageLoader3;
            imageResult = (ImageResult) objM158288g;
            if (imageResult instanceof SuccessResult) {
                realImageLoader.m42841m((SuccessResult) imageResult, imageRequestM43214a.getTarget(), eventListener);
            } else if (imageResult instanceof ErrorResult) {
                realImageLoader.m42840l((ErrorResult) imageResult, imageRequestM43214a.getTarget(), eventListener);
            }
            requestDelegate.mo43126b();
            return imageResult;
        } catch (Throwable th6) {
            th = th6;
            requestDelegate = requestDelegateM43262g;
            eventListener = eventListener2;
            imageRequestM43214a = imageRequest2;
            realImageLoader = realImageLoader2;
            if (th instanceof CancellationException) {
                realImageLoader.m42839k(imageRequestM43214a, eventListener);
                throw th;
            }
            ErrorResult errorResultM43259a5 = realImageLoader.requestService.m43259a(imageRequestM43214a, th);
            realImageLoader.m42840l(errorResultM43259a5, imageRequestM43214a.getTarget(), eventListener);
            requestDelegate.mo43126b();
            return errorResultM43259a5;
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m42839k(ImageRequest request, EventListener eventListener) {
        Logger logger = this.logger;
        if (logger != null && logger.getLevel() <= 4) {
            logger.mo43368a("RealImageLoader", 4, "🏗  Cancelled - " + request.getData(), null);
        }
        eventListener.onCancel(request);
        ImageRequest.Listener listener = request.getListener();
        if (listener != null) {
            listener.onCancel(request);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    /* JADX INFO: renamed from: l */
    private final void m42840l(ErrorResult result, Target target, EventListener eventListener) {
        ImageRequest request = result.getRequest();
        Logger logger = this.logger;
        if (logger != null && logger.getLevel() <= 4) {
            logger.mo43368a("RealImageLoader", 4, "🚨 Failed - " + request.getData() + " - " + result.getThrowable(), null);
        }
        if (target instanceof TransitionTarget) {
            Transition transitionMo43312a = result.getRequest().getTransitionFactory().mo43312a((TransitionTarget) target, result);
            if (transitionMo43312a instanceof NoneTransition) {
                target.mo43232d(result.getDrawable());
            } else {
                eventListener.mo42813f(result.getRequest(), transitionMo43312a);
                transitionMo43312a.mo43311a();
                eventListener.mo42814g(result.getRequest(), transitionMo43312a);
            }
        } else if (target != null) {
            target.mo43232d(result.getDrawable());
        }
        eventListener.onError(request, result);
        ImageRequest.Listener listener = request.getListener();
        if (listener != null) {
            listener.onError(request, result);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX INFO: renamed from: m */
    private final void m42841m(SuccessResult result, Target target, EventListener eventListener) {
        ImageRequest request = result.getRequest();
        DataSource dataSource = result.getDataSource();
        Logger logger = this.logger;
        if (logger != null && logger.getLevel() <= 4) {
            logger.mo43368a("RealImageLoader", 4, Utils.m43347g(dataSource) + " Successful (" + dataSource.name() + ") - " + request.getData(), null);
        }
        if (target instanceof TransitionTarget) {
            Transition transitionMo43312a = result.getRequest().getTransitionFactory().mo43312a((TransitionTarget) target, result);
            if (transitionMo43312a instanceof NoneTransition) {
                target.mo43230a(result.getDrawable());
            } else {
                eventListener.mo42813f(result.getRequest(), transitionMo43312a);
                transitionMo43312a.mo43311a();
                eventListener.mo42814g(result.getRequest(), transitionMo43312a);
            }
        } else if (target != null) {
            target.mo43230a(result.getDrawable());
        }
        eventListener.onSuccess(request, result);
        ImageRequest.Listener listener = request.getListener();
        if (listener != null) {
            listener.onSuccess(request, result);
        }
    }

    @Override // coil.ImageLoader
    /* JADX INFO: renamed from: a */
    public Disposable mo42823a(ImageRequest request) {
        Deferred deferredM158292b = BuildersKt__Builders_commonKt.m158292b(this.scope, null, null, new RealImageLoader$enqueue$job$1(this, request, null), 3, null);
        return request.getTarget() instanceof ViewTarget ? Utils.m43353m(((ViewTarget) request.getTarget()).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String()).m43273b(deferredM158292b) : new OneShotDisposable(deferredM158292b);
    }

    @Override // coil.ImageLoader
    /* JADX INFO: renamed from: b */
    public Object mo42824b(ImageRequest imageRequest, Continuation continuation) {
        return CoroutineScopeKt.m158413g(new RealImageLoader$execute$2(imageRequest, this, null), continuation);
    }

    @Override // coil.ImageLoader
    /* JADX INFO: renamed from: c */
    public MemoryCache mo42825c() {
        return (MemoryCache) this.memoryCacheLazy.getValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Override // coil.ImageLoader
    public ComponentRegistry getComponents() {
        return this.components;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public DefaultRequestOptions getDefaults() {
        return this.defaults;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Logger getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final ImageLoaderOptions getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: n */
    public final void m42846n(int level) {
        MemoryCache memoryCache;
        Lazy lazy = this.memoryCacheLazy;
        if (lazy == null || (memoryCache = (MemoryCache) lazy.getValue()) == null) {
            return;
        }
        memoryCache.mo43065a(level);
    }
}
