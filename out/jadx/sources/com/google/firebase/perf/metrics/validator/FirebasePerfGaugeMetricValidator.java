package com.google.firebase.perf.metrics.validator;

import com.google.firebase.perf.p201v1.GaugeMetric;

/* JADX INFO: loaded from: classes.dex */
final class FirebasePerfGaugeMetricValidator extends PerfMetricValidator {

    /* JADX INFO: renamed from: a */
    private final GaugeMetric f91551a;

    FirebasePerfGaugeMetricValidator(GaugeMetric gaugeMetric) {
        this.f91551a = gaugeMetric;
    }

    @Override // com.google.firebase.perf.metrics.validator.PerfMetricValidator
    /* JADX INFO: renamed from: c */
    public boolean mo85861c() {
        return this.f91551a.hasSessionId() && (this.f91551a.m86189q() > 0 || this.f91551a.m86188p() > 0 || (this.f91551a.m86191t() && this.f91551a.m86190s().m86171l()));
    }
}
