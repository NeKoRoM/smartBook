package coil;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcoil/Coil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcoil/ImageLoader;", "a", "(Landroid/content/Context;)Lcoil/ImageLoader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcoil/ImageLoader;", "imageLoader", "Lcoil/ImageLoaderFactory;", "c", "Lcoil/ImageLoaderFactory;", "imageLoaderFactory", "coil-singleton_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Coil {

    /* JADX INFO: renamed from: a */
    public static final Coil f49837a = new Coil();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static ImageLoader imageLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static ImageLoaderFactory imageLoaderFactory;

    private Coil() {
    }

    /* JADX INFO: renamed from: a */
    public static final ImageLoader m42789a(Context context) {
        ImageLoader imageLoader2 = imageLoader;
        return imageLoader2 == null ? f49837a.m42790b(context) : imageLoader2;
    }

    /* JADX INFO: renamed from: b */
    private final synchronized ImageLoader m42790b(Context context) {
        ImageLoader imageLoaderM42834a;
        try {
            ImageLoader imageLoader2 = imageLoader;
            if (imageLoader2 != null) {
                return imageLoader2;
            }
            ImageLoaderFactory imageLoaderFactory2 = imageLoaderFactory;
            if (imageLoaderFactory2 == null || (imageLoaderM42834a = imageLoaderFactory2.m42834a()) == null) {
                Object applicationContext = context.getApplicationContext();
                ImageLoaderFactory imageLoaderFactory3 = applicationContext instanceof ImageLoaderFactory ? (ImageLoaderFactory) applicationContext : null;
                imageLoaderM42834a = imageLoaderFactory3 != null ? imageLoaderFactory3.m42834a() : ImageLoaders.m42835a(context);
            }
            imageLoaderFactory = null;
            imageLoader = imageLoaderM42834a;
            return imageLoaderM42834a;
        } catch (Throwable th) {
            throw th;
        }
    }
}
