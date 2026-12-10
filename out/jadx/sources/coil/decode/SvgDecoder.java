package coil.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import androidx.compose.animation.AbstractC0536a;
import coil.ImageLoader;
import coil.fetch.SourceResult;
import coil.p512size.Scale;
import coil.p512size.Size;
import coil.p512size.Sizes;
import coil.p513util.SvgUtils;
import coil.request.Options;
import coil.request.Svgs;
import com.caverock.androidsvg.RenderOptions;
import com.caverock.androidsvg.SVG;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.InterruptibleKt;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001eB#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, m150671d2 = {"Lcoil/decode/SvgDecoder;", "Lcoil/decode/Decoder;", "Lcoil/decode/ImageSource;", "source", "Lcoil/request/Options;", "options", "", "useViewBoundsAsIntrinsicSize", "<init>", "(Lcoil/decode/ImageSource;Lcoil/request/Options;Z)V", "", "srcWidth", "srcHeight", "Lcoil/size/Scale;", "scale", "Lkotlin/Pair;", "e", "(FFLcoil/size/Scale;)Lkotlin/Pair;", "Lcoil/decode/DecodeResult;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil/decode/ImageSource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcoil/request/Options;", "c", "Z", "f", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "Factory", "coil-svg_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SvgDecoder implements Decoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ImageSource source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean useViewBoundsAsIntrinsicSize;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcoil/decode/SvgDecoder$Factory;", "Lcoil/decode/Decoder$Factory;", "", "useViewBoundsAsIntrinsicSize", "<init>", "(Z)V", "Lcoil/fetch/SourceResult;", "result", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/fetch/SourceResult;)Z", "Lcoil/request/Options;", "options", "Lcoil/ImageLoader;", "imageLoader", "Lcoil/decode/Decoder;", "a", "(Lcoil/fetch/SourceResult;Lcoil/request/Options;Lcoil/ImageLoader;)Lcoil/decode/Decoder;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", "getUseViewBoundsAsIntrinsicSize", "()Z", "coil-svg_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Factory implements Decoder.Factory {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean useViewBoundsAsIntrinsicSize;

        public Factory(boolean z2) {
            this.useViewBoundsAsIntrinsicSize = z2;
        }

        public /* synthetic */ Factory(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? true : z2);
        }

        /* JADX INFO: renamed from: b */
        private final boolean m42908b(SourceResult result) {
            return Intrinsics.m151739e(result.getMimeType(), "image/svg+xml") || SvgDecodeUtils.m42902a(DecodeUtils.f49937a, result.getSource().mo42892b());
        }

        @Override // coil.decode.Decoder.Factory
        /* JADX INFO: renamed from: a */
        public Decoder mo42872a(SourceResult result, Options options, ImageLoader imageLoader) {
            if (m42908b(result)) {
                return new SvgDecoder(result.getSource(), options, this.useViewBoundsAsIntrinsicSize);
            }
            return null;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Factory) && this.useViewBoundsAsIntrinsicSize == ((Factory) other).useViewBoundsAsIntrinsicSize;
        }

        public int hashCode() {
            return AbstractC0536a.m3176a(this.useViewBoundsAsIntrinsicSize);
        }
    }

    public SvgDecoder(ImageSource imageSource, Options options, boolean z2) {
        this.source = imageSource;
        this.options = options;
        this.useViewBoundsAsIntrinsicSize = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final Pair m42906e(float srcWidth, float srcHeight, Scale scale) {
        if (!Sizes.m43282a(this.options.getSize())) {
            Size size = this.options.getSize();
            return TuplesKt.m150704a(Float.valueOf(SvgUtils.m43337c(size.getWidth(), scale)), Float.valueOf(SvgUtils.m43337c(size.getHeight(), scale)));
        }
        if (srcWidth <= 0.0f) {
            srcWidth = 512.0f;
        }
        if (srcHeight <= 0.0f) {
            srcHeight = 512.0f;
        }
        return TuplesKt.m150704a(Float.valueOf(srcWidth), Float.valueOf(srcHeight));
    }

    @Override // coil.decode.Decoder
    /* JADX INFO: renamed from: a */
    public Object mo42870a(Continuation continuation) {
        return InterruptibleKt.m158510c(null, new Function0<DecodeResult>() { // from class: coil.decode.SvgDecoder$decode$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DecodeResult invoke() {
                float fM60312h;
                float fM60310f;
                int iD;
                int iD2;
                BufferedSource bufferedSourceMo42892b = this.f49980g.source.mo42892b();
                try {
                    SVG svgM60301l = SVG.m60301l(bufferedSourceMo42892b.inputStream());
                    CloseableKt.m151481a(bufferedSourceMo42892b, null);
                    RectF rectFM60311g = svgM60301l.m60311g();
                    if (!this.f49980g.getUseViewBoundsAsIntrinsicSize() || rectFM60311g == null) {
                        fM60312h = svgM60301l.m60312h();
                        fM60310f = svgM60301l.m60310f();
                    } else {
                        fM60312h = rectFM60311g.width();
                        fM60310f = rectFM60311g.height();
                    }
                    SvgDecoder svgDecoder = this.f49980g;
                    Pair pairM42906e = svgDecoder.m42906e(fM60312h, fM60310f, svgDecoder.options.getScale());
                    float fFloatValue = ((Number) pairM42906e.getFirst()).floatValue();
                    float fFloatValue2 = ((Number) pairM42906e.getSecond()).floatValue();
                    if (fM60312h <= 0.0f || fM60310f <= 0.0f) {
                        iD = MathKt.m151831d(fFloatValue);
                        iD2 = MathKt.m151831d(fFloatValue2);
                    } else {
                        float fM42880d = DecodeUtils.m42880d(fM60312h, fM60310f, fFloatValue, fFloatValue2, this.f49980g.options.getScale());
                        iD = (int) (fM42880d * fM60312h);
                        iD2 = (int) (fM42880d * fM60310f);
                    }
                    if (rectFM60311g == null && fM60312h > 0.0f && fM60310f > 0.0f) {
                        svgM60301l.m60323y(0.0f, 0.0f, fM60312h, fM60310f);
                    }
                    svgM60301l.m60324z("100%");
                    svgM60301l.m60322x("100%");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iD, iD2, SvgUtils.m43338d(this.f49980g.options.getConfig()));
                    Intrinsics.m151743i(bitmapCreateBitmap, "createBitmap(width, height, config)");
                    String strM43266a = Svgs.m43266a(this.f49980g.options.getParameters());
                    svgM60301l.m60316r(new Canvas(bitmapCreateBitmap), strM43266a != null ? new RenderOptions().m60289a(strM43266a) : null);
                    return new DecodeResult(new BitmapDrawable(this.f49980g.options.getContext().getResources(), bitmapCreateBitmap), true);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(bufferedSourceMo42892b, th);
                        throw th2;
                    }
                }
            }
        }, continuation, 1, null);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getUseViewBoundsAsIntrinsicSize() {
        return this.useViewBoundsAsIntrinsicSize;
    }
}
