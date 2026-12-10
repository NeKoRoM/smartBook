package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.SegmentFactory;
import com.dynatrace.android.lifecycle.SimpleClassNameGenerator;
import com.dynatrace.android.lifecycle.appstart.AppStartAction;

/* JADX INFO: loaded from: classes5.dex */
public class AppStartSegmentFactory implements SegmentFactory<AppStartAction, AppStartSegment> {

    /* JADX INFO: renamed from: a */
    private static final String f68849a = Global.f68522a + "AppStartSegmentFactory";

    /* JADX INFO: renamed from: b */
    private MeasurementPoint m61401b(long j3, MeasurementPoint measurementPoint) {
        if (measurementPoint == null) {
            return null;
        }
        return new MeasurementPoint(measurementPoint.m61457b() - j3, measurementPoint.m61456a());
    }

    /* JADX INFO: renamed from: a */
    public AppStartSegment m61402a(AppStartAction appStartAction, Session session, int i3) {
        if (Global.f68523b) {
            Utility.m61509r(f68849a, "captured AppStart action: " + appStartAction);
        }
        return new AppStartSegment.Builder().m61394i(appStartAction.m61594b() != null ? new SimpleClassNameGenerator().mo61554a(appStartAction.m61594b()) : null).m61399n(session).m61398m(i3).m61397l(appStartAction.m61595c() != null ? appStartAction.m61595c().mo61650d() : 0L).m61396k(EventType.f68505m).m61400o(m61401b(session.m61328i(), appStartAction.m61597e())).m61395j(m61401b(appStartAction.m61597e().m61457b(), appStartAction.m61593a())).m61393h();
    }
}
