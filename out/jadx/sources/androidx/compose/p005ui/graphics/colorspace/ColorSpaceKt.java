package androidx.compose.p005ui.graphics.colorspace;

import androidx.collection.MutableIntObjectMap;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u000e\u001a*\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a(\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001aO\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aO\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001c\u0010\u001b\u001a?\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0016\u001a?\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0019\u0010\u001e\u001a\u001f\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\u0014\u0010 \u001a\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b(\u0010'\u001a\u001f\u0010!\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010'\u001a'\u0010\u0018\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\u0018\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "source", "destination", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "intent", "Landroidx/compose/ui/graphics/colorspace/Connector;", "j", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;I)Landroidx/compose/ui/graphics/colorspace/Connector;", "h", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "whitePoint", "Landroidx/compose/ui/graphics/colorspace/Adaptation;", "adaptation", "c", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/WhitePoint;Landroidx/compose/ui/graphics/colorspace/Adaptation;)Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "x", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "o", "(DDDDDD)D", CampaignEx.JSON_KEY_AD_Q, "e", "f", TtmlNode.TAG_P, "(DDDDDDDD)D", "r", "", "(Landroidx/compose/ui/graphics/colorspace/WhitePoint;Landroidx/compose/ui/graphics/colorspace/WhitePoint;)Z", "", "([F[F)Z", "m", CampaignEx.JSON_KEY_AD_K, "([F)[F", "lhs", "rhs", "l", "([F[F)[F", C13832nb.f102296q, "matrix", "srcWhitePoint", "dstWhitePoint", "([F[F[F)[F", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ColorSpaceKt {
    /* JADX INFO: renamed from: a */
    public static final double m18270a(double d3, double d4, double d5, double d6, double d7, double d8) {
        return Math.copySign(m18284o(d3 < 0.0d ? -d3 : d3, d4, d5, d6, d7, d8), d3);
    }

    /* JADX INFO: renamed from: b */
    public static final double m18271b(double d3, double d4, double d5, double d6, double d7, double d8) {
        return Math.copySign(m18286q(d3 < 0.0d ? -d3 : d3, d4, d5, d6, d7, d8), d3);
    }

    /* JADX INFO: renamed from: c */
    public static final ColorSpace m18272c(ColorSpace colorSpace, WhitePoint whitePoint, Adaptation adaptation) {
        if (!ColorModel.m18248f(colorSpace.getModel(), ColorModel.INSTANCE.m18254b())) {
            return colorSpace;
        }
        Intrinsics.m151742h(colorSpace, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        Rgb rgb = (Rgb) colorSpace;
        if (m18275f(rgb.getWhitePoint(), whitePoint)) {
            return colorSpace;
        }
        return new Rgb(rgb, m18281l(m18274e(adaptation.getTransform(), rgb.getWhitePoint().m18391c(), whitePoint.m18391c()), rgb.getTransform()), whitePoint);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ColorSpace m18273d(ColorSpace colorSpace, WhitePoint whitePoint, Adaptation adaptation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            adaptation = Adaptation.INSTANCE.m18242a();
        }
        return m18272c(colorSpace, whitePoint, adaptation);
    }

    /* JADX INFO: renamed from: e */
    public static final float[] m18274e(float[] fArr, float[] fArr2, float[] fArr3) {
        float[] fArrM18283n = m18283n(fArr, fArr2);
        float[] fArrM18283n2 = m18283n(fArr, fArr3);
        return m18281l(m18280k(fArr), m18282m(new float[]{fArrM18283n2[0] / fArrM18283n[0], fArrM18283n2[1] / fArrM18283n[1], fArrM18283n2[2] / fArrM18283n[2]}, fArr));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m18275f(WhitePoint whitePoint, WhitePoint whitePoint2) {
        if (whitePoint == whitePoint2) {
            return true;
        }
        return Math.abs(whitePoint.getX() - whitePoint2.getX()) < 0.001f && Math.abs(whitePoint.getY() - whitePoint2.getY()) < 0.001f;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m18276g(float[] fArr, float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (Float.compare(fArr[i3], fArr2[i3]) != 0 && Math.abs(fArr[i3] - fArr2[i3]) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static final Connector m18277h(ColorSpace colorSpace, ColorSpace colorSpace2, int i3) {
        int iM18259d = colorSpace.getId();
        int iM18259d2 = colorSpace2.getId();
        if ((iM18259d | iM18259d2) < 0) {
            return m18279j(colorSpace, colorSpace2, i3);
        }
        MutableIntObjectMap mutableIntObjectMapM18318a = ConnectorKt.m18318a();
        int i4 = iM18259d | (iM18259d2 << 6) | (i3 << 12);
        Object objM2279c = mutableIntObjectMapM18318a.m2279c(i4);
        if (objM2279c == null) {
            objM2279c = m18279j(colorSpace, colorSpace2, i3);
            mutableIntObjectMapM18318a.m2401t(i4, objM2279c);
        }
        return (Connector) objM2279c;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Connector m18278i(ColorSpace colorSpace, ColorSpace colorSpace2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            colorSpace2 = ColorSpaces.f26761a.m18310w();
        }
        if ((i4 & 2) != 0) {
            i3 = RenderIntent.INSTANCE.m18335b();
        }
        return m18277h(colorSpace, colorSpace2, i3);
    }

    /* JADX INFO: renamed from: j */
    private static final Connector m18279j(ColorSpace colorSpace, ColorSpace colorSpace2, int i3) {
        Connector connector;
        if (colorSpace == colorSpace2) {
            return Connector.INSTANCE.m18316c(colorSpace);
        }
        long jM18262g = colorSpace.getModel();
        ColorModel.Companion companion = ColorModel.INSTANCE;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (ColorModel.m18248f(jM18262g, companion.m18254b()) && ColorModel.m18248f(colorSpace2.getModel(), companion.m18254b())) {
            Intrinsics.m151742h(colorSpace, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            Intrinsics.m151742h(colorSpace2, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            connector = new Connector.RgbConnector((Rgb) colorSpace, (Rgb) colorSpace2, i3, defaultConstructorMarker);
        } else {
            connector = new Connector(colorSpace, colorSpace2, i3, defaultConstructorMarker);
        }
        return connector;
    }

    /* JADX INFO: renamed from: k */
    public static final float[] m18280k(float[] fArr) {
        float f3 = fArr[0];
        float f4 = fArr[3];
        float f5 = fArr[6];
        float f6 = fArr[1];
        float f7 = fArr[4];
        float f8 = fArr[7];
        float f9 = fArr[2];
        float f10 = fArr[5];
        float f11 = fArr[8];
        float f12 = (f7 * f11) - (f8 * f10);
        float f13 = (f8 * f9) - (f6 * f11);
        float f14 = (f6 * f10) - (f7 * f9);
        float f15 = (f3 * f12) + (f4 * f13) + (f5 * f14);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f12 / f15;
        fArr2[1] = f13 / f15;
        fArr2[2] = f14 / f15;
        fArr2[3] = ((f5 * f10) - (f4 * f11)) / f15;
        fArr2[4] = ((f11 * f3) - (f5 * f9)) / f15;
        fArr2[5] = ((f9 * f4) - (f10 * f3)) / f15;
        fArr2[6] = ((f4 * f8) - (f5 * f7)) / f15;
        fArr2[7] = ((f5 * f6) - (f8 * f3)) / f15;
        fArr2[8] = ((f3 * f7) - (f4 * f6)) / f15;
        return fArr2;
    }

    /* JADX INFO: renamed from: l */
    public static final float[] m18281l(float[] fArr, float[] fArr2) {
        float f3 = fArr[0];
        float f4 = fArr2[0];
        float f5 = fArr[3];
        float f6 = fArr2[1];
        float f7 = fArr[6];
        float f8 = fArr2[2];
        float f9 = (f3 * f4) + (f5 * f6) + (f7 * f8);
        float f10 = fArr[1];
        float f11 = fArr[4];
        float f12 = fArr[7];
        float f13 = (f10 * f4) + (f11 * f6) + (f12 * f8);
        float f14 = fArr[2];
        float f15 = fArr[5];
        float f16 = fArr[8];
        float f17 = (f4 * f14) + (f6 * f15) + (f8 * f16);
        float f18 = fArr2[3];
        float f19 = fArr2[4];
        float f20 = fArr2[5];
        float f21 = (f3 * f18) + (f5 * f19) + (f7 * f20);
        float f22 = (f10 * f18) + (f11 * f19) + (f12 * f20);
        float f23 = (f18 * f14) + (f19 * f15) + (f20 * f16);
        float f24 = fArr2[6];
        float f25 = fArr2[7];
        float f26 = (f3 * f24) + (f5 * f25);
        float f27 = fArr2[8];
        return new float[]{f9, f13, f17, f21, f22, f23, f26 + (f7 * f27), (f10 * f24) + (f11 * f25) + (f12 * f27), (f14 * f24) + (f15 * f25) + (f16 * f27)};
    }

    /* JADX INFO: renamed from: m */
    public static final float[] m18282m(float[] fArr, float[] fArr2) {
        float f3 = fArr[0];
        float f4 = fArr2[0] * f3;
        float f5 = fArr[1];
        float f6 = fArr2[1] * f5;
        float f7 = fArr[2];
        return new float[]{f4, f6, fArr2[2] * f7, fArr2[3] * f3, fArr2[4] * f5, fArr2[5] * f7, f3 * fArr2[6], f5 * fArr2[7], f7 * fArr2[8]};
    }

    /* JADX INFO: renamed from: n */
    public static final float[] m18283n(float[] fArr, float[] fArr2) {
        float f3 = fArr2[0];
        float f4 = fArr2[1];
        float f5 = fArr2[2];
        fArr2[0] = (fArr[0] * f3) + (fArr[3] * f4) + (fArr[6] * f5);
        fArr2[1] = (fArr[1] * f3) + (fArr[4] * f4) + (fArr[7] * f5);
        fArr2[2] = (fArr[2] * f3) + (fArr[5] * f4) + (fArr[8] * f5);
        return fArr2;
    }

    /* JADX INFO: renamed from: o */
    public static final double m18284o(double d3, double d4, double d5, double d6, double d7, double d8) {
        return d3 >= d7 * d6 ? (Math.pow(d3, 1.0d / d8) - d5) / d4 : d3 / d6;
    }

    /* JADX INFO: renamed from: p */
    public static final double m18285p(double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
        return d3 >= d7 * d6 ? (Math.pow(d3 - d8, 1.0d / d10) - d5) / d4 : (d3 - d9) / d6;
    }

    /* JADX INFO: renamed from: q */
    public static final double m18286q(double d3, double d4, double d5, double d6, double d7, double d8) {
        return d3 >= d7 ? Math.pow((d4 * d3) + d5, d8) : d3 * d6;
    }

    /* JADX INFO: renamed from: r */
    public static final double m18287r(double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
        return d3 >= d7 ? Math.pow((d4 * d3) + d5, d10) + d8 : (d6 * d3) + d9;
    }
}
