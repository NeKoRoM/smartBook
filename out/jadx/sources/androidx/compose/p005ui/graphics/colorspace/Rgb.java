package androidx.compose.p005ui.graphics.colorspace;

import androidx.compose.p005ui.graphics.ColorKt;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 c2\u00020\u0001:\u0001dB]\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B1\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0016BA\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0019B!\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0000\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0010¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0010¢\u0006\u0004\b)\u0010*J=\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010\"J\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u000103H\u0096\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b8\u00109R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010=R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010=R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010D\u001a\u0004\bG\u0010FR\u001a\u0010J\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010FR\u001a\u0010N\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010K\u001a\u0004\bL\u0010MR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170O8\u0006¢\u0006\f\n\u0004\b)\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010T\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010K\u001a\u0004\bS\u0010MR\u001a\u0010W\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010K\u001a\u0004\bV\u0010MR#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170O8\u0006¢\u0006\f\n\u0004\bX\u0010P\u001a\u0004\bY\u0010RR\u001a\u0010\\\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bZ\u0010K\u001a\u0004\b[\u0010MR\u001a\u0010_\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001a\u0010b\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\bC\u0010`\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006e"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/Rgb;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "name", "", "primaries", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "whitePoint", "transform", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "oetf", "eotf", "", "min", AppLovinMediationProvider.MAX, "Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "transferParameters", "", "id", "<init>", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;[FLandroidx/compose/ui/graphics/colorspace/DoubleFunction;Landroidx/compose/ui/graphics/colorspace/DoubleFunction;FFLandroidx/compose/ui/graphics/colorspace/TransferParameters;I)V", "function", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;Landroidx/compose/ui/graphics/colorspace/TransferParameters;I)V", "", "gamma", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;DFFI)V", "colorSpace", "(Landroidx/compose/ui/graphics/colorspace/Rgb;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;)V", "component", "f", "(I)F", "e", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "Landroidx/compose/ui/graphics/Color;", C13832nb.f102296q, "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "R", "()Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "F", "g", "h", "Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "P", "()Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "i", "[F", "O", "()[F", "Q", CampaignEx.JSON_KEY_AD_K, "K", "inverseTransform", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "N", "()Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "oetfOrig", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "L", "()Lkotlin/jvm/functions/Function1;", "M", "oetfFunc", "o", "J", "eotfOrig", TtmlNode.TAG_P, "H", CampaignEx.JSON_KEY_AD_Q, "I", "eotfFunc", "r", "Z", "isWideGamut", "()Z", "s", "isSrgb", "t", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Rgb extends ColorSpace {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u */
    private static final DoubleFunction f26820u = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.e
        @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
        /* JADX INFO: renamed from: a */
        public final double mo18319a(double d3) {
            return Rgb.m18354x(d3);
        }
    };

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final WhitePoint whitePoint;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float min;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float max;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final TransferParameters transferParameters;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final float[] primaries;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final float[] transform;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final float[] inverseTransform;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final DoubleFunction oetfOrig;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function1 oetf;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DoubleFunction oetfFunc;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final DoubleFunction eotfOrig;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Function1 eotf;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DoubleFunction eotfFunc;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final boolean isWideGamut;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final boolean isSrgb;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001a\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010!\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/Rgb$Companion;", "", "<init>", "()V", "", "primaries", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "whitePoint", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "OETF", "EOTF", "", "min", AppLovinMediationProvider.MAX, "", "id", "", "j", "([FLandroidx/compose/ui/graphics/colorspace/WhitePoint;Landroidx/compose/ui/graphics/colorspace/DoubleFunction;Landroidx/compose/ui/graphics/colorspace/DoubleFunction;FFI)Z", "", "point", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "(DLandroidx/compose/ui/graphics/colorspace/DoubleFunction;Landroidx/compose/ui/graphics/colorspace/DoubleFunction;)Z", CampaignEx.JSON_KEY_AD_K, "([FFF)Z", "e", "([F)F", "ax", "ay", "bx", "by", "i", "(FFFF)F", "p1", "p2", "h", "([F[F)Z", "l", "([F)[F", "g", "([FLandroidx/compose/ui/graphics/colorspace/WhitePoint;)[F", "DoubleIdentity", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: e */
        private final float m18372e(float[] primaries) {
            float f3 = primaries[0];
            float f4 = primaries[1];
            float f5 = primaries[2];
            float f6 = primaries[3];
            float f7 = primaries[4];
            float f8 = primaries[5];
            float f9 = ((((((f3 * f6) + (f4 * f7)) + (f5 * f8)) - (f6 * f7)) - (f4 * f5)) - (f3 * f8)) * 0.5f;
            return f9 < 0.0f ? -f9 : f9;
        }

        /* JADX INFO: renamed from: f */
        private final boolean m18373f(double point, DoubleFunction a3, DoubleFunction b3) {
            return Math.abs(a3.mo18319a(point) - b3.mo18319a(point)) <= 0.001d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final float[] m18374g(float[] primaries, WhitePoint whitePoint) {
            float f3 = primaries[0];
            float f4 = primaries[1];
            float f5 = primaries[2];
            float f6 = primaries[3];
            float f7 = primaries[4];
            float f8 = primaries[5];
            float x2 = whitePoint.getX();
            float y2 = whitePoint.getY();
            float f9 = 1;
            float f10 = (f9 - f3) / f4;
            float f11 = (f9 - f5) / f6;
            float f12 = (f9 - f7) / f8;
            float f13 = (f9 - x2) / y2;
            float f14 = f3 / f4;
            float f15 = (f5 / f6) - f14;
            float f16 = (x2 / y2) - f14;
            float f17 = f11 - f10;
            float f18 = (f7 / f8) - f14;
            float f19 = (((f13 - f10) * f15) - (f16 * f17)) / (((f12 - f10) * f15) - (f17 * f18));
            float f20 = (f16 - (f18 * f19)) / f15;
            float f21 = (1.0f - f20) - f19;
            float f22 = f21 / f4;
            float f23 = f20 / f6;
            float f24 = f19 / f8;
            return new float[]{f22 * f3, f21, f22 * ((1.0f - f3) - f4), f23 * f5, f20, f23 * ((1.0f - f5) - f6), f24 * f7, f19, f24 * ((1.0f - f7) - f8)};
        }

        /* JADX INFO: renamed from: h */
        private final boolean m18375h(float[] p2, float[] p3) {
            float f3 = p2[0];
            float f4 = p3[0];
            float f5 = p2[1];
            float f6 = p3[1];
            float f7 = p2[2] - p3[2];
            float f8 = p2[3] - p3[3];
            float f9 = p2[4];
            float f10 = p3[4];
            float f11 = p2[5];
            float f12 = p3[5];
            float[] fArr = {f3 - f4, f5 - f6, f7, f8, f9 - f10, f11 - f12};
            return m18376i(fArr[0], fArr[1], f4 - f10, f6 - f12) >= 0.0f && m18376i(p3[0] - p3[2], p3[1] - p3[3], fArr[0], fArr[1]) >= 0.0f && m18376i(fArr[2], fArr[3], p3[2] - p3[0], p3[3] - p3[1]) >= 0.0f && m18376i(p3[2] - p3[4], p3[3] - p3[5], fArr[2], fArr[3]) >= 0.0f && m18376i(fArr[4], fArr[5], p3[4] - p3[2], p3[5] - p3[3]) >= 0.0f && m18376i(p3[4] - p3[0], p3[5] - p3[1], fArr[4], fArr[5]) >= 0.0f;
        }

        /* JADX INFO: renamed from: i */
        private final float m18376i(float ax, float ay, float bx, float by2) {
            return (ax * by2) - (ay * bx);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public final boolean m18377j(float[] primaries, WhitePoint whitePoint, DoubleFunction OETF, DoubleFunction EOTF, float min, float max, int id) {
            if (id == 0) {
                return true;
            }
            ColorSpaces colorSpaces = ColorSpaces.f26761a;
            if (!ColorSpaceKt.m18276g(primaries, colorSpaces.m18311x()) || !ColorSpaceKt.m18275f(whitePoint, Illuminant.f26796a.m18324e()) || min != 0.0f || max != 1.0f) {
                return false;
            }
            Rgb rgbM18310w = colorSpaces.m18310w();
            for (double d3 = 0.0d; d3 <= 1.0d; d3 += 0.00392156862745098d) {
                if (!m18373f(d3, OETF, rgbM18310w.getOetfOrig()) || !m18373f(d3, EOTF, rgbM18310w.getEotfOrig())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public final boolean m18378k(float[] primaries, float min, float max) {
            float fM18372e = m18372e(primaries);
            ColorSpaces colorSpaces = ColorSpaces.f26761a;
            return (fM18372e / m18372e(colorSpaces.m18306s()) > 0.9f && m18375h(primaries, colorSpaces.m18311x())) || (min < 0.0f && max > 1.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public final float[] m18379l(float[] primaries) {
            float[] fArr = new float[6];
            if (primaries.length == 9) {
                float f3 = primaries[0];
                float f4 = primaries[1];
                float f5 = f3 + f4 + primaries[2];
                fArr[0] = f3 / f5;
                fArr[1] = f4 / f5;
                float f6 = primaries[3];
                float f7 = primaries[4];
                float f8 = f6 + f7 + primaries[5];
                fArr[2] = f6 / f8;
                fArr[3] = f7 / f8;
                float f9 = primaries[6];
                float f10 = primaries[7];
                float f11 = f9 + f10 + primaries[8];
                fArr[4] = f9 / f11;
                fArr[5] = f10 / f11;
            } else {
                ArraysKt.m150880q(primaries, fArr, 0, 0, 6, 6, null);
            }
            return fArr;
        }
    }

    public Rgb(Rgb rgb, float[] fArr, WhitePoint whitePoint) {
        this(rgb.getName(), rgb.primaries, whitePoint, fArr, rgb.oetfOrig, rgb.eotfOrig, rgb.min, rgb.max, rgb.transferParameters, -1);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final double d3, float f3, float f4, int i3) {
        this(str, fArr, whitePoint, null, d3 == 1.0d ? f26820u : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.f
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d4) {
                return Rgb.m18355y(d3, d4);
            }
        }, d3 == 1.0d ? f26820u : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.g
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d4) {
                return Rgb.m18356z(d3, d4);
            }
        }, f3, f4, new TransferParameters(d3, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i3);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final TransferParameters transferParameters, int i3) {
        this(str, fArr, whitePoint, null, (transferParameters.getE() == 0.0d && transferParameters.getF() == 0.0d) ? new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.h
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d3) {
                return Rgb.m18337A(transferParameters, d3);
            }
        } : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.i
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d3) {
                return Rgb.m18338B(transferParameters, d3);
            }
        }, (transferParameters.getE() == 0.0d && transferParameters.getF() == 0.0d) ? new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.j
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d3) {
                return Rgb.m18339C(transferParameters, d3);
            }
        } : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.k
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d3) {
                return Rgb.m18340D(transferParameters, d3);
            }
        }, 0.0f, 1.0f, transferParameters, i3);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, float[] fArr2, DoubleFunction doubleFunction, DoubleFunction doubleFunction2, float f3, float f4, TransferParameters transferParameters, int i3) {
        super(str, ColorModel.INSTANCE.m18254b(), i3, null);
        this.whitePoint = whitePoint;
        this.min = f3;
        this.max = f4;
        this.transferParameters = transferParameters;
        this.oetfOrig = doubleFunction;
        this.oetf = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$oetf$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Double m18381b(double d3) {
                return Double.valueOf(RangesKt.m151910k(this.f26837g.getOetfOrig().mo18319a(d3), this.f26837g.min, this.f26837g.max));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m18381b(((Number) obj).doubleValue());
            }
        };
        this.oetfFunc = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.c
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d3) {
                return Rgb.m18344S(this.f26847a, d3);
            }
        };
        this.eotfOrig = doubleFunction2;
        this.eotf = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$eotf$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Double m18380b(double d3) {
                return Double.valueOf(this.f26836g.getEotfOrig().mo18319a(RangesKt.m151910k(d3, this.f26836g.min, this.f26836g.max)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m18380b(((Number) obj).doubleValue());
            }
        };
        this.eotfFunc = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.d
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d3) {
                return Rgb.m18343G(this.f26848a, d3);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f3 >= f4) {
            throw new IllegalArgumentException("Invalid range: min=" + f3 + ", max=" + f4 + "; min must be strictly < max");
        }
        Companion companion = INSTANCE;
        float[] fArrM18379l = companion.m18379l(fArr);
        this.primaries = fArrM18379l;
        if (fArr2 == null) {
            this.transform = companion.m18374g(fArrM18379l, whitePoint);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.transform = fArr2;
        }
        this.inverseTransform = ColorSpaceKt.m18280k(this.transform);
        this.isWideGamut = companion.m18378k(fArrM18379l, f3, f4);
        this.isSrgb = companion.m18377j(fArrM18379l, whitePoint, doubleFunction, doubleFunction2, f3, f4, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final double m18337A(TransferParameters transferParameters, double d3) {
        return ColorSpaceKt.m18284o(d3, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getGamma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final double m18338B(TransferParameters transferParameters, double d3) {
        return ColorSpaceKt.m18285p(d3, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final double m18339C(TransferParameters transferParameters, double d3) {
        return ColorSpaceKt.m18286q(d3, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getGamma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final double m18340D(TransferParameters transferParameters, double d3) {
        return ColorSpaceKt.m18287r(d3, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final double m18343G(Rgb rgb, double d3) {
        return rgb.eotfOrig.mo18319a(RangesKt.m151910k(d3, rgb.min, rgb.max));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final double m18344S(Rgb rgb, double d3) {
        return RangesKt.m151910k(rgb.oetfOrig.mo18319a(d3), rgb.min, rgb.max);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final double m18354x(double d3) {
        return d3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final double m18355y(double d3, double d4) {
        if (d4 < 0.0d) {
            d4 = 0.0d;
        }
        return Math.pow(d4, 1.0d / d3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final double m18356z(double d3, double d4) {
        if (d4 < 0.0d) {
            d4 = 0.0d;
        }
        return Math.pow(d4, d3);
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final Function1 getEotf() {
        return this.eotf;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final DoubleFunction getEotfFunc() {
        return this.eotfFunc;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final DoubleFunction getEotfOrig() {
        return this.eotfOrig;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final float[] getInverseTransform() {
        return this.inverseTransform;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final Function1 getOetf() {
        return this.oetf;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final DoubleFunction getOetfFunc() {
        return this.oetfFunc;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final DoubleFunction getOetfOrig() {
        return this.oetfOrig;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final float[] getPrimaries() {
        return this.primaries;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final TransferParameters getTransferParameters() {
        return this.transferParameters;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final float[] getTransform() {
        return this.transform;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final WhitePoint getWhitePoint() {
        return this.whitePoint;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: b */
    public float[] mo18257b(float[] v2) {
        ColorSpaceKt.m18283n(this.inverseTransform, v2);
        v2[0] = (float) this.oetfFunc.mo18319a(v2[0]);
        v2[1] = (float) this.oetfFunc.mo18319a(v2[1]);
        v2[2] = (float) this.oetfFunc.mo18319a(v2[2]);
        return v2;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: e */
    public float mo18260e(int component) {
        return this.max;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || Rgb.class != other.getClass() || !super.equals(other)) {
            return false;
        }
        Rgb rgb = (Rgb) other;
        if (Float.compare(rgb.min, this.min) != 0 || Float.compare(rgb.max, this.max) != 0 || !Intrinsics.m151739e(this.whitePoint, rgb.whitePoint) || !Arrays.equals(this.primaries, rgb.primaries)) {
            return false;
        }
        TransferParameters transferParameters = this.transferParameters;
        if (transferParameters != null) {
            return Intrinsics.m151739e(transferParameters, rgb.transferParameters);
        }
        if (rgb.transferParameters == null) {
            return true;
        }
        if (Intrinsics.m151739e(this.oetfOrig, rgb.oetfOrig)) {
            return Intrinsics.m151739e(this.eotfOrig, rgb.eotfOrig);
        }
        return false;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: f */
    public float mo18261f(int component) {
        return this.min;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.whitePoint.hashCode()) * 31) + Arrays.hashCode(this.primaries)) * 31;
        float f3 = this.min;
        int iFloatToIntBits = (iHashCode + (f3 == 0.0f ? 0 : Float.floatToIntBits(f3))) * 31;
        float f4 = this.max;
        int iFloatToIntBits2 = (iFloatToIntBits + (f4 == 0.0f ? 0 : Float.floatToIntBits(f4))) * 31;
        TransferParameters transferParameters = this.transferParameters;
        int iHashCode2 = iFloatToIntBits2 + (transferParameters != null ? transferParameters.hashCode() : 0);
        return this.transferParameters == null ? (((iHashCode2 * 31) + this.oetfOrig.hashCode()) * 31) + this.eotfOrig.hashCode() : iHashCode2;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIsSrgb() {
        return this.isSrgb;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: j */
    public long mo18265j(float v2, float v3, float v4) {
        float fMo18319a = (float) this.eotfFunc.mo18319a(v2);
        float fMo18319a2 = (float) this.eotfFunc.mo18319a(v3);
        float fMo18319a3 = (float) this.eotfFunc.mo18319a(v4);
        float[] fArr = this.transform;
        return (((long) Float.floatToRawIntBits(((fArr[0] * fMo18319a) + (fArr[3] * fMo18319a2)) + (fArr[6] * fMo18319a3))) << 32) | (((long) Float.floatToRawIntBits((fArr[1] * fMo18319a) + (fArr[4] * fMo18319a2) + (fArr[7] * fMo18319a3))) & 4294967295L);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: l */
    public float[] mo18267l(float[] v2) {
        v2[0] = (float) this.eotfFunc.mo18319a(v2[0]);
        v2[1] = (float) this.eotfFunc.mo18319a(v2[1]);
        v2[2] = (float) this.eotfFunc.mo18319a(v2[2]);
        return ColorSpaceKt.m18283n(this.transform, v2);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: m */
    public float mo18268m(float v2, float v3, float v4) {
        float fMo18319a = (float) this.eotfFunc.mo18319a(v2);
        float fMo18319a2 = (float) this.eotfFunc.mo18319a(v3);
        float fMo18319a3 = (float) this.eotfFunc.mo18319a(v4);
        float[] fArr = this.transform;
        return (fArr[2] * fMo18319a) + (fArr[5] * fMo18319a2) + (fArr[8] * fMo18319a3);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: n */
    public long mo18269n(float x2, float y2, float z2, float a3, ColorSpace colorSpace) {
        float[] fArr = this.inverseTransform;
        return ColorKt.m17847a((float) this.oetfFunc.mo18319a((fArr[0] * x2) + (fArr[3] * y2) + (fArr[6] * z2)), (float) this.oetfFunc.mo18319a((fArr[1] * x2) + (fArr[4] * y2) + (fArr[7] * z2)), (float) this.oetfFunc.mo18319a((fArr[2] * x2) + (fArr[5] * y2) + (fArr[8] * z2)), a3, colorSpace);
    }
}
