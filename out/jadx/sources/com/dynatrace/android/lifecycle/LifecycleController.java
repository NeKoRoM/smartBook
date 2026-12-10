package com.dynatrace.android.lifecycle;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.events.lifecycle.FinishedActionObserver;
import com.dynatrace.android.agent.events.lifecycle.StoreActionObserver;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.action.LifecycleAction;
import com.dynatrace.android.lifecycle.action.LifecycleActionFactory;
import com.dynatrace.android.lifecycle.callback.ComponentIdentity;
import com.dynatrace.android.lifecycle.event.ActivityEventType;
import com.dynatrace.android.lifecycle.event.LifecycleEvent;
import com.dynatrace.android.useraction.UserAction;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class LifecycleController {

    /* JADX INFO: renamed from: g */
    private static final String f69016g = Global.f68522a + "LifecycleController";

    /* JADX INFO: renamed from: a */
    private final Map f69017a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final LifecycleActionFactory f69018b;

    /* JADX INFO: renamed from: c */
    private final FinishedActionObserver f69019c;

    /* JADX INFO: renamed from: d */
    private final StoreActionObserver f69020d;

    /* JADX INFO: renamed from: e */
    private final MeasurementProvider f69021e;

    /* JADX INFO: renamed from: f */
    private final ActionAggregator f69022f;

    public LifecycleController(LifecycleActionFactory lifecycleActionFactory, FinishedActionObserver finishedActionObserver, StoreActionObserver storeActionObserver, MeasurementProvider measurementProvider, ActionAggregator actionAggregator) {
        this.f69018b = lifecycleActionFactory;
        this.f69019c = finishedActionObserver;
        this.f69020d = storeActionObserver;
        this.f69021e = measurementProvider;
        this.f69022f = actionAggregator;
    }

    /* JADX INFO: renamed from: a */
    public void m61551a(ComponentIdentity componentIdentity, ActivityEventType activityEventType) {
        MeasurementPoint measurementPointMo61458a;
        LifecycleAction lifecycleAction = (LifecycleAction) this.f69017a.get(componentIdentity);
        if (lifecycleAction != null) {
            measurementPointMo61458a = this.f69021e.mo61458a();
        } else {
            if (Global.f68523b) {
                Utility.m61509r(f69016g, "start activity monitoring for " + componentIdentity);
            }
            MeasurementPoint measurementPointMo61458a2 = this.f69021e.mo61458a();
            MeasurementPoint measurementPointMo61458a3 = this.f69021e.mo61458a();
            MeasurementPoint measurementPointMo61458a4 = this.f69021e.mo61458a();
            UserAction userActionMo61548b = this.f69022f.mo61548b(componentIdentity.m61617a(), measurementPointMo61458a2);
            LifecycleAction lifecycleActionMo61563a = this.f69018b.mo61563a(componentIdentity.m61617a(), userActionMo61548b, measurementPointMo61458a3);
            this.f69022f.mo61547a(lifecycleActionMo61563a, userActionMo61548b, this);
            this.f69017a.put(componentIdentity, lifecycleActionMo61563a);
            lifecycleAction = lifecycleActionMo61563a;
            measurementPointMo61458a = measurementPointMo61458a4;
        }
        LifecycleEvent lifecycleEvent = new LifecycleEvent(activityEventType, measurementPointMo61458a);
        synchronized (lifecycleAction) {
            lifecycleAction.mo61557c(lifecycleEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m61552b(ComponentIdentity componentIdentity) {
        LifecycleAction lifecycleAction = (LifecycleAction) this.f69017a.remove(componentIdentity);
        if (lifecycleAction == null) {
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f69016g, "finish activity monitoring for " + componentIdentity);
        }
        if (lifecycleAction.mo61555a().compareAndSet(false, true)) {
            lifecycleAction.mo61560f(this.f69021e.mo61458a());
            this.f69019c.m61432a(lifecycleAction);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m61553c(LifecycleAction lifecycleAction) {
        if (lifecycleAction.mo61555a().compareAndSet(false, true)) {
            lifecycleAction.mo61560f(this.f69021e.mo61458a());
            this.f69020d.m61433a(lifecycleAction);
        }
    }
}
