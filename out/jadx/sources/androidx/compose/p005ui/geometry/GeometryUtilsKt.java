package androidx.compose.p005ui.geometry;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", "", "digits", "", "a", "(FI)Ljava/lang/String;", "ui-geometry_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class GeometryUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final String m17436a(float f3, int i3) {
        if (Float.isNaN(f3)) {
            return "NaN";
        }
        if (Float.isInfinite(f3)) {
            return f3 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(i3, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f4 = f3 * fPow;
        int i4 = (int) f4;
        if (f4 - i4 >= 0.5f) {
            i4++;
        }
        float f5 = i4 / fPow;
        return iMax > 0 ? String.valueOf(f5) : String.valueOf((int) f5);
    }
}
