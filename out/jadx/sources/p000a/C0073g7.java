package p000a;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import coil.ImageLoader;
import coil.request.CachePolicy;
import coil.request.ImageRequest;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: renamed from: a.g7 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0073g7 {

    /* JADX INFO: renamed from: a */
    public final Context f450a;

    /* JADX INFO: renamed from: b */
    public final ImageLoader f451b;

    public C0073g7(Context context, ImageLoader imageLoader) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        this.f450a = context;
        this.f451b = imageLoader;
    }

    /* JADX INFO: renamed from: a */
    public static void m57a(C0073g7 c0073g7, String str, AppCompatImageView targetView) {
        ByteString byteStringDecodeBase64;
        C0222v6 imageRequestBuilder = C0222v6.f1210g;
        c0073g7.getClass();
        Intrinsics.m151744j(targetView, "targetView");
        Intrinsics.m151744j(imageRequestBuilder, "imageRequestBuilder");
        ByteBuffer byteBufferAsByteBuffer = (str == null || (byteStringDecodeBase64 = ByteString.INSTANCE.decodeBase64(str)) == null) ? null : byteStringDecodeBase64.asByteBuffer();
        Intrinsics.m151744j(targetView, "targetView");
        Intrinsics.m151744j(imageRequestBuilder, "imageRequestBuilder");
        ImageRequest.Builder builderM43218e = new ImageRequest.Builder(c0073g7.f450a).m43215b(byteBufferAsByteBuffer).m43219k(targetView).m43218e(CachePolicy.DISABLED);
        imageRequestBuilder.invoke(builderM43218e);
        c0073g7.f451b.mo42823a(builderM43218e.m43214a());
    }
}
