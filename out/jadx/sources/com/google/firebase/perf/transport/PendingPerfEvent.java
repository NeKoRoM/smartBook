package com.google.firebase.perf.transport;

import com.google.firebase.perf.p201v1.ApplicationProcessState;
import com.google.firebase.perf.p201v1.PerfMetric;

/* JADX INFO: loaded from: classes4.dex */
final class PendingPerfEvent {

    /* JADX INFO: renamed from: a */
    protected final PerfMetric.Builder f91628a;

    /* JADX INFO: renamed from: b */
    protected final ApplicationProcessState f91629b;

    public PendingPerfEvent(PerfMetric.Builder builder, ApplicationProcessState applicationProcessState) {
        this.f91628a = builder;
        this.f91629b = applicationProcessState;
    }
}
