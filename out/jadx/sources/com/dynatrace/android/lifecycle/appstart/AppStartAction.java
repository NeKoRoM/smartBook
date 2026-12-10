package com.dynatrace.android.lifecycle.appstart;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.useraction.AppStartPlaceholderSegment;
import com.dynatrace.android.useraction.UserAction;

/* JADX INFO: loaded from: classes5.dex */
public class AppStartAction {

    /* JADX INFO: renamed from: a */
    private final String f69053a;

    /* JADX INFO: renamed from: b */
    private final MeasurementPoint f69054b;

    /* JADX INFO: renamed from: c */
    private final UserAction f69055c;

    /* JADX INFO: renamed from: d */
    private final MeasurementPoint f69056d;

    /* JADX INFO: renamed from: e */
    private final AppStartPlaceholderSegment f69057e;

    /* JADX INFO: loaded from: classes9.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f69058a;

        /* JADX INFO: renamed from: b */
        private MeasurementPoint f69059b;

        /* JADX INFO: renamed from: c */
        private MeasurementPoint f69060c;

        /* JADX INFO: renamed from: d */
        private UserAction f69061d;

        /* JADX INFO: renamed from: e */
        private AppStartPlaceholderSegment f69062e;

        /* JADX INFO: renamed from: a */
        public AppStartAction m61598a() {
            return new AppStartAction(this);
        }

        /* JADX INFO: renamed from: b */
        MeasurementPoint m61599b() {
            return this.f69060c;
        }

        /* JADX INFO: renamed from: c */
        String m61600c() {
            return this.f69058a;
        }

        /* JADX INFO: renamed from: d */
        UserAction m61601d() {
            return this.f69061d;
        }

        /* JADX INFO: renamed from: e */
        AppStartPlaceholderSegment m61602e() {
            return this.f69062e;
        }

        /* JADX INFO: renamed from: f */
        MeasurementPoint m61603f() {
            return this.f69059b;
        }

        /* JADX INFO: renamed from: g */
        public Builder m61604g(MeasurementPoint measurementPoint) {
            this.f69060c = measurementPoint;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m61605h(String str) {
            this.f69058a = str;
            return this;
        }
    }

    private AppStartAction(Builder builder) {
        this.f69053a = builder.m61600c();
        this.f69054b = builder.m61603f();
        this.f69055c = builder.m61601d();
        this.f69057e = builder.m61602e();
        this.f69056d = builder.m61599b();
    }

    /* JADX INFO: renamed from: a */
    public MeasurementPoint m61593a() {
        return this.f69056d;
    }

    /* JADX INFO: renamed from: b */
    public String m61594b() {
        return this.f69053a;
    }

    /* JADX INFO: renamed from: c */
    public UserAction m61595c() {
        return this.f69055c;
    }

    /* JADX INFO: renamed from: d */
    public AppStartPlaceholderSegment m61596d() {
        return this.f69057e;
    }

    /* JADX INFO: renamed from: e */
    public MeasurementPoint m61597e() {
        return this.f69054b;
    }

    public String toString() {
        return "AppStartAction{name='" + this.f69053a + "', startPoint=" + this.f69054b + ", parentAction=" + this.f69055c + ", endPoint=" + this.f69056d + '}';
    }
}
