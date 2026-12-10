package com.dynatrace.android.lifecycle.appstart;

import android.app.Application;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.agent.util.Utility;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class AppStartController {

    /* JADX INFO: renamed from: h */
    private static final String f69063h = Global.f68522a + "AppStartController";

    /* JADX INFO: renamed from: a */
    private final MeasurementProvider f69064a;

    /* JADX INFO: renamed from: b */
    private final AppStartAggregator f69065b;

    /* JADX INFO: renamed from: c */
    private final AppStartActionObserver f69066c;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f69067d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    private final ActivityStateListener f69068e;

    /* JADX INFO: renamed from: f */
    private final Application f69069f;

    /* JADX INFO: renamed from: g */
    private AppStartAction.Builder f69070g;

    public AppStartController(MeasurementProvider measurementProvider, AppStartAggregator appStartAggregator, AppStartActionObserver appStartActionObserver, Application application) {
        this.f69064a = measurementProvider;
        this.f69065b = appStartAggregator;
        this.f69066c = appStartActionObserver;
        this.f69069f = application;
        this.f69068e = new ActivityStateListener(this, measurementProvider);
    }

    /* JADX INFO: renamed from: a */
    public void m61606a(MeasurementPoint measurementPoint, String str) {
        if (this.f69067d.compareAndSet(false, true)) {
            this.f69070g.m61604g(measurementPoint);
            this.f69070g.m61605h(str);
            AppStartAction appStartActionM61598a = this.f69070g.m61598a();
            if (Global.f68523b) {
                Utility.m61509r(f69063h, "AppStart action completed: " + appStartActionM61598a);
            }
            this.f69066c.mo61381a(appStartActionM61598a);
            this.f69069f.unregisterActivityLifecycleCallbacks(this.f69068e);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m61607b() {
        m61606a(this.f69064a.mo61458a(), null);
    }

    /* JADX INFO: renamed from: c */
    public void m61608c() {
        if (this.f69067d.compareAndSet(false, true)) {
            this.f69069f.unregisterActivityLifecycleCallbacks(this.f69068e);
            if (Global.f68523b) {
                Utility.m61509r(f69063h, "AppStart action dropped");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    ActivityStateListener m61609d() {
        return this.f69068e;
    }
}
