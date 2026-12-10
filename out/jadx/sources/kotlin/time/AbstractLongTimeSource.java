package kotlin.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001:\u0001\u000fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H$¢\u0006\u0004\b\u0005\u0010\u0004R\u001a\u0010\u000b\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u0004¨\u0006\u0010"}, m150671d2 = {"Lkotlin/time/AbstractLongTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "e", "Lkotlin/time/DurationUnit;", "a", "Lkotlin/time/DurationUnit;", "c", "()Lkotlin/time/DurationUnit;", "unit", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "zero", "LongTimeMark", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@WasExperimental
public abstract class AbstractLongTimeSource implements TimeSource.WithComparableMarks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DurationUnit unit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy zero;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0001H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014\u0082\u0002\u0004\n\u0002\b!¨\u0006\u001c"}, m150671d2 = {"Lkotlin/time/AbstractLongTimeSource$LongTimeMark;", "Lkotlin/time/ComparableTimeMark;", "Lkotlin/time/Duration;", "a", "()J", "other", "f", "(Lkotlin/time/ComparableTimeMark;)J", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "startedAt", "Lkotlin/time/AbstractLongTimeSource;", "c", "Lkotlin/time/AbstractLongTimeSource;", "timeSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "offset", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    private static final class LongTimeMark implements ComparableTimeMark {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long startedAt;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final AbstractLongTimeSource timeSource;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final long offset;

        @Override // kotlin.time.TimeMark
        /* JADX INFO: renamed from: a */
        public long mo158105a() {
            return Duration.m158124I(LongSaturatedMathKt.m158193d(this.timeSource.m158109b(), this.startedAt, this.timeSource.getUnit()), this.offset);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(ComparableTimeMark comparableTimeMark) {
            return ComparableTimeMark.DefaultImpls.m158115a(this, comparableTimeMark);
        }

        public boolean equals(Object other) {
            return (other instanceof LongTimeMark) && Intrinsics.m151739e(this.timeSource, ((LongTimeMark) other).timeSource) && Duration.m158141l(mo158107f((ComparableTimeMark) other), Duration.INSTANCE.m158158c());
        }

        @Override // kotlin.time.ComparableTimeMark
        /* JADX INFO: renamed from: f */
        public long mo158107f(ComparableTimeMark other) {
            Intrinsics.m151744j(other, "other");
            if (other instanceof LongTimeMark) {
                LongTimeMark longTimeMark = (LongTimeMark) other;
                if (Intrinsics.m151739e(this.timeSource, longTimeMark.timeSource)) {
                    return Duration.m158125L(LongSaturatedMathKt.m158193d(this.startedAt, longTimeMark.startedAt, this.timeSource.getUnit()), Duration.m158124I(this.offset, longTimeMark.offset));
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
        }

        public int hashCode() {
            return (Duration.m158117B(this.offset) * 37) + AbstractC3742q.m42684a(this.startedAt);
        }

        public String toString() {
            return "LongTimeMark(" + this.startedAt + DurationUnitKt__DurationUnitKt.m158189g(this.timeSource.getUnit()) + " + " + ((Object) Duration.m158130R(this.offset)) + ", " + this.timeSource + ')';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final long m158109b() {
        return mo158112e() - m158110d();
    }

    /* JADX INFO: renamed from: d */
    private final long m158110d() {
        return ((Number) this.zero.getValue()).longValue();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    protected final DurationUnit getUnit() {
        return this.unit;
    }

    /* JADX INFO: renamed from: e */
    protected abstract long mo158112e();
}
