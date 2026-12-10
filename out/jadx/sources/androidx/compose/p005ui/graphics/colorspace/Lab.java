package androidx.compose.p005ui.graphics.colorspace;

import androidx.compose.p005ui.graphics.ColorKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/Lab;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", "component", "", "f", "(I)F", "e", "", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "colorSpace", "Landroidx/compose/ui/graphics/Color;", C13832nb.f102296q, "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Lab extends ColorSpace {
    public Lab(String str, int i3) {
        super(str, ColorModel.INSTANCE.m18253a(), i3, null);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: b */
    public float[] mo18257b(float[] v2) {
        float f3 = v2[0];
        Illuminant illuminant = Illuminant.f26796a;
        float f4 = f3 / illuminant.m18322c()[0];
        float f5 = v2[1] / illuminant.m18322c()[1];
        float f6 = v2[2] / illuminant.m18322c()[2];
        float fCbrt = f4 > 0.008856452f ? (float) Math.cbrt(f4) : (f4 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f5 > 0.008856452f ? (float) Math.cbrt(f5) : (f5 * 7.787037f) + 0.13793103f;
        float fCbrt3 = f6 > 0.008856452f ? (float) Math.cbrt(f6) : 0.13793103f + (f6 * 7.787037f);
        float f7 = (116.0f * fCbrt2) - 16.0f;
        float f8 = (fCbrt - fCbrt2) * 500.0f;
        float f9 = (fCbrt2 - fCbrt3) * 200.0f;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        if (f7 > 100.0f) {
            f7 = 100.0f;
        }
        v2[0] = f7;
        if (f8 < -128.0f) {
            f8 = -128.0f;
        }
        if (f8 > 128.0f) {
            f8 = 128.0f;
        }
        v2[1] = f8;
        if (f9 < -128.0f) {
            f9 = -128.0f;
        }
        v2[2] = f9 <= 128.0f ? f9 : 128.0f;
        return v2;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: e */
    public float mo18260e(int component) {
        return component == 0 ? 100.0f : 128.0f;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: f */
    public float mo18261f(int component) {
        return component == 0 ? 0.0f : -128.0f;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: j */
    public long mo18265j(float v2, float v3, float v4) {
        if (v2 < 0.0f) {
            v2 = 0.0f;
        }
        if (v2 > 100.0f) {
            v2 = 100.0f;
        }
        if (v3 < -128.0f) {
            v3 = -128.0f;
        }
        if (v3 > 128.0f) {
            v3 = 128.0f;
        }
        float f3 = (v2 + 16.0f) / 116.0f;
        float f4 = (v3 * 0.002f) + f3;
        float f5 = f4 > 0.20689656f ? f4 * f4 * f4 : (f4 - 0.13793103f) * 0.12841855f;
        float f6 = f3 > 0.20689656f ? f3 * f3 * f3 : (f3 - 0.13793103f) * 0.12841855f;
        Illuminant illuminant = Illuminant.f26796a;
        float f7 = f5 * illuminant.m18322c()[0];
        return (((long) Float.floatToRawIntBits(f6 * illuminant.m18322c()[1])) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: l */
    public float[] mo18267l(float[] v2) {
        float f3 = v2[0];
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 100.0f) {
            f3 = 100.0f;
        }
        v2[0] = f3;
        float f4 = v2[1];
        if (f4 < -128.0f) {
            f4 = -128.0f;
        }
        if (f4 > 128.0f) {
            f4 = 128.0f;
        }
        v2[1] = f4;
        float f5 = v2[2];
        float f6 = f5 >= -128.0f ? f5 : -128.0f;
        float f7 = f6 <= 128.0f ? f6 : 128.0f;
        v2[2] = f7;
        float f8 = (f3 + 16.0f) / 116.0f;
        float f9 = (f4 * 0.002f) + f8;
        float f10 = f8 - (f7 * 0.005f);
        float f11 = f9 > 0.20689656f ? f9 * f9 * f9 : (f9 - 0.13793103f) * 0.12841855f;
        float f12 = f8 > 0.20689656f ? f8 * f8 * f8 : (f8 - 0.13793103f) * 0.12841855f;
        float f13 = f10 > 0.20689656f ? f10 * f10 * f10 : (f10 - 0.13793103f) * 0.12841855f;
        Illuminant illuminant = Illuminant.f26796a;
        v2[0] = f11 * illuminant.m18322c()[0];
        v2[1] = f12 * illuminant.m18322c()[1];
        v2[2] = f13 * illuminant.m18322c()[2];
        return v2;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: m */
    public float mo18268m(float v2, float v3, float v4) {
        if (v2 < 0.0f) {
            v2 = 0.0f;
        }
        if (v2 > 100.0f) {
            v2 = 100.0f;
        }
        if (v4 < -128.0f) {
            v4 = -128.0f;
        }
        if (v4 > 128.0f) {
            v4 = 128.0f;
        }
        float f3 = ((v2 + 16.0f) / 116.0f) - (v4 * 0.005f);
        return (f3 > 0.20689656f ? f3 * f3 * f3 : 0.12841855f * (f3 - 0.13793103f)) * Illuminant.f26796a.m18322c()[2];
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: n */
    public long mo18269n(float x2, float y2, float z2, float a3, ColorSpace colorSpace) {
        Illuminant illuminant = Illuminant.f26796a;
        float f3 = x2 / illuminant.m18322c()[0];
        float f4 = y2 / illuminant.m18322c()[1];
        float f5 = z2 / illuminant.m18322c()[2];
        float fCbrt = f3 > 0.008856452f ? (float) Math.cbrt(f3) : (f3 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f4 > 0.008856452f ? (float) Math.cbrt(f4) : (f4 * 7.787037f) + 0.13793103f;
        float f6 = (116.0f * fCbrt2) - 16.0f;
        float f7 = (fCbrt - fCbrt2) * 500.0f;
        float fCbrt3 = (fCbrt2 - (f5 > 0.008856452f ? (float) Math.cbrt(f5) : (f5 * 7.787037f) + 0.13793103f)) * 200.0f;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 > 100.0f) {
            f6 = 100.0f;
        }
        if (f7 < -128.0f) {
            f7 = -128.0f;
        }
        if (f7 > 128.0f) {
            f7 = 128.0f;
        }
        if (fCbrt3 < -128.0f) {
            fCbrt3 = -128.0f;
        }
        return ColorKt.m17847a(f6, f7, fCbrt3 <= 128.0f ? fCbrt3 : 128.0f, a3, colorSpace);
    }
}
