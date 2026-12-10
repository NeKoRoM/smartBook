package kotlin.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes9.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0006J\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0016"}, m150671d2 = {"Lkotlin/time/MonotonicTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", "", "toString", "()Ljava/lang/String;", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "c", "timeMark", "Lkotlin/time/Duration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "one", "another", "a", "(JJ)J", "J", "zero", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class MonotonicTimeSource implements TimeSource.WithComparableMarks {

    /* JADX INFO: renamed from: a */
    public static final MonotonicTimeSource f180620a = new MonotonicTimeSource();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final long zero = System.nanoTime();

    private MonotonicTimeSource() {
    }

    /* JADX INFO: renamed from: d */
    private final long m158194d() {
        return System.nanoTime() - zero;
    }

    /* JADX INFO: renamed from: a */
    public final long m158195a(long one, long another) {
        return LongSaturatedMathKt.m158193d(one, another, DurationUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: b */
    public final long m158196b(long timeMark) {
        return LongSaturatedMathKt.m158191b(m158194d(), timeMark, DurationUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: c */
    public long m158197c() {
        return TimeSource.Monotonic.ValueTimeMark.m158200d(m158194d());
    }

    public String toString() {
        return "TimeSource(System.nanoTime())";
    }
}
