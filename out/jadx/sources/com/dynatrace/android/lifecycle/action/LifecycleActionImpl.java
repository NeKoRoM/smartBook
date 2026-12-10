package com.dynatrace.android.lifecycle.action;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.lifecycle.event.LifecycleEvent;
import com.dynatrace.android.useraction.LifecyclePlaceholderSegment;
import com.dynatrace.android.useraction.UserAction;
import java.lang.Enum;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class LifecycleActionImpl<T extends Enum<T>> implements LifecycleAction<T> {

    /* JADX INFO: renamed from: a */
    private final String f69023a;

    /* JADX INFO: renamed from: b */
    private final MeasurementPoint f69024b;

    /* JADX INFO: renamed from: c */
    private final UserAction f69025c;

    /* JADX INFO: renamed from: d */
    private final LifecyclePlaceholderSegment f69026d;

    /* JADX INFO: renamed from: g */
    private MeasurementPoint f69029g;

    /* JADX INFO: renamed from: f */
    private final Map f69028f = new HashMap();

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f69027e = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes5.dex */
    public static class ImmutableData {

        /* JADX INFO: renamed from: a */
        private String f69030a;

        /* JADX INFO: renamed from: b */
        private MeasurementPoint f69031b;

        /* JADX INFO: renamed from: c */
        private UserAction f69032c;

        /* JADX INFO: renamed from: d */
        private LifecyclePlaceholderSegment f69033d;

        /* JADX INFO: renamed from: a */
        public String m61564a() {
            return this.f69030a;
        }

        /* JADX INFO: renamed from: b */
        public UserAction m61565b() {
            return this.f69032c;
        }

        /* JADX INFO: renamed from: c */
        public LifecyclePlaceholderSegment m61566c() {
            return this.f69033d;
        }

        /* JADX INFO: renamed from: d */
        public MeasurementPoint m61567d() {
            return this.f69031b;
        }

        /* JADX INFO: renamed from: e */
        public void m61568e(String str) {
            this.f69030a = str;
        }

        /* JADX INFO: renamed from: f */
        public void m61569f(UserAction userAction) {
            this.f69032c = userAction;
        }

        /* JADX INFO: renamed from: g */
        public void m61570g(LifecyclePlaceholderSegment lifecyclePlaceholderSegment) {
            this.f69033d = lifecyclePlaceholderSegment;
        }

        /* JADX INFO: renamed from: h */
        public void m61571h(MeasurementPoint measurementPoint) {
            this.f69031b = measurementPoint;
        }
    }

    public LifecycleActionImpl(ImmutableData immutableData) {
        this.f69023a = immutableData.m61564a();
        this.f69024b = immutableData.m61567d();
        this.f69025c = immutableData.m61565b();
        this.f69026d = immutableData.m61566c();
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    /* JADX INFO: renamed from: a */
    public AtomicBoolean mo61555a() {
        return this.f69027e;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    /* JADX INFO: renamed from: b */
    public MeasurementPoint mo61556b() {
        return this.f69024b;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    /* JADX INFO: renamed from: c */
    public void mo61557c(LifecycleEvent lifecycleEvent) {
        this.f69028f.put(lifecycleEvent.m61618a(), new MeasurementPoint(lifecycleEvent.m61620c(), lifecycleEvent.m61619b()));
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    /* JADX INFO: renamed from: d */
    public LifecyclePlaceholderSegment mo61558d() {
        return this.f69026d;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    /* JADX INFO: renamed from: e */
    public Map mo61559e() {
        return this.f69028f;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    /* JADX INFO: renamed from: f */
    public void mo61560f(MeasurementPoint measurementPoint) {
        this.f69029g = measurementPoint;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    /* JADX INFO: renamed from: g */
    public MeasurementPoint mo61561g() {
        return this.f69029g;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public String getName() {
        return this.f69023a;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    /* JADX INFO: renamed from: h */
    public UserAction mo61562h() {
        return this.f69025c;
    }

    public String toString() {
        return "LifecycleActionImpl{name='" + this.f69023a + "', startPoint=" + this.f69024b + ", endPoint=" + this.f69029g + ", parentAction=" + this.f69025c + ", lifecycleEvents=" + this.f69028f + '}';
    }
}
