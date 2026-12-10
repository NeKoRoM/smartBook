package androidx.compose.p005ui.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u001a%\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"", "start", "stop", "fraction", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFF)F", "", "c", "(IIF)I", "x", "a", "(F)F", "ui-util_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MathHelpersKt {
    /* JADX INFO: renamed from: a */
    public static final float m23730a(float f3) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f3)) & 8589934591L) / ((long) 3))) + 709952852);
        float f4 = fIntBitsToFloat - ((fIntBitsToFloat - (f3 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f4 - ((f4 - (f3 / (f4 * f4))) * 0.33333334f);
    }

    /* JADX INFO: renamed from: b */
    public static final float m23731b(float f3, float f4, float f5) {
        return ((1 - f5) * f3) + (f5 * f4);
    }

    /* JADX INFO: renamed from: c */
    public static final int m23732c(int i3, int i4, float f3) {
        return i3 + ((int) Math.round(((double) (i4 - i3)) * ((double) f3)));
    }
}
