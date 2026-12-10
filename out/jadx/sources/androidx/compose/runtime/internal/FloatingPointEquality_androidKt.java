package androidx.compose.runtime.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)Z", "isNan", "", "a", "(D)Z", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FloatingPointEquality_androidKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m16523a(double d3) {
        return (Double.doubleToRawLongBits(d3) & Long.MAX_VALUE) > 9218868437227405312L;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m16524b(float f3) {
        return (Float.floatToRawIntBits(f3) & Integer.MAX_VALUE) > 2139095040;
    }
}
