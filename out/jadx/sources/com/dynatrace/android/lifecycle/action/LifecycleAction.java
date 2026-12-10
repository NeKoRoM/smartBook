package com.dynatrace.android.lifecycle.action;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.lifecycle.event.LifecycleEvent;
import com.dynatrace.android.useraction.LifecyclePlaceholderSegment;
import com.dynatrace.android.useraction.UserAction;
import java.lang.Enum;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public interface LifecycleAction<T extends Enum<T>> {
    /* JADX INFO: renamed from: a */
    AtomicBoolean mo61555a();

    /* JADX INFO: renamed from: b */
    MeasurementPoint mo61556b();

    /* JADX INFO: renamed from: c */
    void mo61557c(LifecycleEvent lifecycleEvent);

    /* JADX INFO: renamed from: d */
    LifecyclePlaceholderSegment mo61558d();

    /* JADX INFO: renamed from: e */
    Map mo61559e();

    /* JADX INFO: renamed from: f */
    void mo61560f(MeasurementPoint measurementPoint);

    /* JADX INFO: renamed from: g */
    MeasurementPoint mo61561g();

    String getName();

    /* JADX INFO: renamed from: h */
    UserAction mo61562h();
}
