package androidx.compose.p005ui.graphics.colorspace;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000  2\u00020\u0001:\u0002!\"B;\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector;", "", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "source", "destination", "transformSource", "transformDestination", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "renderIntent", "", "transform", "<init>", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;I[FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "intent", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/Color;", "color", "a", "(J)J", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "getSource", "()Landroidx/compose/ui/graphics/colorspace/ColorSpace;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getDestination", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "I", "getRenderIntent-uksYyKA", "()I", "f", "[F", "g", "Companion", "RgbConnector", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class Connector {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ColorSpace source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ColorSpace destination;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ColorSpace transformSource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ColorSpace transformDestination;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int renderIntent;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float[] transform;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "source", "destination", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "intent", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;I)[F", "Landroidx/compose/ui/graphics/colorspace/Connector;", "c", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroidx/compose/ui/graphics/colorspace/Connector;", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final float[] m18315b(ColorSpace source, ColorSpace destination, int intent) {
            if (!RenderIntent.m18330f(intent, RenderIntent.INSTANCE.m18334a())) {
                return null;
            }
            long model = source.getModel();
            ColorModel.Companion companion = ColorModel.INSTANCE;
            boolean zM18248f = ColorModel.m18248f(model, companion.m18254b());
            boolean zM18248f2 = ColorModel.m18248f(destination.getModel(), companion.m18254b());
            if (zM18248f && zM18248f2) {
                return null;
            }
            if (!zM18248f && !zM18248f2) {
                return null;
            }
            if (!zM18248f) {
                source = destination;
            }
            Intrinsics.m151742h(source, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            Rgb rgb = (Rgb) source;
            float[] fArrM18391c = zM18248f ? rgb.getWhitePoint().m18391c() : Illuminant.f26796a.m18322c();
            float[] fArrM18391c2 = zM18248f2 ? rgb.getWhitePoint().m18391c() : Illuminant.f26796a.m18322c();
            return new float[]{fArrM18391c[0] / fArrM18391c2[0], fArrM18391c[1] / fArrM18391c2[1], fArrM18391c[2] / fArrM18391c2[2]};
        }

        /* JADX INFO: renamed from: c */
        public final Connector m18316c(final ColorSpace source) {
            final int iM18336c = RenderIntent.INSTANCE.m18336c();
            return new Connector(source, iM18336c) { // from class: androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1
                {
                    super(source, source, iM18336c, null);
                }

                @Override // androidx.compose.p005ui.graphics.colorspace.Connector
                /* JADX INFO: renamed from: a */
                public long mo18313a(long color) {
                    return color;
                }
            };
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0010ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector$RgbConnector;", "Landroidx/compose/ui/graphics/colorspace/Connector;", "Landroidx/compose/ui/graphics/colorspace/Rgb;", "mSource", "mDestination", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "intent", "<init>", "(Landroidx/compose/ui/graphics/colorspace/Rgb;Landroidx/compose/ui/graphics/colorspace/Rgb;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "source", "destination", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/colorspace/Rgb;Landroidx/compose/ui/graphics/colorspace/Rgb;I)[F", "Landroidx/compose/ui/graphics/Color;", "color", "a", "(J)J", "h", "Landroidx/compose/ui/graphics/colorspace/Rgb;", "i", "j", "[F", "mTransform", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class RgbConnector extends Connector {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final Rgb mSource;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final Rgb mDestination;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final float[] mTransform;

        private RgbConnector(Rgb rgb, Rgb rgb2, int i3) {
            super(rgb, rgb2, rgb, rgb2, i3, null, null);
            this.mSource = rgb;
            this.mDestination = rgb2;
            this.mTransform = m18317b(rgb, rgb2, i3);
        }

        public /* synthetic */ RgbConnector(Rgb rgb, Rgb rgb2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(rgb, rgb2, i3);
        }

        /* JADX INFO: renamed from: b */
        private final float[] m18317b(Rgb source, Rgb destination, int intent) {
            if (ColorSpaceKt.m18275f(source.getWhitePoint(), destination.getWhitePoint())) {
                return ColorSpaceKt.m18281l(destination.getInverseTransform(), source.getTransform());
            }
            float[] transform = source.getTransform();
            float[] inverseTransform = destination.getInverseTransform();
            float[] fArrM18391c = source.getWhitePoint().m18391c();
            float[] fArrM18391c2 = destination.getWhitePoint().m18391c();
            WhitePoint whitePoint = source.getWhitePoint();
            Illuminant illuminant = Illuminant.f26796a;
            if (!ColorSpaceKt.m18275f(whitePoint, illuminant.m18321b())) {
                float[] transform2 = Adaptation.INSTANCE.m18242a().getTransform();
                float[] fArrM18322c = illuminant.m18322c();
                float[] fArrCopyOf = Arrays.copyOf(fArrM18322c, fArrM18322c.length);
                Intrinsics.m151743i(fArrCopyOf, "copyOf(this, size)");
                transform = ColorSpaceKt.m18281l(ColorSpaceKt.m18274e(transform2, fArrM18391c, fArrCopyOf), source.getTransform());
            }
            if (!ColorSpaceKt.m18275f(destination.getWhitePoint(), illuminant.m18321b())) {
                float[] transform3 = Adaptation.INSTANCE.m18242a().getTransform();
                float[] fArrM18322c2 = illuminant.m18322c();
                float[] fArrCopyOf2 = Arrays.copyOf(fArrM18322c2, fArrM18322c2.length);
                Intrinsics.m151743i(fArrCopyOf2, "copyOf(this, size)");
                inverseTransform = ColorSpaceKt.m18280k(ColorSpaceKt.m18281l(ColorSpaceKt.m18274e(transform3, fArrM18391c2, fArrCopyOf2), destination.getTransform()));
            }
            if (RenderIntent.m18330f(intent, RenderIntent.INSTANCE.m18334a())) {
                transform = ColorSpaceKt.m18282m(new float[]{fArrM18391c[0] / fArrM18391c2[0], fArrM18391c[1] / fArrM18391c2[1], fArrM18391c[2] / fArrM18391c2[2]}, transform);
            }
            return ColorSpaceKt.m18281l(inverseTransform, transform);
        }

        @Override // androidx.compose.p005ui.graphics.colorspace.Connector
        /* JADX INFO: renamed from: a */
        public long mo18313a(long color) {
            float fM17833s = Color.m17833s(color);
            float fM17832r = Color.m17832r(color);
            float fM17830p = Color.m17830p(color);
            float fM17829o = Color.m17829o(color);
            float fMo18319a = (float) this.mSource.getEotfFunc().mo18319a(fM17833s);
            float fMo18319a2 = (float) this.mSource.getEotfFunc().mo18319a(fM17832r);
            float fMo18319a3 = (float) this.mSource.getEotfFunc().mo18319a(fM17830p);
            float[] fArr = this.mTransform;
            return ColorKt.m17847a((float) this.mDestination.getOetfFunc().mo18319a((fArr[0] * fMo18319a) + (fArr[3] * fMo18319a2) + (fArr[6] * fMo18319a3)), (float) this.mDestination.getOetfFunc().mo18319a((fArr[1] * fMo18319a) + (fArr[4] * fMo18319a2) + (fArr[7] * fMo18319a3)), (float) this.mDestination.getOetfFunc().mo18319a((fArr[2] * fMo18319a) + (fArr[5] * fMo18319a2) + (fArr[8] * fMo18319a3)), fM17829o, this.mDestination);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private Connector(ColorSpace colorSpace, ColorSpace colorSpace2, int i3) {
        long model = colorSpace.getModel();
        ColorModel.Companion companion = ColorModel.INSTANCE;
        this(colorSpace, colorSpace2, ColorModel.m18248f(model, companion.m18254b()) ? ColorSpaceKt.m18273d(colorSpace, Illuminant.f26796a.m18321b(), null, 2, null) : colorSpace, ColorModel.m18248f(colorSpace2.getModel(), companion.m18254b()) ? ColorSpaceKt.m18273d(colorSpace2, Illuminant.f26796a.m18321b(), null, 2, null) : colorSpace2, i3, INSTANCE.m18315b(colorSpace, colorSpace2, i3), null);
    }

    public /* synthetic */ Connector(ColorSpace colorSpace, ColorSpace colorSpace2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(colorSpace, colorSpace2, i3);
    }

    private Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, ColorSpace colorSpace4, int i3, float[] fArr) {
        this.source = colorSpace;
        this.destination = colorSpace2;
        this.transformSource = colorSpace3;
        this.transformDestination = colorSpace4;
        this.renderIntent = i3;
        this.transform = fArr;
    }

    public /* synthetic */ Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, ColorSpace colorSpace4, int i3, float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(colorSpace, colorSpace2, colorSpace3, colorSpace4, i3, fArr);
    }

    /* JADX INFO: renamed from: a */
    public long mo18313a(long color) {
        float fM17833s = Color.m17833s(color);
        float fM17832r = Color.m17832r(color);
        float fM17830p = Color.m17830p(color);
        float fM17829o = Color.m17829o(color);
        long jMo18265j = this.transformSource.mo18265j(fM17833s, fM17832r, fM17830p);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo18265j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo18265j & 4294967295L));
        float fMo18268m = this.transformSource.mo18268m(fM17833s, fM17832r, fM17830p);
        float[] fArr = this.transform;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fMo18268m *= fArr[2];
        }
        float f3 = fIntBitsToFloat;
        return this.transformDestination.mo18269n(f3, fIntBitsToFloat2, fMo18268m, fM17829o, this.destination);
    }
}
