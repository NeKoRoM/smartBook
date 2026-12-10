package kotlin.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0004\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0002\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\u0004\u001a'\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0003\u0010\u0006¨\u0006\r"}, m150671d2 = {"Lkotlin/UInt;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "(III)I", "Lkotlin/ULong;", "(JJJ)J", "start", TtmlNode.END, "", "step", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class UProgressionUtilKt {
    /* JADX INFO: renamed from: a */
    private static final int m151468a(int i3, int i4, int i5) {
        int iM151473a = AbstractC24809b.m151473a(i3, i5);
        int iM151473a2 = AbstractC24809b.m151473a(i4, i5);
        int iCompare = Integer.compare(iM151473a ^ Integer.MIN_VALUE, iM151473a2 ^ Integer.MIN_VALUE);
        int iM150729b = UInt.m150729b(iM151473a - iM151473a2);
        return iCompare >= 0 ? iM150729b : UInt.m150729b(iM150729b + i5);
    }

    /* JADX INFO: renamed from: b */
    private static final long m151469b(long j3, long j4, long j5) {
        long jM151474a = AbstractC24810c.m151474a(j3, j5);
        long jM151474a2 = AbstractC24810c.m151474a(j4, j5);
        int iCompare = Long.compare(jM151474a ^ Long.MIN_VALUE, jM151474a2 ^ Long.MIN_VALUE);
        long jM150752b = ULong.m150752b(jM151474a - jM151474a2);
        return iCompare >= 0 ? jM150752b : ULong.m150752b(jM150752b + j5);
    }

    /* JADX INFO: renamed from: c */
    public static final long m151470c(long j3, long j4, long j5) {
        if (j5 > 0) {
            return Long.compare(j3 ^ Long.MIN_VALUE, j4 ^ Long.MIN_VALUE) >= 0 ? j4 : ULong.m150752b(j4 - m151469b(j4, j3, ULong.m150752b(j5)));
        }
        if (j5 < 0) {
            return Long.compare(j3 ^ Long.MIN_VALUE, j4 ^ Long.MIN_VALUE) <= 0 ? j4 : ULong.m150752b(j4 + m151469b(j3, j4, ULong.m150752b(-j5)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: d */
    public static final int m151471d(int i3, int i4, int i5) {
        if (i5 > 0) {
            return Integer.compare(i3 ^ Integer.MIN_VALUE, i4 ^ Integer.MIN_VALUE) >= 0 ? i4 : UInt.m150729b(i4 - m151468a(i4, i3, UInt.m150729b(i5)));
        }
        if (i5 < 0) {
            return Integer.compare(i3 ^ Integer.MIN_VALUE, i4 ^ Integer.MIN_VALUE) <= 0 ? i4 : UInt.m150729b(i4 + m151468a(i3, i4, UInt.m150729b(-i5)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
