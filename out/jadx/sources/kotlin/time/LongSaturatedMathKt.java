package kotlin.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\n\u001a'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, m150671d2 = {"", "value", "Lkotlin/time/Duration;", "a", "(J)J", "valueNs", "origin", "Lkotlin/time/DurationUnit;", "unit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJLkotlin/time/DurationUnit;)J", "origin1", "origin2", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "value1", "value2", "c", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LongSaturatedMathKt {
    /* JADX INFO: renamed from: a */
    private static final long m158190a(long j3) {
        Duration.Companion companion = Duration.INSTANCE;
        return j3 < 0 ? companion.m158157b() : companion.m158156a();
    }

    /* JADX INFO: renamed from: b */
    public static final long m158191b(long j3, long j4, DurationUnit unit) {
        Intrinsics.m151744j(unit, "unit");
        return (1 | (j4 - 1)) == Long.MAX_VALUE ? Duration.m158131S(m158190a(j4)) : m158192c(j3, j4, unit);
    }

    /* JADX INFO: renamed from: c */
    private static final long m158192c(long j3, long j4, DurationUnit durationUnit) {
        long j5 = j3 - j4;
        if (((j5 ^ j3) & (~(j5 ^ j4))) >= 0) {
            return DurationKt.m158180t(j5, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return Duration.m158131S(m158190a(j5));
        }
        long jM158184b = DurationUnitKt__DurationUnitJvmKt.m158184b(1L, durationUnit2, durationUnit);
        long j6 = (j3 / jM158184b) - (j4 / jM158184b);
        long j7 = (j3 % jM158184b) - (j4 % jM158184b);
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m158125L(DurationKt.m158180t(j6, durationUnit2), DurationKt.m158180t(j7, durationUnit));
    }

    /* JADX INFO: renamed from: d */
    public static final long m158193d(long j3, long j4, DurationUnit unit) {
        Intrinsics.m151744j(unit, "unit");
        if (((j4 - 1) | 1) == Long.MAX_VALUE) {
            return j3 == j4 ? Duration.INSTANCE.m158158c() : Duration.m158131S(m158190a(j4));
        }
        return (1 | (j3 - 1)) == Long.MAX_VALUE ? m158190a(j3) : m158192c(j3, j4, unit);
    }
}
