package com.google.firebase.perf.transport;

import android.content.Context;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.PerfMetric;
import com.google.firebase.perf.p201v1.PerfSession;
import com.google.firebase.perf.p201v1.SessionVerbosity;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.perf.util.Rate;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.Utils;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes13.dex */
final class RateLimiter {

    /* JADX INFO: renamed from: a */
    private final ConfigResolver f91630a;

    /* JADX INFO: renamed from: b */
    private final double f91631b;

    /* JADX INFO: renamed from: c */
    private final double f91632c;

    /* JADX INFO: renamed from: d */
    private RateLimiterImpl f91633d;

    /* JADX INFO: renamed from: e */
    private RateLimiterImpl f91634e;

    /* JADX INFO: renamed from: f */
    private boolean f91635f;

    /* JADX INFO: loaded from: classes4.dex */
    static class RateLimiterImpl {

        /* JADX INFO: renamed from: k */
        private static final AndroidLogger f91636k = AndroidLogger.m85770e();

        /* JADX INFO: renamed from: l */
        private static final long f91637l = TimeUnit.SECONDS.toMicros(1);

        /* JADX INFO: renamed from: a */
        private final Clock f91638a;

        /* JADX INFO: renamed from: b */
        private final boolean f91639b;

        /* JADX INFO: renamed from: c */
        private Timer f91640c;

        /* JADX INFO: renamed from: d */
        private Rate f91641d;

        /* JADX INFO: renamed from: e */
        private long f91642e;

        /* JADX INFO: renamed from: f */
        private double f91643f;

        /* JADX INFO: renamed from: g */
        private Rate f91644g;

        /* JADX INFO: renamed from: h */
        private Rate f91645h;

        /* JADX INFO: renamed from: i */
        private long f91646i;

        /* JADX INFO: renamed from: j */
        private long f91647j;

        RateLimiterImpl(Rate rate, long j3, Clock clock, ConfigResolver configResolver, String str, boolean z2) {
            this.f91638a = clock;
            this.f91642e = j3;
            this.f91641d = rate;
            this.f91643f = j3;
            this.f91640c = clock.m86060a();
            m86023g(configResolver, str, z2);
            this.f91639b = z2;
        }

        /* JADX INFO: renamed from: c */
        private static long m86019c(ConfigResolver configResolver, String str) {
            return str == "Trace" ? configResolver.m85653E() : configResolver.m85665q();
        }

        /* JADX INFO: renamed from: d */
        private static long m86020d(ConfigResolver configResolver, String str) {
            return str == "Trace" ? configResolver.m85668t() : configResolver.m85668t();
        }

        /* JADX INFO: renamed from: e */
        private static long m86021e(ConfigResolver configResolver, String str) {
            return str == "Trace" ? configResolver.m85654F() : configResolver.m85666r();
        }

        /* JADX INFO: renamed from: f */
        private static long m86022f(ConfigResolver configResolver, String str) {
            return str == "Trace" ? configResolver.m85668t() : configResolver.m85668t();
        }

        /* JADX INFO: renamed from: g */
        private void m86023g(ConfigResolver configResolver, String str, boolean z2) {
            long jM86022f = m86022f(configResolver, str);
            long jM86021e = m86021e(configResolver, str);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Rate rate = new Rate(jM86021e, jM86022f, timeUnit);
            this.f91644g = rate;
            this.f91646i = jM86021e;
            if (z2) {
                f91636k.m85772b("Foreground %s logging rate:%f, burst capacity:%d", str, rate, Long.valueOf(jM86021e));
            }
            long jM86020d = m86020d(configResolver, str);
            long jM86019c = m86019c(configResolver, str);
            Rate rate2 = new Rate(jM86019c, jM86020d, timeUnit);
            this.f91645h = rate2;
            this.f91647j = jM86019c;
            if (z2) {
                f91636k.m85772b("Background %s logging rate:%f, capacity:%d", str, rate2, Long.valueOf(jM86019c));
            }
        }

        /* JADX INFO: renamed from: a */
        synchronized void m86024a(boolean z2) {
            try {
                this.f91641d = z2 ? this.f91644g : this.f91645h;
                this.f91642e = z2 ? this.f91646i : this.f91647j;
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        synchronized boolean m86025b(PerfMetric perfMetric) {
            try {
                Timer timerM86060a = this.f91638a.m86060a();
                double dM86088f = (this.f91640c.m86088f(timerM86060a) * this.f91641d.m86079a()) / f91637l;
                if (dM86088f > 0.0d) {
                    this.f91643f = Math.min(this.f91643f + dM86088f, this.f91642e);
                    this.f91640c = timerM86060a;
                }
                double d3 = this.f91643f;
                if (d3 >= 1.0d) {
                    this.f91643f = d3 - 1.0d;
                    return true;
                }
                if (this.f91639b) {
                    f91636k.m85779j("Exceeded log rate limit, dropping the log.");
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public RateLimiter(Context context, Rate rate, long j3) {
        this(rate, j3, new Clock(), m86009b(), m86009b(), ConfigResolver.m85639g());
        this.f91635f = Utils.m86096b(context);
    }

    RateLimiter(Rate rate, long j3, Clock clock, double d3, double d4, ConfigResolver configResolver) {
        this.f91633d = null;
        this.f91634e = null;
        boolean z2 = false;
        this.f91635f = false;
        Utils.m86095a(0.0d <= d3 && d3 < 1.0d, "Sampling bucket ID should be in range [0.0, 1.0).");
        if (0.0d <= d4 && d4 < 1.0d) {
            z2 = true;
        }
        Utils.m86095a(z2, "Fragment sampling bucket ID should be in range [0.0, 1.0).");
        this.f91631b = d3;
        this.f91632c = d4;
        this.f91630a = configResolver;
        this.f91633d = new RateLimiterImpl(rate, j3, clock, configResolver, "Trace", this.f91635f);
        this.f91634e = new RateLimiterImpl(rate, j3, clock, configResolver, AndroidInitializeBoldSDK.MSG_NETWORK, this.f91635f);
    }

    /* JADX INFO: renamed from: b */
    static double m86009b() {
        return new Random().nextDouble();
    }

    /* JADX INFO: renamed from: c */
    private boolean m86010c(List list) {
        return list.size() > 0 && ((PerfSession) list.get(0)).m86309m() > 0 && ((PerfSession) list.get(0)).m86308l(0) == SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS;
    }

    /* JADX INFO: renamed from: d */
    private boolean m86011d() {
        return this.f91632c < this.f91630a.m85660f();
    }

    /* JADX INFO: renamed from: e */
    private boolean m86012e() {
        return this.f91631b < this.f91630a.m85667s();
    }

    /* JADX INFO: renamed from: f */
    private boolean m86013f() {
        return this.f91631b < this.f91630a.m85655G();
    }

    /* JADX INFO: renamed from: a */
    void m86014a(boolean z2) {
        this.f91633d.m86024a(z2);
        this.f91634e.m86024a(z2);
    }

    /* JADX INFO: renamed from: g */
    boolean m86015g(PerfMetric perfMetric) {
        if (!m86018j(perfMetric)) {
            return false;
        }
        if (perfMetric.mo86292d()) {
            return !this.f91634e.m86025b(perfMetric);
        }
        if (perfMetric.mo86293e()) {
            return !this.f91633d.m86025b(perfMetric);
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    boolean m86016h(PerfMetric perfMetric) {
        if (perfMetric.mo86293e() && !m86013f() && !m86010c(perfMetric.mo86294f().m86344E())) {
            return false;
        }
        if (!m86017i(perfMetric) || m86011d() || m86010c(perfMetric.mo86294f().m86344E())) {
            return !perfMetric.mo86292d() || m86012e() || m86010c(perfMetric.mo86289a().m86236B());
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    protected boolean m86017i(PerfMetric perfMetric) {
        return perfMetric.mo86293e() && perfMetric.mo86294f().getName().startsWith("_st_") && perfMetric.mo86294f().m86347u("Hosting_activity");
    }

    /* JADX INFO: renamed from: j */
    boolean m86018j(PerfMetric perfMetric) {
        return (!perfMetric.mo86293e() || (!(perfMetric.mo86294f().getName().equals(Constants.TraceNames.FOREGROUND_TRACE_NAME.toString()) || perfMetric.mo86294f().getName().equals(Constants.TraceNames.BACKGROUND_TRACE_NAME.toString())) || perfMetric.mo86294f().m86348x() <= 0)) && !perfMetric.mo86291c();
    }
}
