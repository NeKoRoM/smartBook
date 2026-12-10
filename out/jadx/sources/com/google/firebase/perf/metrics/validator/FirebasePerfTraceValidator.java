package com.google.firebase.perf.metrics.validator;

import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.TraceMetric;
import com.google.firebase.perf.util.Constants;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class FirebasePerfTraceValidator extends PerfMetricValidator {

    /* JADX INFO: renamed from: b */
    private static final AndroidLogger f91555b = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final TraceMetric f91556a;

    FirebasePerfTraceValidator(TraceMetric traceMetric) {
        this.f91556a = traceMetric;
    }

    /* JADX INFO: renamed from: g */
    private boolean m85874g(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            try {
                PerfMetricValidator.m85887d((String) entry.getKey(), (String) entry.getValue());
            } catch (IllegalArgumentException e3) {
                f91555b.m85779j(e3.getLocalizedMessage());
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private boolean m85875h(TraceMetric traceMetric) {
        return m85876i(traceMetric, 0);
    }

    /* JADX INFO: renamed from: i */
    private boolean m85876i(TraceMetric traceMetric, int i3) {
        if (traceMetric == null) {
            return false;
        }
        if (i3 > 1) {
            f91555b.m85779j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry entry : traceMetric.m86349y().entrySet()) {
            if (!m85879l((String) entry.getKey())) {
                f91555b.m85779j("invalid CounterId:" + ((String) entry.getKey()));
                return false;
            }
            if (!m85880m((Long) entry.getValue())) {
                f91555b.m85779j("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        Iterator it = traceMetric.m86345F().iterator();
        while (it.hasNext()) {
            if (!m85876i((TraceMetric) it.next(), i3 + 1)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m85877j(TraceMetric traceMetric) {
        if (traceMetric.m86348x() > 0) {
            return true;
        }
        Iterator it = traceMetric.m86345F().iterator();
        while (it.hasNext()) {
            if (((TraceMetric) it.next()).m86348x() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private boolean m85878k(TraceMetric traceMetric) {
        return traceMetric.getName().startsWith("_st_");
    }

    /* JADX INFO: renamed from: l */
    private boolean m85879l(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            f91555b.m85779j("counterId is empty");
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        f91555b.m85779j("counterId exceeded max length 100");
        return false;
    }

    /* JADX INFO: renamed from: m */
    private boolean m85880m(Long l2) {
        return l2 != null;
    }

    /* JADX INFO: renamed from: n */
    private boolean m85881n(TraceMetric traceMetric) {
        Long l2 = (Long) traceMetric.m86349y().get(Constants.CounterNames.FRAMES_TOTAL.toString());
        return l2 != null && l2.compareTo((Long) 0L) > 0;
    }

    /* JADX INFO: renamed from: o */
    private boolean m85882o(TraceMetric traceMetric, int i3) {
        if (traceMetric == null) {
            f91555b.m85779j("TraceMetric is null");
            return false;
        }
        if (i3 > 1) {
            f91555b.m85779j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        if (!m85884q(traceMetric.getName())) {
            f91555b.m85779j("invalid TraceId:" + traceMetric.getName());
            return false;
        }
        if (!m85883p(traceMetric)) {
            f91555b.m85779j("invalid TraceDuration:" + traceMetric.m86343B());
            return false;
        }
        if (!traceMetric.m86346G()) {
            f91555b.m85779j("clientStartTimeUs is null.");
            return false;
        }
        if (!m85878k(traceMetric) || m85881n(traceMetric)) {
            Iterator it = traceMetric.m86345F().iterator();
            while (it.hasNext()) {
                if (!m85882o((TraceMetric) it.next(), i3 + 1)) {
                    return false;
                }
            }
            return m85874g(traceMetric.m86350z());
        }
        f91555b.m85779j("non-positive totalFrames in screen trace " + traceMetric.getName());
        return false;
    }

    /* JADX INFO: renamed from: p */
    private boolean m85883p(TraceMetric traceMetric) {
        return traceMetric != null && traceMetric.m86343B() > 0;
    }

    /* JADX INFO: renamed from: q */
    private boolean m85884q(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }

    @Override // com.google.firebase.perf.metrics.validator.PerfMetricValidator
    /* JADX INFO: renamed from: c */
    public boolean mo85861c() {
        if (!m85882o(this.f91556a, 0)) {
            f91555b.m85779j("Invalid Trace:" + this.f91556a.getName());
            return false;
        }
        if (!m85877j(this.f91556a) || m85875h(this.f91556a)) {
            return true;
        }
        f91555b.m85779j("Invalid Counters for Trace:" + this.f91556a.getName());
        return false;
    }
}
