package com.dynatrace.android.lifecycle;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.lifecycle.action.LifecycleAction;
import com.dynatrace.android.useraction.UserAction;

/* JADX INFO: loaded from: classes9.dex */
public interface ActionAggregator {
    /* JADX INFO: renamed from: a */
    void mo61547a(LifecycleAction lifecycleAction, UserAction userAction, LifecycleController lifecycleController);

    /* JADX INFO: renamed from: b */
    UserAction mo61548b(String str, MeasurementPoint measurementPoint);
}
