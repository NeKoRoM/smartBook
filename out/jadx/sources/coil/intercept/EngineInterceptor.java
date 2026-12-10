package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.ComponentRegistry;
import coil.EventListener;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.Decoder;
import coil.decode.ImageSource;
import coil.fetch.DrawableResult;
import coil.fetch.FetchResult;
import coil.fetch.SourceResult;
import coil.memory.MemoryCache;
import coil.memory.MemoryCacheService;
import coil.p512size.Scale;
import coil.p512size.Size;
import coil.p513util.Bitmaps;
import coil.p513util.DrawableUtils;
import coil.p513util.Logger;
import coil.p513util.SystemCallbacks;
import coil.p513util.Utils;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.request.RequestService;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 <2\u00020\u0001:\u0002=>B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ@\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001f\u0010 J-\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b'\u0010(J\u0018\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0096@¢\u0006\u0004\b,\u0010-J0\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0081@¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006?"}, m150671d2 = {"Lcoil/intercept/EngineInterceptor;", "Lcoil/intercept/Interceptor;", "Lcoil/ImageLoader;", "imageLoader", "Lcoil/util/SystemCallbacks;", "systemCallbacks", "Lcoil/request/RequestService;", "requestService", "Lcoil/util/Logger;", "logger", "<init>", "(Lcoil/ImageLoader;Lcoil/util/SystemCallbacks;Lcoil/request/RequestService;Lcoil/util/Logger;)V", "Lcoil/request/ImageRequest;", "request", "", "mappedData", "Lcoil/request/Options;", "_options", "Lcoil/EventListener;", "eventListener", "Lcoil/intercept/EngineInterceptor$ExecuteResult;", "j", "(Lcoil/request/ImageRequest;Ljava/lang/Object;Lcoil/request/Options;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil/ComponentRegistry;", "components", "options", "Lcoil/fetch/FetchResult;", CampaignEx.JSON_KEY_AD_K, "(Lcoil/ComponentRegistry;Lcoil/request/ImageRequest;Ljava/lang/Object;Lcoil/request/Options;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil/fetch/SourceResult;", "fetchResult", "i", "(Lcoil/fetch/SourceResult;Lcoil/ComponentRegistry;Lcoil/request/ImageRequest;Ljava/lang/Object;Lcoil/request/Options;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "Lcoil/transform/Transformation;", "transformations", "Landroid/graphics/Bitmap;", "h", "(Landroid/graphics/drawable/Drawable;Lcoil/request/Options;Ljava/util/List;)Landroid/graphics/Bitmap;", "Lcoil/intercept/Interceptor$Chain;", "chain", "Lcoil/request/ImageResult;", "a", "(Lcoil/intercept/Interceptor$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "l", "(Lcoil/intercept/EngineInterceptor$ExecuteResult;Lcoil/request/ImageRequest;Lcoil/request/Options;Lcoil/EventListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil/ImageLoader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcoil/util/SystemCallbacks;", "c", "Lcoil/request/RequestService;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcoil/util/Logger;", "Lcoil/memory/MemoryCacheService;", "e", "Lcoil/memory/MemoryCacheService;", "memoryCacheService", "f", "Companion", "ExecuteResult", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EngineInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ImageLoader imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SystemCallbacks systemCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RequestService requestService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MemoryCacheService memoryCacheService;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcoil/intercept/EngineInterceptor$ExecuteResult;", "", "Landroid/graphics/drawable/Drawable;", "drawable", "", "isSampled", "Lcoil/decode/DataSource;", "dataSource", "", "diskCacheKey", "<init>", "(Landroid/graphics/drawable/Drawable;ZLcoil/decode/DataSource;Ljava/lang/String;)V", "a", "(Landroid/graphics/drawable/Drawable;ZLcoil/decode/DataSource;Ljava/lang/String;)Lcoil/intercept/EngineInterceptor$ExecuteResult;", "Landroid/graphics/drawable/Drawable;", "e", "()Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "f", "()Z", "c", "Lcoil/decode/DataSource;", "()Lcoil/decode/DataSource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "()Ljava/lang/String;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class ExecuteResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Drawable drawable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean isSampled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final DataSource dataSource;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String diskCacheKey;

        public ExecuteResult(Drawable drawable, boolean z2, DataSource dataSource, String str) {
            this.drawable = drawable;
            this.isSampled = z2;
            this.dataSource = dataSource;
            this.diskCacheKey = str;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ ExecuteResult m43033b(ExecuteResult executeResult, Drawable drawable, boolean z2, DataSource dataSource, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                drawable = executeResult.drawable;
            }
            if ((i3 & 2) != 0) {
                z2 = executeResult.isSampled;
            }
            if ((i3 & 4) != 0) {
                dataSource = executeResult.dataSource;
            }
            if ((i3 & 8) != 0) {
                str = executeResult.diskCacheKey;
            }
            return executeResult.m43034a(drawable, z2, dataSource, str);
        }

        /* JADX INFO: renamed from: a */
        public final ExecuteResult m43034a(Drawable drawable, boolean isSampled, DataSource dataSource, String diskCacheKey) {
            return new ExecuteResult(drawable, isSampled, dataSource, diskCacheKey);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final DataSource getDataSource() {
            return this.dataSource;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSampled() {
            return this.isSampled;
        }
    }

    public EngineInterceptor(ImageLoader imageLoader, SystemCallbacks systemCallbacks, RequestService requestService, Logger logger) {
        this.imageLoader = imageLoader;
        this.systemCallbacks = systemCallbacks;
        this.requestService = requestService;
        this.logger = logger;
        this.memoryCacheService = new MemoryCacheService(imageLoader, requestService, logger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final Bitmap m43027h(Drawable drawable, Options options, List transformations) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Bitmap.Config configM43315c = Bitmaps.m43315c(bitmap);
            if (ArraysKt.m150978h0(Utils.m43356p(), configM43315c)) {
                return bitmap;
            }
            Logger logger = this.logger;
            if (logger != null && logger.getLevel() <= 4) {
                logger.mo43368a("EngineInterceptor", 4, "Converting bitmap with config " + configM43315c + " to apply transformations: " + transformations + '.', null);
            }
        } else {
            Logger logger2 = this.logger;
            if (logger2 != null && logger2.getLevel() <= 4) {
                logger2.mo43368a("EngineInterceptor", 4, "Converting drawable of type " + drawable.getClass().getCanonicalName() + " to apply transformations: " + transformations + '.', null);
            }
        }
        return DrawableUtils.f50489a.m43372a(drawable, options.getConfig(), options.getSize(), options.getScale(), options.getAllowInexactSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00ac -> B:21:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: i */
    public final java.lang.Object m43028i(coil.fetch.SourceResult r18, coil.ComponentRegistry r19, coil.request.ImageRequest r20, java.lang.Object r21, coil.request.Options r22, coil.EventListener r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor.m43028i(coil.fetch.SourceResult, coil.ComponentRegistry, coil.request.ImageRequest, java.lang.Object, coil.request.Options, coil.EventListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x0134 A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #2 {all -> 0x00bf, blocks: (B:46:0x0129, B:48:0x0134, B:54:0x0174, B:56:0x0178, B:77:0x01e4, B:78:0x01e9, B:28:0x00a6, B:30:0x00b8, B:42:0x00ec, B:35:0x00c3, B:37:0x00d2, B:38:0x00d9, B:40:0x00df, B:41:0x00e6), top: B:91:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0164  */
    /* JADX WARN: Code duplicated, block: B:54:0x0174 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #2 {all -> 0x00bf, blocks: (B:46:0x0129, B:48:0x0134, B:54:0x0174, B:56:0x0178, B:77:0x01e4, B:78:0x01e9, B:28:0x00a6, B:30:0x00b8, B:42:0x00ec, B:35:0x00c3, B:37:0x00d2, B:38:0x00d9, B:40:0x00df, B:41:0x00e6), top: B:91:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0178 A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #2 {all -> 0x00bf, blocks: (B:46:0x0129, B:48:0x0134, B:54:0x0174, B:56:0x0178, B:77:0x01e4, B:78:0x01e9, B:28:0x00a6, B:30:0x00b8, B:42:0x00ec, B:35:0x00c3, B:37:0x00d2, B:38:0x00d9, B:40:0x00df, B:41:0x00e6), top: B:91:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x019d  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01e4 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #2 {all -> 0x00bf, blocks: (B:46:0x0129, B:48:0x0134, B:54:0x0174, B:56:0x0178, B:77:0x01e4, B:78:0x01e9, B:28:0x00a6, B:30:0x00b8, B:42:0x00ec, B:35:0x00c3, B:37:0x00d2, B:38:0x00d9, B:40:0x00df, B:41:0x00e6), top: B:91:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: j */
    public final Object m43029j(ImageRequest imageRequest, Object obj, Options options, EventListener eventListener, Continuation continuation) throws Throwable {
        EngineInterceptor$execute$1 engineInterceptor$execute$1;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object obj2;
        EventListener eventListener2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        ImageRequest imageRequest2;
        EngineInterceptor engineInterceptor;
        Object obj3;
        FetchResult fetchResult;
        Ref.ObjectRef objectRef6;
        ImageRequest imageRequest3;
        ExecuteResult executeResult;
        EngineInterceptor engineInterceptor2;
        EventListener eventListener3;
        ImageRequest imageRequest4;
        EngineInterceptor engineInterceptor3;
        SourceResult sourceResult;
        ImageSource source;
        Object obj4;
        SourceResult sourceResult2;
        ImageSource source2;
        Bitmap bitmap;
        if (continuation instanceof EngineInterceptor$execute$1) {
            engineInterceptor$execute$1 = (EngineInterceptor$execute$1) continuation;
            int i3 = engineInterceptor$execute$1.f50121v;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$execute$1.f50121v = i3 - Integer.MIN_VALUE;
            } else {
                engineInterceptor$execute$1 = new EngineInterceptor$execute$1(this, continuation);
            }
        } else {
            engineInterceptor$execute$1 = new EngineInterceptor$execute$1(this, continuation);
        }
        EngineInterceptor$execute$1 engineInterceptor$execute$2 = engineInterceptor$execute$1;
        Object objM43030k = engineInterceptor$execute$2.f50119t;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = engineInterceptor$execute$2.f50121v;
        if (i4 == 0) {
            ResultKt.m150695b(objM43030k);
            Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
            objectRef7.f175969b = options;
            Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
            objectRef8.f175969b = this.imageLoader.getComponents();
            objectRef = new Ref.ObjectRef();
            try {
                objectRef7.f175969b = this.requestService.m43263h((Options) objectRef7.f175969b);
                if (imageRequest.getFetcherFactory() != null || imageRequest.getDecoderFactory() != null) {
                    ComponentRegistry.Builder builderM42798h = ((ComponentRegistry) objectRef8.f175969b).m42798h();
                    Pair fetcherFactory = imageRequest.getFetcherFactory();
                    if (fetcherFactory != null) {
                        builderM42798h.getFetcherFactories().add(0, fetcherFactory);
                    }
                    Decoder.Factory decoderFactory = imageRequest.getDecoderFactory();
                    if (decoderFactory != null) {
                        builderM42798h.getDecoderFactories().add(0, decoderFactory);
                    }
                    objectRef8.f175969b = builderM42798h.m42805e();
                }
                ComponentRegistry componentRegistry = (ComponentRegistry) objectRef8.f175969b;
                Options options2 = (Options) objectRef7.f175969b;
                engineInterceptor$execute$2.f50111l = this;
                engineInterceptor$execute$2.f50112m = imageRequest;
                engineInterceptor$execute$2.f50113n = obj;
                engineInterceptor$execute$2.f50114o = eventListener;
                engineInterceptor$execute$2.f50115p = objectRef7;
                engineInterceptor$execute$2.f50116q = objectRef8;
                engineInterceptor$execute$2.f50117r = objectRef;
                engineInterceptor$execute$2.f50118s = objectRef;
                engineInterceptor$execute$2.f50121v = 1;
                objM43030k = m43030k(componentRegistry, imageRequest, obj, options2, eventListener, engineInterceptor$execute$2);
                if (objM43030k == objF) {
                    return objF;
                }
                obj2 = obj;
                eventListener2 = eventListener;
                objectRef3 = objectRef7;
                objectRef4 = objectRef8;
                objectRef5 = objectRef;
                imageRequest2 = imageRequest;
                engineInterceptor = this;
                objectRef5.f175969b = objM43030k;
                obj3 = objectRef.f175969b;
                fetchResult = (FetchResult) obj3;
                if (fetchResult instanceof SourceResult) {
                    CoroutineDispatcher decoderDispatcher = imageRequest2.getDecoderDispatcher();
                    EngineInterceptor$execute$executeResult$1 engineInterceptor$execute$executeResult$1 = new EngineInterceptor$execute$executeResult$1(engineInterceptor, objectRef, objectRef4, imageRequest2, obj2, objectRef3, eventListener2, null);
                    engineInterceptor$execute$2.f50111l = engineInterceptor;
                    engineInterceptor$execute$2.f50112m = imageRequest2;
                    engineInterceptor$execute$2.f50113n = eventListener2;
                    engineInterceptor$execute$2.f50114o = objectRef3;
                    engineInterceptor$execute$2.f50115p = objectRef;
                    engineInterceptor$execute$2.f50116q = null;
                    engineInterceptor$execute$2.f50117r = null;
                    engineInterceptor$execute$2.f50118s = null;
                    engineInterceptor$execute$2.f50121v = 2;
                    objM43030k = BuildersKt.m158288g(decoderDispatcher, engineInterceptor$execute$executeResult$1, engineInterceptor$execute$2);
                    if (objM43030k == objF) {
                        return objF;
                    }
                    eventListener3 = eventListener2;
                    imageRequest4 = imageRequest2;
                    engineInterceptor3 = engineInterceptor;
                    objectRef2 = objectRef;
                    objectRef = objectRef2;
                    engineInterceptor2 = engineInterceptor3;
                    eventListener2 = eventListener3;
                    imageRequest3 = imageRequest4;
                    Ref.ObjectRef objectRef9 = objectRef3;
                    executeResult = (ExecuteResult) objM43030k;
                    objectRef6 = objectRef9;
                } else {
                    if (fetchResult instanceof DrawableResult) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ExecuteResult executeResult2 = new ExecuteResult(((DrawableResult) obj3).getDrawable(), ((DrawableResult) objectRef.f175969b).getIsSampled(), ((DrawableResult) objectRef.f175969b).getDataSource(), null);
                    objectRef6 = objectRef3;
                    imageRequest3 = imageRequest2;
                    executeResult = executeResult2;
                    engineInterceptor2 = engineInterceptor;
                }
                obj4 = objectRef.f175969b;
                if (obj4 instanceof SourceResult) {
                    sourceResult2 = (SourceResult) obj4;
                } else {
                    sourceResult2 = null;
                }
                if (sourceResult2 != null) {
                    Utils.m43344d(source2);
                }
                Options options3 = (Options) objectRef6.f175969b;
                engineInterceptor$execute$2.f50111l = null;
                engineInterceptor$execute$2.f50112m = null;
                engineInterceptor$execute$2.f50113n = null;
                engineInterceptor$execute$2.f50114o = null;
                engineInterceptor$execute$2.f50115p = null;
                engineInterceptor$execute$2.f50116q = null;
                engineInterceptor$execute$2.f50117r = null;
                engineInterceptor$execute$2.f50118s = null;
                engineInterceptor$execute$2.f50121v = 3;
                objM43030k = engineInterceptor2.m43032l(executeResult, imageRequest3, options3, eventListener2, engineInterceptor$execute$2);
                if (objM43030k == objF) {
                    return objF;
                }
            } catch (Throwable th) {
                th = th;
                objectRef2 = objectRef;
                Object obj5 = objectRef2.f175969b;
                if (obj5 instanceof SourceResult) {
                }
                if (sourceResult != null) {
                    Utils.m43344d(source);
                }
                throw th;
            }
        } else if (i4 == 1) {
            objectRef5 = (Ref.ObjectRef) engineInterceptor$execute$2.f50118s;
            Ref.ObjectRef objectRef10 = (Ref.ObjectRef) engineInterceptor$execute$2.f50117r;
            Ref.ObjectRef objectRef11 = (Ref.ObjectRef) engineInterceptor$execute$2.f50116q;
            Ref.ObjectRef objectRef12 = (Ref.ObjectRef) engineInterceptor$execute$2.f50115p;
            eventListener2 = (EventListener) engineInterceptor$execute$2.f50114o;
            Object obj6 = engineInterceptor$execute$2.f50113n;
            imageRequest2 = (ImageRequest) engineInterceptor$execute$2.f50112m;
            engineInterceptor = (EngineInterceptor) engineInterceptor$execute$2.f50111l;
            try {
                ResultKt.m150695b(objM43030k);
                objectRef = objectRef10;
                objectRef4 = objectRef11;
                objectRef3 = objectRef12;
                obj2 = obj6;
                objectRef5.f175969b = objM43030k;
                obj3 = objectRef.f175969b;
                fetchResult = (FetchResult) obj3;
                if (fetchResult instanceof SourceResult) {
                    CoroutineDispatcher decoderDispatcher2 = imageRequest2.getDecoderDispatcher();
                    EngineInterceptor$execute$executeResult$1 engineInterceptor$execute$executeResult$2 = new EngineInterceptor$execute$executeResult$1(engineInterceptor, objectRef, objectRef4, imageRequest2, obj2, objectRef3, eventListener2, null);
                    engineInterceptor$execute$2.f50111l = engineInterceptor;
                    engineInterceptor$execute$2.f50112m = imageRequest2;
                    engineInterceptor$execute$2.f50113n = eventListener2;
                    engineInterceptor$execute$2.f50114o = objectRef3;
                    engineInterceptor$execute$2.f50115p = objectRef;
                    engineInterceptor$execute$2.f50116q = null;
                    engineInterceptor$execute$2.f50117r = null;
                    engineInterceptor$execute$2.f50118s = null;
                    engineInterceptor$execute$2.f50121v = 2;
                    objM43030k = BuildersKt.m158288g(decoderDispatcher2, engineInterceptor$execute$executeResult$2, engineInterceptor$execute$2);
                    if (objM43030k == objF) {
                        return objF;
                    }
                    eventListener3 = eventListener2;
                    imageRequest4 = imageRequest2;
                    engineInterceptor3 = engineInterceptor;
                    objectRef2 = objectRef;
                    objectRef = objectRef2;
                    engineInterceptor2 = engineInterceptor3;
                    eventListener2 = eventListener3;
                    imageRequest3 = imageRequest4;
                    Ref.ObjectRef objectRef13 = objectRef3;
                    executeResult = (ExecuteResult) objM43030k;
                    objectRef6 = objectRef13;
                } else {
                    if (fetchResult instanceof DrawableResult) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ExecuteResult executeResult3 = new ExecuteResult(((DrawableResult) obj3).getDrawable(), ((DrawableResult) objectRef.f175969b).getIsSampled(), ((DrawableResult) objectRef.f175969b).getDataSource(), null);
                    objectRef6 = objectRef3;
                    imageRequest3 = imageRequest2;
                    executeResult = executeResult3;
                    engineInterceptor2 = engineInterceptor;
                }
                obj4 = objectRef.f175969b;
                if (obj4 instanceof SourceResult) {
                    sourceResult2 = (SourceResult) obj4;
                } else {
                    sourceResult2 = null;
                }
                if (sourceResult2 != null) {
                    Utils.m43344d(source2);
                }
                Options options4 = (Options) objectRef6.f175969b;
                engineInterceptor$execute$2.f50111l = null;
                engineInterceptor$execute$2.f50112m = null;
                engineInterceptor$execute$2.f50113n = null;
                engineInterceptor$execute$2.f50114o = null;
                engineInterceptor$execute$2.f50115p = null;
                engineInterceptor$execute$2.f50116q = null;
                engineInterceptor$execute$2.f50117r = null;
                engineInterceptor$execute$2.f50118s = null;
                engineInterceptor$execute$2.f50121v = 3;
                objM43030k = engineInterceptor2.m43032l(executeResult, imageRequest3, options4, eventListener2, engineInterceptor$execute$2);
                if (objM43030k == objF) {
                    return objF;
                }
            } catch (Throwable th2) {
                th = th2;
                objectRef2 = objectRef10;
                Object obj7 = objectRef2.f175969b;
                if (obj7 instanceof SourceResult) {
                }
                if (sourceResult != null && (source = sourceResult.getSource()) != null) {
                    Utils.m43344d(source);
                }
                throw th;
            }
        } else if (i4 == 2) {
            objectRef2 = (Ref.ObjectRef) engineInterceptor$execute$2.f50115p;
            objectRef3 = (Ref.ObjectRef) engineInterceptor$execute$2.f50114o;
            eventListener3 = (EventListener) engineInterceptor$execute$2.f50113n;
            imageRequest4 = (ImageRequest) engineInterceptor$execute$2.f50112m;
            engineInterceptor3 = (EngineInterceptor) engineInterceptor$execute$2.f50111l;
            try {
                ResultKt.m150695b(objM43030k);
                objectRef = objectRef2;
                engineInterceptor2 = engineInterceptor3;
                eventListener2 = eventListener3;
                imageRequest3 = imageRequest4;
                Ref.ObjectRef objectRef14 = objectRef3;
                executeResult = (ExecuteResult) objM43030k;
                objectRef6 = objectRef14;
                obj4 = objectRef.f175969b;
                if (obj4 instanceof SourceResult) {
                    sourceResult2 = (SourceResult) obj4;
                } else {
                    sourceResult2 = null;
                }
                if (sourceResult2 != null && (source2 = sourceResult2.getSource()) != null) {
                    Utils.m43344d(source2);
                }
                Options options5 = (Options) objectRef6.f175969b;
                engineInterceptor$execute$2.f50111l = null;
                engineInterceptor$execute$2.f50112m = null;
                engineInterceptor$execute$2.f50113n = null;
                engineInterceptor$execute$2.f50114o = null;
                engineInterceptor$execute$2.f50115p = null;
                engineInterceptor$execute$2.f50116q = null;
                engineInterceptor$execute$2.f50117r = null;
                engineInterceptor$execute$2.f50118s = null;
                engineInterceptor$execute$2.f50121v = 3;
                objM43030k = engineInterceptor2.m43032l(executeResult, imageRequest3, options5, eventListener2, engineInterceptor$execute$2);
                if (objM43030k == objF) {
                    return objF;
                }
            } catch (Throwable th3) {
                th = th3;
                Object obj8 = objectRef2.f175969b;
                sourceResult = obj8 instanceof SourceResult ? (SourceResult) obj8 : null;
                if (sourceResult != null) {
                    Utils.m43344d(source);
                }
                throw th;
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM43030k);
        }
        ExecuteResult executeResult4 = (ExecuteResult) objM43030k;
        Drawable drawable = executeResult4.getDrawable();
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            bitmap.prepareToDraw();
        }
        return executeResult4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:19:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0091 -> B:21:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: k */
    public final java.lang.Object m43030k(coil.ComponentRegistry r10, coil.request.ImageRequest r11, java.lang.Object r12, coil.request.Options r13, coil.EventListener r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor.m43030k(coil.ComponentRegistry, coil.request.ImageRequest, java.lang.Object, coil.request.Options, coil.EventListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.intercept.Interceptor
    /* JADX INFO: renamed from: a */
    public Object mo43031a(Interceptor.Chain chain, Continuation continuation) throws Throwable {
        EngineInterceptor$intercept$1 engineInterceptor$intercept$1;
        EngineInterceptor engineInterceptor;
        if (continuation instanceof EngineInterceptor$intercept$1) {
            engineInterceptor$intercept$1 = (EngineInterceptor$intercept$1) continuation;
            int i3 = engineInterceptor$intercept$1.f50145p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$intercept$1.f50145p = i3 - Integer.MIN_VALUE;
            } else {
                engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(this, continuation);
            }
        } else {
            engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(this, continuation);
        }
        Object objM158288g = engineInterceptor$intercept$1.f50143n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = engineInterceptor$intercept$1.f50145p;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chain = (Interceptor.Chain) engineInterceptor$intercept$1.f50142m;
            engineInterceptor = (EngineInterceptor) engineInterceptor$intercept$1.f50141l;
            try {
                ResultKt.m150695b(objM158288g);
            } catch (Throwable th) {
                th = th;
                if (th instanceof CancellationException) {
                    throw th;
                }
                return engineInterceptor.requestService.m43259a(chain.getRequest(), th);
            }
        }
        ResultKt.m150695b(objM158288g);
        try {
            ImageRequest request = chain.getRequest();
            Object data = request.getData();
            Size size = chain.getSize();
            EventListener eventListenerM43348h = Utils.m43348h(chain);
            Options optionsM43261f = this.requestService.m43261f(request, size);
            Scale scale = optionsM43261f.getScale();
            eventListenerM43348h.mo42815h(request, data);
            Object objM42797g = this.imageLoader.getComponents().m42797g(data, optionsM43261f);
            eventListenerM43348h.mo42810c(request, objM42797g);
            MemoryCache.Key keyM43081f = this.memoryCacheService.m43081f(request, objM42797g, optionsM43261f, eventListenerM43348h);
            MemoryCache.Value valueM43079a = keyM43081f != null ? this.memoryCacheService.m43079a(request, keyM43081f, size, scale) : null;
            if (valueM43079a != null) {
                return this.memoryCacheService.m43082g(chain, request, keyM43081f, valueM43079a);
            }
            CoroutineDispatcher fetcherDispatcher = request.getFetcherDispatcher();
            EngineInterceptor$intercept$2 engineInterceptor$intercept$2 = new EngineInterceptor$intercept$2(this, request, objM42797g, optionsM43261f, eventListenerM43348h, keyM43081f, chain, null);
            engineInterceptor$intercept$1.f50141l = this;
            engineInterceptor$intercept$1.f50142m = chain;
            engineInterceptor$intercept$1.f50145p = 1;
            objM158288g = BuildersKt.m158288g(fetcherDispatcher, engineInterceptor$intercept$2, engineInterceptor$intercept$1);
            return objM158288g == objF ? objF : objM158288g;
        } catch (Throwable th2) {
            th = th2;
            engineInterceptor = this;
            if (th instanceof CancellationException) {
                return engineInterceptor.requestService.m43259a(chain.getRequest(), th);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public final Object m43032l(ExecuteResult executeResult, ImageRequest imageRequest, Options options, EventListener eventListener, Continuation continuation) {
        List transformations = imageRequest.getTransformations();
        if (transformations.isEmpty()) {
            return executeResult;
        }
        if ((executeResult.getDrawable() instanceof BitmapDrawable) || imageRequest.getAllowConversionToBitmap()) {
            return BuildersKt.m158288g(imageRequest.getTransformationDispatcher(), new EngineInterceptor$transform$3(this, executeResult, options, transformations, eventListener, imageRequest, null), continuation);
        }
        Logger logger = this.logger;
        if (logger != null && logger.getLevel() <= 4) {
            logger.mo43368a("EngineInterceptor", 4, "allowConversionToBitmap=false, skipping transformations for type " + executeResult.getDrawable().getClass().getCanonicalName() + '.', null);
        }
        return executeResult;
    }
}
