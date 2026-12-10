package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.lifecycle.ActionAggregator;
import com.dynatrace.android.lifecycle.LifecycleController;
import com.dynatrace.android.lifecycle.action.LifecycleAction;

/* JADX INFO: loaded from: classes12.dex */
public class ActionAggregatorImpl implements ActionAggregator {

    /* JADX INFO: renamed from: a */
    private final ActionNameCustomizer f69130a;

    public ActionAggregatorImpl(ActionNameCustomizer actionNameCustomizer) {
        this.f69130a = actionNameCustomizer;
    }

    @Override // com.dynatrace.android.lifecycle.ActionAggregator
    /* JADX INFO: renamed from: a */
    public void mo61547a(LifecycleAction lifecycleAction, UserAction userAction, LifecycleController lifecycleController) {
        LifecyclePlaceholderSegment lifecyclePlaceholderSegmentMo61558d = lifecycleAction.mo61558d();
        lifecyclePlaceholderSegmentMo61558d.m61655U(lifecycleAction, lifecycleController);
        userAction.mo61652f(lifecyclePlaceholderSegmentMo61558d);
        Core.m60946e().m60883a(lifecyclePlaceholderSegmentMo61558d);
    }

    @Override // com.dynatrace.android.lifecycle.ActionAggregator
    /* JADX INFO: renamed from: b */
    public UserAction mo61548b(String str, MeasurementPoint measurementPoint) {
        return new DTXAutoActionWrapper(UserActionUtil.m61658b(this.f69130a.mo61554a(str), measurementPoint));
    }
}
