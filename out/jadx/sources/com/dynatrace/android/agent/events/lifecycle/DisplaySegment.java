package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.measurement.MeasurementPoint;

/* JADX INFO: loaded from: classes9.dex */
public class DisplaySegment extends CustomSegment {

    /* JADX INFO: renamed from: o */
    private final MeasurementPoint f68850o;

    /* JADX INFO: renamed from: p */
    private final MeasurementPoint f68851p;

    /* JADX INFO: renamed from: q */
    private final MeasurementPoint f68852q;

    /* JADX INFO: renamed from: r */
    private final MeasurementPoint f68853r;

    /* JADX INFO: loaded from: classes11.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f68854a;

        /* JADX INFO: renamed from: b */
        private Session f68855b;

        /* JADX INFO: renamed from: c */
        private int f68856c;

        /* JADX INFO: renamed from: d */
        private long f68857d;

        /* JADX INFO: renamed from: e */
        private EventType f68858e;

        /* JADX INFO: renamed from: f */
        private MeasurementPoint f68859f;

        /* JADX INFO: renamed from: g */
        private MeasurementPoint f68860g;

        /* JADX INFO: renamed from: h */
        private MeasurementPoint f68861h;

        /* JADX INFO: renamed from: i */
        private MeasurementPoint f68862i;

        /* JADX INFO: renamed from: j */
        private MeasurementPoint f68863j;

        /* JADX INFO: renamed from: k */
        public DisplaySegment m61419k() {
            return new DisplaySegment(this);
        }

        /* JADX INFO: renamed from: l */
        public Builder m61420l(MeasurementPoint measurementPoint) {
            this.f68859f = measurementPoint;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m61421m(MeasurementPoint measurementPoint) {
            this.f68860g = measurementPoint;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m61422n(MeasurementPoint measurementPoint) {
            this.f68863j = measurementPoint;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m61423o(EventType eventType) {
            this.f68858e = eventType;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Builder m61424p(String str) {
            this.f68854a = str;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m61425q(long j3) {
            this.f68857d = j3;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public Builder m61426r(MeasurementPoint measurementPoint) {
            this.f68862i = measurementPoint;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public Builder m61427s(int i3) {
            this.f68856c = i3;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public Builder m61428t(Session session) {
            this.f68855b = session;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public Builder m61429u(MeasurementPoint measurementPoint) {
            this.f68861h = measurementPoint;
            return this;
        }
    }

    private DisplaySegment(Builder builder) {
        super(builder.f68854a, 15, builder.f68855b, builder.f68856c);
        this.f68449j = builder.f68858e;
        this.f68446g = builder.f68859f.m61456a();
        this.f68441b = builder.f68859f.m61457b();
        this.f68443d = builder.f68857d;
        this.f68850o = builder.f68860g;
        this.f68851p = builder.f68861h;
        this.f68852q = builder.f68862i;
        this.f68853r = builder.f68863j;
        this.f68444e = true;
    }

    /* JADX INFO: renamed from: C */
    public MeasurementPoint m61404C() {
        return new MeasurementPoint(m60984q(), this.f68446g);
    }

    /* JADX INFO: renamed from: D */
    public MeasurementPoint m61405D() {
        return this.f68850o;
    }

    /* JADX INFO: renamed from: E */
    public MeasurementPoint m61406E() {
        return this.f68853r;
    }

    /* JADX INFO: renamed from: F */
    public MeasurementPoint m61407F() {
        return this.f68852q;
    }

    /* JADX INFO: renamed from: G */
    public MeasurementPoint m61408G() {
        return this.f68851p;
    }

    @Override // com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        return new DisplayEventWriter().m61403a(this);
    }

    @Override // com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: s */
    protected int mo60986s() {
        return super.mo60986s();
    }
}
