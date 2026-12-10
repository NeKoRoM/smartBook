package com.dynatrace.android.lifecycle.action;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.useraction.LifecyclePlaceholderSegment;
import com.dynatrace.android.useraction.UserAction;

/* JADX INFO: loaded from: classes9.dex */
public class LifecycleActionFactoryImpl implements LifecycleActionFactory {
    @Override // com.dynatrace.android.lifecycle.action.LifecycleActionFactory
    /* JADX INFO: renamed from: a */
    public LifecycleAction mo61563a(String str, UserAction userAction, MeasurementPoint measurementPoint) {
        LifecycleActionImpl.ImmutableData immutableData = new LifecycleActionImpl.ImmutableData();
        immutableData.m61568e(str);
        immutableData.m61571h(measurementPoint);
        immutableData.m61569f(userAction);
        immutableData.m61570g(new LifecyclePlaceholderSegment(str, userAction));
        return new LifecycleActionImpl(immutableData);
    }
}
