package androidx.compose.p005ui.geometry;

import androidx.compose.p005ui.util.MathHelpersKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\"\u001e\u0010\u0010\u001a\u00020\u000b*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\"\u001e\u0010\u0013\u001a\u00020\u000b*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\r\"\u001e\u0010\u0016\u001a\u00020\u000b*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m150671d2 = {"", "x", "y", "Landroidx/compose/ui/geometry/Offset;", "a", "(FF)J", "start", "stop", "fraction", "e", "(JJF)J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)Z", "isFinite-k-4lQ0M$annotations", "(J)V", "isFinite", "c", "isSpecified-k-4lQ0M$annotations", "isSpecified", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "isUnspecified-k-4lQ0M$annotations", "isUnspecified", "ui-geometry_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OffsetKt {
    /* JADX INFO: renamed from: a */
    public static final long m17475a(float f3, float f4) {
        return Offset.m17454e((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m17476b(long j3) {
        long j4 = (j3 & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j4) & (j4 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m17477c(long j3) {
        return (j3 & 9223372034707292159L) != 9205357640488583168L;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m17478d(long j3) {
        return (j3 & 9223372034707292159L) == 9205357640488583168L;
    }

    /* JADX INFO: renamed from: e */
    public static final long m17479e(long j3, long j4, float f3) {
        float fM23731b = MathHelpersKt.m23731b(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j4 >> 32)), f3);
        float fM23731b2 = MathHelpersKt.m23731b(Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j4 & 4294967295L)), f3);
        return Offset.m17454e((((long) Float.floatToRawIntBits(fM23731b)) << 32) | (((long) Float.floatToRawIntBits(fM23731b2)) & 4294967295L));
    }
}
