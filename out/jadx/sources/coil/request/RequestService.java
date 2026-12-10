package coil.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.p504lifecycle.Lifecycle;
import coil.ImageLoader;
import coil.p512size.Dimension;
import coil.p512size.Scale;
import coil.p512size.Size;
import coil.p513util.Bitmaps;
import coil.p513util.HardwareBitmapService;
import coil.p513util.HardwareBitmaps;
import coil.p513util.Logger;
import coil.p513util.Requests;
import coil.p513util.SystemCallbacks;
import coil.p513util.Utils;
import coil.target.Target;
import coil.target.ViewTarget;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010-¨\u0006/"}, m150671d2 = {"Lcoil/request/RequestService;", "", "Lcoil/ImageLoader;", "imageLoader", "Lcoil/util/SystemCallbacks;", "systemCallbacks", "Lcoil/util/Logger;", "logger", "<init>", "(Lcoil/ImageLoader;Lcoil/util/SystemCallbacks;Lcoil/util/Logger;)V", "Lcoil/request/Options;", "options", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/request/Options;)Z", "Lcoil/request/ImageRequest;", "request", "Lcoil/size/Size;", "size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcoil/request/ImageRequest;Lcoil/size/Size;)Z", "e", "(Lcoil/request/ImageRequest;)Z", "initialRequest", "Lkotlinx/coroutines/Job;", "job", "Lcoil/request/RequestDelegate;", "g", "(Lcoil/request/ImageRequest;Lkotlinx/coroutines/Job;)Lcoil/request/RequestDelegate;", "", "throwable", "Lcoil/request/ErrorResult;", "a", "(Lcoil/request/ImageRequest;Ljava/lang/Throwable;)Lcoil/request/ErrorResult;", "f", "(Lcoil/request/ImageRequest;Lcoil/size/Size;)Lcoil/request/Options;", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "c", "(Lcoil/request/ImageRequest;Landroid/graphics/Bitmap$Config;)Z", "h", "(Lcoil/request/Options;)Lcoil/request/Options;", "Lcoil/ImageLoader;", "Lcoil/util/SystemCallbacks;", "Lcoil/util/HardwareBitmapService;", "Lcoil/util/HardwareBitmapService;", "hardwareBitmapService", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RequestService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ImageLoader imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SystemCallbacks systemCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final HardwareBitmapService hardwareBitmapService;

    public RequestService(ImageLoader imageLoader, SystemCallbacks systemCallbacks, Logger logger) {
        this.imageLoader = imageLoader;
        this.systemCallbacks = systemCallbacks;
        this.hardwareBitmapService = HardwareBitmaps.m43328a(logger);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m43256b(Options options) {
        return !Bitmaps.m43316d(options.getConfig()) || this.hardwareBitmapService.getAllowHardware();
    }

    /* JADX INFO: renamed from: d */
    private final boolean m43257d(ImageRequest request, Size size) {
        if (Bitmaps.m43316d(request.getBitmapConfig())) {
            return m43260c(request, request.getBitmapConfig()) && this.hardwareBitmapService.mo43375a(size);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m43258e(ImageRequest request) {
        return request.getTransformations().isEmpty() || ArraysKt.m150978h0(Utils.m43356p(), request.getBitmapConfig());
    }

    /* JADX INFO: renamed from: a */
    public final ErrorResult m43259a(ImageRequest request, Throwable throwable) {
        Drawable drawableM43202t;
        if (!(throwable instanceof NullRequestDataException) || (drawableM43202t = request.m43203u()) == null) {
            drawableM43202t = request.m43202t();
        }
        return new ErrorResult(drawableM43202t, request, throwable);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m43260c(ImageRequest request, Bitmap.Config requestedConfig) {
        if (!Bitmaps.m43316d(requestedConfig)) {
            return true;
        }
        if (!request.getAllowHardware()) {
            return false;
        }
        Target target = request.getTarget();
        if (target instanceof ViewTarget) {
            View view = ((ViewTarget) target).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final Options m43261f(ImageRequest request, Size size) {
        Bitmap.Config bitmapConfig = (m43258e(request) && m43257d(request, size)) ? request.getBitmapConfig() : Bitmap.Config.ARGB_8888;
        Dimension dimensionM43290d = size.m43290d();
        Dimension.Undefined undefined = Dimension.Undefined.f50426a;
        return new Options(request.getContext(), bitmapConfig, request.getColorSpace(), size, (Intrinsics.m151739e(dimensionM43290d, undefined) || Intrinsics.m151739e(size.m43289c(), undefined)) ? Scale.FIT : request.getScale(), Requests.m43332a(request), request.getAllowRgb565() && request.getTransformations().isEmpty() && bitmapConfig != Bitmap.Config.ALPHA_8, request.getPremultipliedAlpha(), request.getDiskCacheKey(), request.getHeaders(), request.getTags(), request.getParameters(), request.getMemoryCachePolicy(), request.getDiskCachePolicy(), request.getNetworkCachePolicy());
    }

    /* JADX INFO: renamed from: g */
    public final RequestDelegate m43262g(ImageRequest initialRequest, Job job) {
        Lifecycle lifecycle = initialRequest.getLifecycle();
        Target target = initialRequest.getTarget();
        return target instanceof ViewTarget ? new ViewTargetRequestDelegate(this.imageLoader, initialRequest, (ViewTarget) target, lifecycle, job) : new BaseRequestDelegate(lifecycle, job);
    }

    /* JADX INFO: renamed from: h */
    public final Options m43263h(Options options) {
        boolean z2;
        Bitmap.Config config;
        CachePolicy cachePolicy;
        Bitmap.Config config2 = options.getConfig();
        CachePolicy networkCachePolicy = options.getNetworkCachePolicy();
        boolean z3 = true;
        if (m43256b(options)) {
            z2 = false;
            config = config2;
        } else {
            config = Bitmap.Config.ARGB_8888;
            z2 = true;
        }
        if (!options.getNetworkCachePolicy().getReadEnabled() || this.systemCallbacks.m43384b()) {
            cachePolicy = networkCachePolicy;
            z3 = z2;
        } else {
            cachePolicy = CachePolicy.DISABLED;
        }
        return z3 ? options.m43234a((16381 & 1) != 0 ? options.context : null, (16381 & 2) != 0 ? options.config : config, (16381 & 4) != 0 ? options.colorSpace : null, (16381 & 8) != 0 ? options.size : null, (16381 & 16) != 0 ? options.scale : null, (16381 & 32) != 0 ? options.allowInexactSize : false, (16381 & 64) != 0 ? options.allowRgb565 : false, (16381 & 128) != 0 ? options.premultipliedAlpha : false, (16381 & 256) != 0 ? options.diskCacheKey : null, (16381 & 512) != 0 ? options.headers : null, (16381 & 1024) != 0 ? options.tags : null, (16381 & C13781a.f101803n) != 0 ? options.parameters : null, (16381 & 4096) != 0 ? options.memoryCachePolicy : null, (16381 & Segment.SIZE) != 0 ? options.diskCachePolicy : null, (16381 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? options.networkCachePolicy : cachePolicy) : options;
    }
}
