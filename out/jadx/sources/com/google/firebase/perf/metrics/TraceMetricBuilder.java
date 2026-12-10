package com.google.firebase.perf.metrics;

import com.google.firebase.perf.p201v1.PerfSession;
import com.google.firebase.perf.p201v1.TraceMetric;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
class TraceMetricBuilder {

    /* JADX INFO: renamed from: a */
    private final Trace f91542a;

    TraceMetricBuilder(Trace trace) {
        this.f91542a = trace;
    }

    /* JADX INFO: renamed from: a */
    TraceMetric m85858a() {
        TraceMetric.Builder builderM86360s = TraceMetric.m86324L().m86361t(this.f91542a.getName()).m86359r(this.f91542a.m85849f().m86089g()).m86360s(this.f91542a.m85849f().m86088f(this.f91542a.m85847d()));
        for (Counter counter : this.f91542a.m85846c().values()) {
            builderM86360s.m86357p(counter.getName(), counter.m85812c());
        }
        List listM85850g = this.f91542a.m85850g();
        if (!listM85850g.isEmpty()) {
            Iterator it = listM85850g.iterator();
            while (it.hasNext()) {
                builderM86360s.m86354m(new TraceMetricBuilder((Trace) it.next()).m85858a());
            }
        }
        builderM86360s.m86356o(this.f91542a.getAttributes());
        PerfSession[] perfSessionArrM85962d = com.google.firebase.perf.session.PerfSession.m85962d(this.f91542a.m85848e());
        if (perfSessionArrM85962d != null) {
            builderM86360s.m86351h(Arrays.asList(perfSessionArrM85962d));
        }
        return builderM86360s.build();
    }
}
