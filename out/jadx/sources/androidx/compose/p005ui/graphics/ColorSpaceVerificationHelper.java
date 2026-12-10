package androidx.compose.p005ui.graphics;

import android.graphics.ColorSpace;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.graphics.colorspace.ColorSpaces;
import androidx.compose.p005ui.graphics.colorspace.DoubleFunction;
import androidx.compose.p005ui.graphics.colorspace.Rgb;
import androidx.compose.p005ui.graphics.colorspace.TransferParameters;
import androidx.compose.p005ui.graphics.colorspace.WhitePoint;
import java.util.function.DoubleUnaryOperator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/graphics/ColorSpaceVerificationHelper;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "Landroid/graphics/ColorSpace;", "e", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroid/graphics/ColorSpace;", "h", "(Landroid/graphics/ColorSpace;)Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class ColorSpaceVerificationHelper {

    /* JADX INFO: renamed from: a */
    public static final ColorSpaceVerificationHelper f26513a = new ColorSpaceVerificationHelper();

    private ColorSpaceVerificationHelper() {
    }

    @JvmStatic
    @NotNull
    @DoNotInline
    @RequiresApi
    /* JADX INFO: renamed from: e */
    public static final ColorSpace m17868e(@NotNull androidx.compose.p005ui.graphics.colorspace.ColorSpace colorSpace) {
        ColorSpace.Rgb.TransferParameters transferParametersM19121a;
        ColorSpace.Rgb rgbM19127a;
        ColorSpaces colorSpaces = ColorSpaces.f26761a;
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18310w())) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18292e())) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18293f())) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18294g())) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18295h())) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18296i())) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18297j())) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18298k())) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18300m())) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18301n())) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18302o())) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18303p())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18304q())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18305r())) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18308u())) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (Intrinsics.m151739e(colorSpace, colorSpaces.m18309v())) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(colorSpace instanceof Rgb)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Rgb rgb = (Rgb) colorSpace;
        float[] fArrM18391c = rgb.getWhitePoint().m18391c();
        TransferParameters transferParameters = rgb.getTransferParameters();
        if (transferParameters != null) {
            AbstractC1463b2.m18235a();
            transferParametersM19121a = AbstractC1597x1.m19121a(transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma());
        } else {
            transferParametersM19121a = null;
        }
        if (transferParametersM19121a != null) {
            AbstractC1467c2.m18239a();
            rgbM19127a = AbstractC1600y1.m19124a(colorSpace.getName(), rgb.getPrimaries(), fArrM18391c, transferParametersM19121a);
        } else {
            AbstractC1467c2.m18239a();
            String name = colorSpace.getName();
            float[] primaries = rgb.getPrimaries();
            final Function1 oetf = rgb.getOetf();
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.m2
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d3) {
                    return ColorSpaceVerificationHelper.m17869f(oetf, d3);
                }
            };
            final Function1 eotf = rgb.getEotf();
            rgbM19127a = AbstractC1603z1.m19127a(name, primaries, fArrM18391c, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.n2
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d3) {
                    return ColorSpaceVerificationHelper.m17870g(eotf, d3);
                }
            }, colorSpace.mo18261f(0), colorSpace.mo18260e(0));
        }
        return AbstractC1599y0.m19123a(rgbM19127a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final double m17869f(Function1 function1, double d3) {
        return ((Number) function1.invoke(Double.valueOf(d3))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final double m17870g(Function1 function1, double d3) {
        return ((Number) function1.invoke(Double.valueOf(d3))).doubleValue();
    }

    @JvmStatic
    @NotNull
    @DoNotInline
    @RequiresApi
    /* JADX INFO: renamed from: h */
    public static final androidx.compose.p005ui.graphics.colorspace.ColorSpace m17871h(@NotNull final ColorSpace colorSpace) {
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return ColorSpaces.f26761a.m18310w();
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return ColorSpaces.f26761a.m18292e();
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return ColorSpaces.f26761a.m18293f();
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return ColorSpaces.f26761a.m18294g();
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return ColorSpaces.f26761a.m18295h();
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return ColorSpaces.f26761a.m18296i();
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return ColorSpaces.f26761a.m18297j();
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return ColorSpaces.f26761a.m18298k();
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return ColorSpaces.f26761a.m18300m();
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return ColorSpaces.f26761a.m18301n();
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return ColorSpaces.f26761a.m18302o();
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return ColorSpaces.f26761a.m18303p();
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return ColorSpaces.f26761a.m18304q();
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return ColorSpaces.f26761a.m18305r();
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return ColorSpaces.f26761a.m18308u();
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return ColorSpaces.f26761a.m18309v();
        }
        if (!AbstractC1490f1.m18495a(colorSpace)) {
            return ColorSpaces.f26761a.m18310w();
        }
        ColorSpace.Rgb.TransferParameters transferParameters = AbstractC1494g1.m18499a(colorSpace).getTransferParameters();
        return new Rgb(AbstractC1494g1.m18499a(colorSpace).getName(), AbstractC1494g1.m18499a(colorSpace).getPrimaries(), AbstractC1494g1.m18499a(colorSpace).getWhitePoint().length == 3 ? new WhitePoint(AbstractC1494g1.m18499a(colorSpace).getWhitePoint()[0], AbstractC1494g1.m18499a(colorSpace).getWhitePoint()[1], AbstractC1494g1.m18499a(colorSpace).getWhitePoint()[2]) : new WhitePoint(AbstractC1494g1.m18499a(colorSpace).getWhitePoint()[0], AbstractC1494g1.m18499a(colorSpace).getWhitePoint()[1]), AbstractC1494g1.m18499a(colorSpace).getTransform(), new DoubleFunction() { // from class: androidx.compose.ui.graphics.o2
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d3) {
                return ColorSpaceVerificationHelper.m17872i(colorSpace, d3);
            }
        }, new DoubleFunction() { // from class: androidx.compose.ui.graphics.p2
            @Override // androidx.compose.p005ui.graphics.colorspace.DoubleFunction
            /* JADX INFO: renamed from: a */
            public final double mo18319a(double d3) {
                return ColorSpaceVerificationHelper.m17873j(colorSpace, d3);
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), transferParameters != null ? new TransferParameters(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null, AbstractC1494g1.m18499a(colorSpace).getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final double m17872i(ColorSpace colorSpace, double d3) {
        return AbstractC1494g1.m18499a(colorSpace).getOetf().applyAsDouble(d3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final double m17873j(ColorSpace colorSpace, double d3) {
        return AbstractC1494g1.m18499a(colorSpace).getEotf().applyAsDouble(d3);
    }
}
