package coil.memory;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.EventListener;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.DecodeUtils;
import coil.intercept.EngineInterceptor;
import coil.intercept.Interceptor;
import coil.p512size.Dimension;
import coil.p512size.Scale;
import coil.p512size.Size;
import coil.p512size.Sizes;
import coil.p513util.Bitmaps;
import coil.p513util.Logger;
import coil.p513util.Requests;
import coil.p513util.Utils;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.request.RequestService;
import coil.request.SuccessResult;
import coil.transform.Transformation;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 .2\u00020\u0001:\u00014B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b \u0010\u0016J'\u0010#\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-R\u0018\u00100\u001a\u00020\u0014*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\u0004\u0018\u000101*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00102¨\u00065"}, m150671d2 = {"Lcoil/memory/MemoryCacheService;", "", "Lcoil/ImageLoader;", "imageLoader", "Lcoil/request/RequestService;", "requestService", "Lcoil/util/Logger;", "logger", "<init>", "(Lcoil/ImageLoader;Lcoil/request/RequestService;Lcoil/util/Logger;)V", "Lcoil/request/ImageRequest;", "request", "Lcoil/memory/MemoryCache$Key;", "cacheKey", "Lcoil/memory/MemoryCache$Value;", "cacheValue", "Lcoil/size/Size;", "size", "Lcoil/size/Scale;", "scale", "", "e", "(Lcoil/request/ImageRequest;Lcoil/memory/MemoryCache$Key;Lcoil/memory/MemoryCache$Value;Lcoil/size/Size;Lcoil/size/Scale;)Z", "mappedData", "Lcoil/request/Options;", "options", "Lcoil/EventListener;", "eventListener", "f", "(Lcoil/request/ImageRequest;Ljava/lang/Object;Lcoil/request/Options;Lcoil/EventListener;)Lcoil/memory/MemoryCache$Key;", "a", "(Lcoil/request/ImageRequest;Lcoil/memory/MemoryCache$Key;Lcoil/size/Size;Lcoil/size/Scale;)Lcoil/memory/MemoryCache$Value;", "c", "Lcoil/intercept/EngineInterceptor$ExecuteResult;", "result", "h", "(Lcoil/memory/MemoryCache$Key;Lcoil/request/ImageRequest;Lcoil/intercept/EngineInterceptor$ExecuteResult;)Z", "Lcoil/intercept/Interceptor$Chain;", "chain", "Lcoil/request/SuccessResult;", "g", "(Lcoil/intercept/Interceptor$Chain;Lcoil/request/ImageRequest;Lcoil/memory/MemoryCache$Key;Lcoil/memory/MemoryCache$Value;)Lcoil/request/SuccessResult;", "Lcoil/ImageLoader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcoil/request/RequestService;", "Lcoil/util/Logger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcoil/memory/MemoryCache$Value;)Z", "isSampled", "", "(Lcoil/memory/MemoryCache$Value;)Ljava/lang/String;", "diskCacheKey", "Companion", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MemoryCacheService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ImageLoader imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RequestService requestService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Logger logger;

    public MemoryCacheService(ImageLoader imageLoader, RequestService requestService, Logger logger) {
        this.imageLoader = imageLoader;
        this.requestService = requestService;
        this.logger = logger;
    }

    /* JADX INFO: renamed from: b */
    private final String m43076b(MemoryCache.Value value) {
        Object obj = value.getExtras().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m43077d(MemoryCache.Value value) {
        Object obj = value.getExtras().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m43078e(ImageRequest request, MemoryCache.Key cacheKey, MemoryCache.Value cacheValue, Size size, Scale scale) {
        String str;
        boolean zM43077d = m43077d(cacheValue);
        if (Sizes.m43282a(size)) {
            if (!zM43077d) {
                return true;
            }
            Logger logger = this.logger;
            if (logger != null && logger.getLevel() <= 3) {
                logger.mo43368a("MemoryCacheService", 3, request.getData() + ": Requested original size, but cached image is sampled.", null);
            }
            return false;
        }
        String str2 = (String) cacheKey.getExtras().get("coil#transformation_size");
        if (str2 != null) {
            return Intrinsics.m151739e(str2, size.toString());
        }
        int width = cacheValue.getBitmap().getWidth();
        int height = cacheValue.getBitmap().getHeight();
        Dimension dimensionM43290d = size.m43290d();
        int i3 = dimensionM43290d instanceof Dimension.Pixels ? ((Dimension.Pixels) dimensionM43290d).px : Integer.MAX_VALUE;
        Dimension dimensionM43289c = size.m43289c();
        int i4 = dimensionM43289c instanceof Dimension.Pixels ? ((Dimension.Pixels) dimensionM43289c).px : Integer.MAX_VALUE;
        double dM42879c = DecodeUtils.m42879c(width, height, i3, i4, scale);
        boolean zM43332a = Requests.m43332a(request);
        if (zM43332a) {
            double dF = RangesKt.m151905f(dM42879c, 1.0d);
            str = "MemoryCacheService";
            if (Math.abs(((double) i3) - (((double) width) * dF)) <= 1.0d || Math.abs(((double) i4) - (dF * ((double) height))) <= 1.0d) {
                return true;
            }
        } else {
            str = "MemoryCacheService";
            if ((Utils.m43360t(i3) || Math.abs(i3 - width) <= 1) && (Utils.m43360t(i4) || Math.abs(i4 - height) <= 1)) {
                return true;
            }
        }
        if (dM42879c != 1.0d && !zM43332a) {
            Logger logger2 = this.logger;
            if (logger2 == null || logger2.getLevel() > 3) {
                return false;
            }
            logger2.mo43368a(str, 3, request.getData() + ": Cached image's request size (" + width + ", " + height + ") does not exactly match the requested size (" + size.m43290d() + ", " + size.m43289c() + ", " + scale + ").", null);
            return false;
        }
        String str3 = str;
        if (dM42879c <= 1.0d || !zM43077d) {
            return true;
        }
        Logger logger3 = this.logger;
        if (logger3 == null || logger3.getLevel() > 3) {
            return false;
        }
        logger3.mo43368a(str3, 3, request.getData() + ": Cached image's request size (" + width + ", " + height + ") is smaller than the requested size (" + size.m43290d() + ", " + size.m43289c() + ", " + scale + ").", null);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final MemoryCache.Value m43079a(ImageRequest request, MemoryCache.Key cacheKey, Size size, Scale scale) {
        if (!request.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        MemoryCache memoryCacheMo42825c = this.imageLoader.mo42825c();
        MemoryCache.Value valueMo43066b = memoryCacheMo42825c != null ? memoryCacheMo42825c.mo43066b(cacheKey) : null;
        if (valueMo43066b == null || !m43080c(request, cacheKey, valueMo43066b, size, scale)) {
            return null;
        }
        return valueMo43066b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m43080c(ImageRequest request, MemoryCache.Key cacheKey, MemoryCache.Value cacheValue, Size size, Scale scale) {
        if (this.requestService.m43260c(request, Bitmaps.m43315c(cacheValue.getBitmap()))) {
            return m43078e(request, cacheKey, cacheValue, size, scale);
        }
        Logger logger = this.logger;
        if (logger == null || logger.getLevel() > 3) {
            return false;
        }
        logger.mo43368a("MemoryCacheService", 3, request.getData() + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final MemoryCache.Key m43081f(ImageRequest request, Object mappedData, Options options, EventListener eventListener) {
        MemoryCache.Key memoryCacheKey = request.getMemoryCacheKey();
        if (memoryCacheKey != null) {
            return memoryCacheKey;
        }
        eventListener.mo42812e(request, mappedData);
        String strM42796f = this.imageLoader.getComponents().m42796f(mappedData, options);
        eventListener.mo42808a(request, strM42796f);
        if (strM42796f == null) {
            return null;
        }
        List transformations = request.getTransformations();
        Map mapM43250b = request.getParameters().m43250b();
        if (transformations.isEmpty() && mapM43250b.isEmpty()) {
            return new MemoryCache.Key(strM42796f, null, 2, null);
        }
        Map mapF = MapsKt.m151205F(mapM43250b);
        if (!transformations.isEmpty()) {
            List transformations2 = request.getTransformations();
            int size = transformations2.size();
            for (int i3 = 0; i3 < size; i3++) {
                mapF.put("coil#transformation_" + i3, ((Transformation) transformations2.get(i3)).getCacheKey());
            }
            mapF.put("coil#transformation_size", options.getSize().toString());
        }
        return new MemoryCache.Key(strM42796f, mapF);
    }

    /* JADX INFO: renamed from: g */
    public final SuccessResult m43082g(Interceptor.Chain chain, ImageRequest request, MemoryCache.Key cacheKey, MemoryCache.Value cacheValue) {
        return new SuccessResult(new BitmapDrawable(request.getContext().getResources(), cacheValue.getBitmap()), request, DataSource.MEMORY_CACHE, cacheKey, m43076b(cacheValue), m43077d(cacheValue), Utils.m43361u(chain));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m43083h(MemoryCache.Key cacheKey, ImageRequest request, EngineInterceptor.ExecuteResult result) {
        MemoryCache memoryCacheMo42825c;
        Bitmap bitmap;
        if (request.getMemoryCachePolicy().getWriteEnabled() && (memoryCacheMo42825c = this.imageLoader.mo42825c()) != null && cacheKey != null) {
            Drawable drawableM43037e = result.getDrawable();
            BitmapDrawable bitmapDrawable = drawableM43037e instanceof BitmapDrawable ? (BitmapDrawable) drawableM43037e : null;
            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(result.getIsSampled()));
                String strM43036d = result.getDiskCacheKey();
                if (strM43036d != null) {
                    linkedHashMap.put("coil#disk_cache_key", strM43036d);
                }
                memoryCacheMo42825c.mo43067c(cacheKey, new MemoryCache.Value(bitmap, linkedHashMap));
                return true;
            }
        }
        return false;
    }
}
