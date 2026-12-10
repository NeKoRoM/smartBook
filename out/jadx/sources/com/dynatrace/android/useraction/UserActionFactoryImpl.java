package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.measurement.MeasurementPoint;

/* JADX INFO: loaded from: classes11.dex */
public class UserActionFactoryImpl implements UserActionFactory {
    @Override // com.dynatrace.android.useraction.UserActionFactory
    /* JADX INFO: renamed from: a */
    public UserAction mo61656a(String str, MeasurementPoint measurementPoint) {
        return new DTXAutoActionWrapper(UserActionUtil.m61657a(str, measurementPoint));
    }
}
