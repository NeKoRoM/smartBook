package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes14.dex */
public class AppStartSegment extends CustomSegment {

    /* JADX INFO: renamed from: o */
    private final MeasurementPoint f68839o;

    /* JADX INFO: renamed from: p */
    private final MeasurementPoint f68840p;

    /* JADX INFO: renamed from: q */
    private final String f68841q;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f68842a;

        /* JADX INFO: renamed from: b */
        private Session f68843b;

        /* JADX INFO: renamed from: c */
        private int f68844c;

        /* JADX INFO: renamed from: d */
        private long f68845d;

        /* JADX INFO: renamed from: e */
        private EventType f68846e;

        /* JADX INFO: renamed from: f */
        private MeasurementPoint f68847f;

        /* JADX INFO: renamed from: g */
        private MeasurementPoint f68848g;

        /* JADX INFO: renamed from: h */
        public AppStartSegment m61393h() {
            return new AppStartSegment(this);
        }

        /* JADX INFO: renamed from: i */
        public Builder m61394i(String str) {
            this.f68842a = str;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m61395j(MeasurementPoint measurementPoint) {
            this.f68848g = measurementPoint;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m61396k(EventType eventType) {
            this.f68846e = eventType;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m61397l(long j3) {
            this.f68845d = j3;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m61398m(int i3) {
            this.f68844c = i3;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m61399n(Session session) {
            this.f68843b = session;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m61400o(MeasurementPoint measurementPoint) {
            this.f68847f = measurementPoint;
            return this;
        }
    }

    private AppStartSegment(Builder builder) {
        super(builder.f68842a, 15, builder.f68843b, builder.f68844c);
        this.f68841q = Utility.m61506o(builder.f68842a, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
        this.f68449j = builder.f68846e;
        this.f68446g = builder.f68847f.m61456a();
        this.f68441b = builder.f68847f.m61457b();
        this.f68443d = builder.f68845d;
        this.f68839o = builder.f68847f;
        this.f68840p = builder.f68848g;
        this.f68444e = true;
    }

    /* JADX INFO: renamed from: C */
    public String m61383C() {
        return this.f68841q;
    }

    /* JADX INFO: renamed from: D */
    public MeasurementPoint m61384D() {
        return this.f68840p;
    }

    /* JADX INFO: renamed from: E */
    public MeasurementPoint m61385E() {
        return this.f68839o;
    }

    @Override // com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        return new AppStartEventWriter().m61382a(this);
    }
}
