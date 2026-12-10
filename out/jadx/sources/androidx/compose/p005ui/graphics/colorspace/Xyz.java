package androidx.compose.p005ui.graphics.colorspace;

import androidx.compose.p005ui.graphics.ColorKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/Xyz;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", "component", "", "f", "(I)F", "e", "", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "colorSpace", "Landroidx/compose/ui/graphics/Color;", C13832nb.f102296q, "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Xyz extends ColorSpace {
    public Xyz(String str, int i3) {
        super(str, ColorModel.INSTANCE.m18255c(), i3, null);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: b */
    public float[] mo18257b(float[] v2) {
        float f3 = v2[0];
        if (f3 < -2.0f) {
            f3 = -2.0f;
        }
        if (f3 > 2.0f) {
            f3 = 2.0f;
        }
        v2[0] = f3;
        float f4 = v2[1];
        if (f4 < -2.0f) {
            f4 = -2.0f;
        }
        if (f4 > 2.0f) {
            f4 = 2.0f;
        }
        v2[1] = f4;
        float f5 = v2[2];
        float f6 = f5 >= -2.0f ? f5 : -2.0f;
        v2[2] = f6 <= 2.0f ? f6 : 2.0f;
        return v2;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: e */
    public float mo18260e(int component) {
        return 2.0f;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: f */
    public float mo18261f(int component) {
        return -2.0f;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: j */
    public long mo18265j(float v2, float v3, float v4) {
        if (v2 < -2.0f) {
            v2 = -2.0f;
        }
        if (v2 > 2.0f) {
            v2 = 2.0f;
        }
        if (v3 < -2.0f) {
            v3 = -2.0f;
        }
        return (((long) Float.floatToRawIntBits(v2)) << 32) | (((long) Float.floatToRawIntBits(v3 <= 2.0f ? v3 : 2.0f)) & 4294967295L);
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: l */
    public float[] mo18267l(float[] v2) {
        float f3 = v2[0];
        if (f3 < -2.0f) {
            f3 = -2.0f;
        }
        if (f3 > 2.0f) {
            f3 = 2.0f;
        }
        v2[0] = f3;
        float f4 = v2[1];
        if (f4 < -2.0f) {
            f4 = -2.0f;
        }
        if (f4 > 2.0f) {
            f4 = 2.0f;
        }
        v2[1] = f4;
        float f5 = v2[2];
        float f6 = f5 >= -2.0f ? f5 : -2.0f;
        v2[2] = f6 <= 2.0f ? f6 : 2.0f;
        return v2;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: m */
    public float mo18268m(float v2, float v3, float v4) {
        if (v4 < -2.0f) {
            v4 = -2.0f;
        }
        if (v4 > 2.0f) {
            return 2.0f;
        }
        return v4;
    }

    @Override // androidx.compose.p005ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: n */
    public long mo18269n(float x2, float y2, float z2, float a3, ColorSpace colorSpace) {
        if (x2 < -2.0f) {
            x2 = -2.0f;
        }
        if (x2 > 2.0f) {
            x2 = 2.0f;
        }
        if (y2 < -2.0f) {
            y2 = -2.0f;
        }
        if (y2 > 2.0f) {
            y2 = 2.0f;
        }
        if (z2 < -2.0f) {
            z2 = -2.0f;
        }
        return ColorKt.m17847a(x2, y2, z2 <= 2.0f ? z2 : 2.0f, a3, colorSpace);
    }
}
