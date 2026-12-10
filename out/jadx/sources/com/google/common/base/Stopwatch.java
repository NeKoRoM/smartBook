package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Stopwatch {

    /* JADX INFO: renamed from: a */
    private final Ticker f86106a = Ticker.m79389b();

    /* JADX INFO: renamed from: b */
    private boolean f86107b;

    /* JADX INFO: renamed from: c */
    private long f86108c;

    /* JADX INFO: renamed from: d */
    private long f86109d;

    /* JADX INFO: renamed from: com.google.common.base.Stopwatch$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C110331 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f86110a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f86110a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86110a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86110a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86110a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86110a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86110a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86110a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    Stopwatch() {
    }

    /* JADX INFO: renamed from: a */
    private static String m79356a(TimeUnit timeUnit) {
        switch (C110331.f86110a[timeUnit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "min";
            case 6:
                return "h";
            case 7:
                return DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: b */
    private static TimeUnit m79357b(long j3) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(j3, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(j3, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(j3, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(j3, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(j3, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(j3, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    /* JADX INFO: renamed from: c */
    public static Stopwatch m79358c() {
        return new Stopwatch().m79363h();
    }

    /* JADX INFO: renamed from: d */
    public static Stopwatch m79359d() {
        return new Stopwatch();
    }

    /* JADX INFO: renamed from: f */
    private long m79360f() {
        return this.f86107b ? (this.f86106a.mo79390a() - this.f86109d) + this.f86108c : this.f86108c;
    }

    /* JADX INFO: renamed from: e */
    public long m79361e(TimeUnit timeUnit) {
        return timeUnit.convert(m79360f(), TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: g */
    public boolean m79362g() {
        return this.f86107b;
    }

    /* JADX INFO: renamed from: h */
    public Stopwatch m79363h() {
        Preconditions.m79310x(!this.f86107b, "This stopwatch is already running.");
        this.f86107b = true;
        this.f86109d = this.f86106a.mo79390a();
        return this;
    }

    /* JADX INFO: renamed from: i */
    public Stopwatch m79364i() {
        long jMo79390a = this.f86106a.mo79390a();
        Preconditions.m79310x(this.f86107b, "This stopwatch is already stopped.");
        this.f86107b = false;
        this.f86108c += jMo79390a - this.f86109d;
        return this;
    }

    public String toString() {
        long jM79360f = m79360f();
        TimeUnit timeUnitM79357b = m79357b(jM79360f);
        String strM79281c = Platform.m79281c(jM79360f / TimeUnit.NANOSECONDS.convert(1L, timeUnitM79357b));
        String strM79356a = m79356a(timeUnitM79357b);
        StringBuilder sb = new StringBuilder(String.valueOf(strM79281c).length() + 1 + String.valueOf(strM79356a).length());
        sb.append(strM79281c);
        sb.append(" ");
        sb.append(strM79356a);
        return sb.toString();
    }
}
