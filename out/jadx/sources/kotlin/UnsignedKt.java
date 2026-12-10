package kotlin;

import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"", "v1", "v2", "a", "(II)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJ)I", "value", "", "c", "(J)D", "base", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JI)Ljava/lang/String;", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
public final class UnsignedKt {
    /* JADX INFO: renamed from: a */
    public static final int m150798a(int i3, int i4) {
        return Intrinsics.m151746l(i3 ^ Integer.MIN_VALUE, i4 ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public static final int m150799b(long j3, long j4) {
        return Intrinsics.m151747m(j3 ^ Long.MIN_VALUE, j4 ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static final double m150800c(long j3) {
        return ((j3 >>> 11) * ((double) C13781a.f101803n)) + (j3 & 2047);
    }

    /* JADX INFO: renamed from: d */
    public static final String m150801d(long j3, int i3) {
        if (j3 >= 0) {
            String string = Long.toString(j3, CharsKt.m157860a(i3));
            Intrinsics.m151743i(string, "toString(...)");
            return string;
        }
        long j4 = i3;
        long j5 = ((j3 >>> 1) / j4) << 1;
        long j6 = j3 - (j5 * j4);
        if (j6 >= j4) {
            j6 -= j4;
            j5++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j5, CharsKt.m157860a(i3));
        Intrinsics.m151743i(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j6, CharsKt.m157860a(i3));
        Intrinsics.m151743i(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }
}
