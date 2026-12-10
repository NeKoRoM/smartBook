package androidx.compose.p005ui.graphics.colorspace;

import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.util.MathHelpersKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/Oklab;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", "component", "", "f", "(I)F", "e", "", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "colorSpace", "Landroidx/compose/ui/graphics/Color;", C13832nb.f102296q, "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Oklab extends ColorSpace {

    /* JADX INFO: renamed from: f */
    private static final float[] f26809f;

    /* JADX INFO: renamed from: g */
    private static final float[] f26810g;

    /* JADX INFO: renamed from: h */
    private static final float[] f26811h;

    /* JADX INFO: renamed from: i */
    private static final float[] f26812i;

    static {
        float[] transform = Adaptation.INSTANCE.m18242a().getTransform();
        Illuminant illuminant = Illuminant.f26796a;
        float[] fArrM18281l = ColorSpaceKt.m18281l(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, ColorSpaceKt.m18274e(transform, illuminant.m18321b().m18391c(), illuminant.m18324e().m18391c()));
        f26809f = fArrM18281l;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f26810g = fArr;
        f26811h = ColorSpaceKt.m18280k(fArrM18281l);
        f26812i = ColorSpaceKt.m18280k(fArr);
    }

    public Oklab(String str, int i3) {
        super(str, ColorModel.INSTANCE.m18253a(), i3, null);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: b */
    public float[] mo18257b(float[] v2) {
        ColorSpaceKt.m18283n(f26809f, v2);
        v2[0] = MathHelpersKt.m23730a(v2[0]);
        v2[1] = MathHelpersKt.m23730a(v2[1]);
        v2[2] = MathHelpersKt.m23730a(v2[2]);
        ColorSpaceKt.m18283n(f26810g, v2);
        return v2;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: e */
    public float mo18260e(int component) {
        return component == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: f */
    public float mo18261f(int component) {
        return component == 0 ? 0.0f : -0.5f;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: j */
    public long mo18265j(float v2, float v3, float v4) {
        if (v2 < 0.0f) {
            v2 = 0.0f;
        }
        if (v2 > 1.0f) {
            v2 = 1.0f;
        }
        if (v3 < -0.5f) {
            v3 = -0.5f;
        }
        if (v3 > 0.5f) {
            v3 = 0.5f;
        }
        if (v4 < -0.5f) {
            v4 = -0.5f;
        }
        float f3 = v4 <= 0.5f ? v4 : 0.5f;
        float[] fArr = f26812i;
        float f4 = (fArr[0] * v2) + (fArr[3] * v3) + (fArr[6] * f3);
        float f5 = (fArr[1] * v2) + (fArr[4] * v3) + (fArr[7] * f3);
        float f6 = (fArr[2] * v2) + (fArr[5] * v3) + (fArr[8] * f3);
        float f7 = f4 * f4 * f4;
        float f8 = f5 * f5 * f5;
        float f9 = f6 * f6 * f6;
        float[] fArr2 = f26811h;
        return (((long) Float.floatToRawIntBits(((fArr2[0] * f7) + (fArr2[3] * f8)) + (fArr2[6] * f9))) << 32) | (((long) Float.floatToRawIntBits((fArr2[1] * f7) + (fArr2[4] * f8) + (fArr2[7] * f9))) & 4294967295L);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: l */
    public float[] mo18267l(float[] v2) {
        float f3 = v2[0];
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        v2[0] = f3;
        float f4 = v2[1];
        if (f4 < -0.5f) {
            f4 = -0.5f;
        }
        if (f4 > 0.5f) {
            f4 = 0.5f;
        }
        v2[1] = f4;
        float f5 = v2[2];
        float f6 = f5 >= -0.5f ? f5 : -0.5f;
        v2[2] = f6 <= 0.5f ? f6 : 0.5f;
        ColorSpaceKt.m18283n(f26812i, v2);
        float f7 = v2[0];
        v2[0] = f7 * f7 * f7;
        float f8 = v2[1];
        v2[1] = f8 * f8 * f8;
        float f9 = v2[2];
        v2[2] = f9 * f9 * f9;
        ColorSpaceKt.m18283n(f26811h, v2);
        return v2;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: m */
    public float mo18268m(float v2, float v3, float v4) {
        if (v2 < 0.0f) {
            v2 = 0.0f;
        }
        if (v2 > 1.0f) {
            v2 = 1.0f;
        }
        if (v3 < -0.5f) {
            v3 = -0.5f;
        }
        if (v3 > 0.5f) {
            v3 = 0.5f;
        }
        if (v4 < -0.5f) {
            v4 = -0.5f;
        }
        float f3 = v4 <= 0.5f ? v4 : 0.5f;
        float[] fArr = f26812i;
        float f4 = (fArr[0] * v2) + (fArr[3] * v3) + (fArr[6] * f3);
        float f5 = (fArr[1] * v2) + (fArr[4] * v3) + (fArr[7] * f3);
        float f6 = (fArr[2] * v2) + (fArr[5] * v3) + (fArr[8] * f3);
        float f7 = f4 * f4 * f4;
        float f8 = f5 * f5 * f5;
        float[] fArr2 = f26811h;
        return (fArr2[2] * f7) + (fArr2[5] * f8) + (fArr2[8] * f6 * f6 * f6);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: n */
    public long mo18269n(float x2, float y2, float z2, float a3, ColorSpace colorSpace) {
        float[] fArr = f26809f;
        float f3 = (fArr[0] * x2) + (fArr[3] * y2) + (fArr[6] * z2);
        float f4 = (fArr[1] * x2) + (fArr[4] * y2) + (fArr[7] * z2);
        float f5 = (fArr[2] * x2) + (fArr[5] * y2) + (fArr[8] * z2);
        float fM23730a = MathHelpersKt.m23730a(f3);
        float fM23730a2 = MathHelpersKt.m23730a(f4);
        float fM23730a3 = MathHelpersKt.m23730a(f5);
        float[] fArr2 = f26810g;
        return ColorKt.m17847a((fArr2[0] * fM23730a) + (fArr2[3] * fM23730a2) + (fArr2[6] * fM23730a3), (fArr2[1] * fM23730a) + (fArr2[4] * fM23730a2) + (fArr2[7] * fM23730a3), (fArr2[2] * fM23730a) + (fArr2[5] * fM23730a2) + (fArr2[8] * fM23730a3), a3, colorSpace);
    }
}
