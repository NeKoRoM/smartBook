package com.dynatrace.android.agent.measurement;

import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes2.dex */
public class MeasurementProviderImpl implements MeasurementProvider {

    /* JADX INFO: renamed from: a */
    private final TimeLineProvider f68882a;

    public MeasurementProviderImpl(TimeLineProvider timeLineProvider) {
        this.f68882a = timeLineProvider;
    }

    @Override // com.dynatrace.android.agent.measurement.MeasurementProvider
    /* JADX INFO: renamed from: a */
    public MeasurementPoint mo61458a() {
        return new MeasurementPoint(this.f68882a.m61059c(), Utility.m61494c());
    }
}
