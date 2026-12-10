package kotlin.random;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"", "seed", "Lkotlin/random/Random;", "a", "(J)Lkotlin/random/Random;", "", "value", "e", "(I)I", "bitCount", "f", "(II)I", "from", "until", "", "c", "(II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JJ)V", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RandomKt {
    /* JADX INFO: renamed from: a */
    public static final Random m151851a(long j3) {
        return new XorWowRandom((int) j3, (int) (j3 >> 32));
    }

    /* JADX INFO: renamed from: b */
    public static final String m151852b(Object from, Object until) {
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    /* JADX INFO: renamed from: c */
    public static final void m151853c(int i3, int i4) {
        if (i4 <= i3) {
            throw new IllegalArgumentException(m151852b(Integer.valueOf(i3), Integer.valueOf(i4)).toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m151854d(long j3, long j4) {
        if (j4 <= j3) {
            throw new IllegalArgumentException(m151852b(Long.valueOf(j3), Long.valueOf(j4)).toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m151855e(int i3) {
        return 31 - Integer.numberOfLeadingZeros(i3);
    }

    /* JADX INFO: renamed from: f */
    public static final int m151856f(int i3, int i4) {
        return (i3 >>> (32 - i4)) & ((-i4) >> 31);
    }
}
