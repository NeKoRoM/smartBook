package coil.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.decode.ResourceMetadata;
import coil.p513util.DrawableUtils;
import coil.p513util.Utils;
import coil.request.Options;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0002\u0011\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcoil/fetch/ResourceUriFetcher;", "Lcoil/fetch/Fetcher;", "Landroid/net/Uri;", "data", "Lcoil/request/Options;", "options", "<init>", "(Landroid/net/Uri;Lcoil/request/Options;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;)Ljava/lang/Void;", "Lcoil/fetch/FetchResult;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "Lcoil/request/Options;", "c", "Companion", "Factory", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ResourceUriFetcher implements Fetcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Uri data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Options options;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcoil/fetch/ResourceUriFetcher$Factory;", "Lcoil/fetch/Fetcher$Factory;", "Landroid/net/Uri;", "<init>", "()V", "data", "", "c", "(Landroid/net/Uri;)Z", "Lcoil/request/Options;", "options", "Lcoil/ImageLoader;", "imageLoader", "Lcoil/fetch/Fetcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;Lcoil/request/Options;Lcoil/ImageLoader;)Lcoil/fetch/Fetcher;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Factory implements Fetcher.Factory<Uri> {
        /* JADX INFO: renamed from: c */
        private final boolean m43015c(Uri data) {
            return Intrinsics.m151739e(data.getScheme(), "android.resource");
        }

        @Override // coil.fetch.Fetcher.Factory
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Fetcher mo42985a(Uri data, Options options, ImageLoader imageLoader) {
            if (m43015c(data)) {
                return new ResourceUriFetcher(data, options);
            }
            return null;
        }
    }

    public ResourceUriFetcher(Uri uri, Options options) {
        this.data = uri;
        this.options = options;
    }

    /* JADX INFO: renamed from: b */
    private final Void m43014b(Uri data) {
        throw new IllegalStateException("Invalid android.resource URI: " + data);
    }

    @Override // coil.fetch.Fetcher
    /* JADX INFO: renamed from: a */
    public Object mo42984a(Continuation continuation) {
        Integer numN;
        String authority = this.data.getAuthority();
        if (authority != null) {
            if (StringsKt.m158041n0(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) CollectionsKt.m151095I0(this.data.getPathSegments());
                if (str == null || (numN = StringsKt.m157950n(str)) == null) {
                    m43014b(this.data);
                    throw new KotlinNothingValueException();
                }
                int iIntValue = numN.intValue();
                Context context = this.options.getContext();
                Resources resources = Intrinsics.m151739e(authority, context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String strM43351k = Utils.m43351k(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.m158049r0(charSequence, '/', 0, false, 6, null), charSequence.length()).toString());
                if (!Intrinsics.m151739e(strM43351k, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new SourceResult(ImageSources.m42896b(Okio.buffer(Okio.source(resources.openRawResource(iIntValue, typedValue2))), context, new ResourceMetadata(authority, iIntValue, typedValue2.density)), strM43351k, DataSource.DISK);
                }
                Drawable drawableM43321a = Intrinsics.m151739e(authority, context.getPackageName()) ? coil.p513util.Context.m43321a(context, iIntValue) : coil.p513util.Context.m43324d(context, resources, iIntValue);
                boolean zM43362v = Utils.m43362v(drawableM43321a);
                if (zM43362v) {
                    drawableM43321a = new BitmapDrawable(context.getResources(), DrawableUtils.f50489a.m43372a(drawableM43321a, this.options.getConfig(), this.options.getSize(), this.options.getScale(), this.options.getAllowInexactSize()));
                }
                return new DrawableResult(drawableM43321a, zM43362v, DataSource.DISK);
            }
        }
        m43014b(this.data);
        throw new KotlinNothingValueException();
    }
}
