package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.SegmentFactory;
import com.dynatrace.android.lifecycle.SimpleClassNameGenerator;
import com.dynatrace.android.lifecycle.action.LifecycleAction;
import com.dynatrace.android.lifecycle.event.ActivityEventType;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class DisplaySegmentFactory implements SegmentFactory<LifecycleAction<ActivityEventType>, DisplaySegment> {

    /* JADX INFO: renamed from: a */
    private static final String f68864a = Global.f68522a + "DisplaySegmentFactory";

    /* JADX INFO: renamed from: b */
    private static MeasurementPoint m61430b(long j3, MeasurementPoint measurementPoint) {
        if (measurementPoint == null) {
            return null;
        }
        return new MeasurementPoint(measurementPoint.m61457b() - j3, measurementPoint.m61456a());
    }

    /* JADX INFO: renamed from: a */
    public DisplaySegment m61431a(LifecycleAction lifecycleAction, Session session, int i3) {
        DisplaySegment displaySegmentM61419k;
        synchronized (lifecycleAction) {
            try {
                if (Global.f68523b) {
                    Utility.m61509r(f68864a, "captured lifecycle action: " + lifecycleAction);
                }
                Map mapMo61559e = lifecycleAction.mo61559e();
                long jM61328i = session.m61328i();
                long jM61457b = lifecycleAction.mo61556b().m61457b();
                MeasurementPoint measurementPointM61430b = m61430b(jM61328i, lifecycleAction.mo61556b());
                DisplaySegment.Builder builderM61425q = new DisplaySegment.Builder().m61424p(new SimpleClassNameGenerator().mo61554a(lifecycleAction.getName())).m61428t(session).m61427s(i3).m61425q(lifecycleAction.mo61562h() != null ? lifecycleAction.mo61562h().mo61650d() : 0L);
                ActivityEventType activityEventType = ActivityEventType.ON_CREATE;
                displaySegmentM61419k = builderM61425q.m61423o(mapMo61559e.containsKey(activityEventType) ? EventType.f68506n : EventType.f68507o).m61420l(measurementPointM61430b).m61421m(m61430b(jM61457b, (MeasurementPoint) mapMo61559e.get(activityEventType))).m61429u(m61430b(jM61457b, (MeasurementPoint) mapMo61559e.get(ActivityEventType.ON_START))).m61426r(m61430b(jM61457b, (MeasurementPoint) mapMo61559e.get(ActivityEventType.ON_RESUME))).m61422n(m61430b(jM61457b, lifecycleAction.mo61561g())).m61419k();
            } catch (Throwable th) {
                throw th;
            }
        }
        return displaySegmentM61419k;
    }
}
