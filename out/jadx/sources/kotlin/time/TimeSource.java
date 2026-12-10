package kotlin.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes9.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, m150671d2 = {"Lkotlin/time/TimeSource;", "", "Companion", "Monotonic", "WithComparableMarks", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@WasExperimental
public interface TimeSource {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lkotlin/time/TimeSource$Companion;", "", "()V", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f180623a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b!¨\u0006\u000b"}, m150671d2 = {"Lkotlin/time/TimeSource$Monotonic;", "Lkotlin/time/TimeSource$WithComparableMarks;", "<init>", "()V", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "a", "()J", "", "toString", "()Ljava/lang/String;", "ValueTimeMark", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Monotonic implements WithComparableMarks {

        /* JADX INFO: renamed from: a */
        public static final Monotonic f180624a = new Monotonic();

        /* JADX INFO: loaded from: classes14.dex */
        @SinceKotlin
        @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006J\u001b\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0001H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003\u0082\u0002\u0004\n\u0002\b!¨\u0006\u001a"}, m150671d2 = {"Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "Lkotlin/time/ComparableTimeMark;", "", "Lkotlin/time/ValueTimeMarkReading;", "reading", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)J", "Lkotlin/time/Duration;", "e", "other", "j", "(JLkotlin/time/ComparableTimeMark;)J", "i", "(JJ)J", "", CampaignEx.JSON_KEY_AD_K, "(J)Ljava/lang/String;", "", "h", "(J)I", "", "", "g", "(JLjava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        @JvmInline
        @WasExperimental
        public static final class ValueTimeMark implements ComparableTimeMark {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final long reading;

            private /* synthetic */ ValueTimeMark(long j3) {
                this.reading = j3;
            }

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ ValueTimeMark m158199b(long j3) {
                return new ValueTimeMark(j3);
            }

            /* JADX INFO: renamed from: d */
            public static long m158200d(long j3) {
                return j3;
            }

            /* JADX INFO: renamed from: e */
            public static long m158201e(long j3) {
                return MonotonicTimeSource.f180620a.m158196b(j3);
            }

            /* JADX INFO: renamed from: g */
            public static boolean m158202g(long j3, Object obj) {
                return (obj instanceof ValueTimeMark) && j3 == ((ValueTimeMark) obj).getReading();
            }

            /* JADX INFO: renamed from: h */
            public static int m158203h(long j3) {
                return AbstractC3742q.m42684a(j3);
            }

            /* JADX INFO: renamed from: i */
            public static final long m158204i(long j3, long j4) {
                return MonotonicTimeSource.f180620a.m158195a(j3, j4);
            }

            /* JADX INFO: renamed from: j */
            public static long m158205j(long j3, ComparableTimeMark other) {
                Intrinsics.m151744j(other, "other");
                if (other instanceof ValueTimeMark) {
                    return m158204i(j3, ((ValueTimeMark) other).getReading());
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) m158206k(j3)) + " and " + other);
            }

            /* JADX INFO: renamed from: k */
            public static String m158206k(long j3) {
                return "ValueTimeMark(reading=" + j3 + ')';
            }

            @Override // kotlin.time.TimeMark
            /* JADX INFO: renamed from: a */
            public long mo158105a() {
                return m158201e(this.reading);
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public int compareTo(ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.m158115a(this, comparableTimeMark);
            }

            public boolean equals(Object obj) {
                return m158202g(this.reading, obj);
            }

            @Override // kotlin.time.ComparableTimeMark
            /* JADX INFO: renamed from: f */
            public long mo158107f(ComparableTimeMark other) {
                Intrinsics.m151744j(other, "other");
                return m158205j(this.reading, other);
            }

            public int hashCode() {
                return m158203h(this.reading);
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final /* synthetic */ long getReading() {
                return this.reading;
            }

            public String toString() {
                return m158206k(this.reading);
            }
        }

        private Monotonic() {
        }

        /* JADX INFO: renamed from: a */
        public long m158198a() {
            return MonotonicTimeSource.f180620a.m158197c();
        }

        public String toString() {
            return MonotonicTimeSource.f180620a.toString();
        }
    }

    @SinceKotlin
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/TimeSource;", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @WasExperimental
    public interface WithComparableMarks extends TimeSource {
    }
}
