package com.dynatrace.android.agent.events.ragetap;

import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes14.dex */
public class RageTapSegment extends CustomSegment {

    /* JADX INFO: renamed from: o */
    private final String f68869o;

    /* JADX INFO: renamed from: p */
    private final long f68870p;

    /* JADX INFO: renamed from: q */
    private final long f68871q;

    /* JADX INFO: renamed from: r */
    private final int f68872r;

    /* JADX INFO: loaded from: classes7.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f68873a;

        /* JADX INFO: renamed from: b */
        private long f68874b;

        /* JADX INFO: renamed from: c */
        private long f68875c;

        /* JADX INFO: renamed from: d */
        private int f68876d;

        /* JADX INFO: renamed from: e */
        private int f68877e;

        /* JADX INFO: renamed from: f */
        private int f68878f;

        /* JADX INFO: renamed from: g */
        private Session f68879g;

        /* JADX INFO: renamed from: h */
        public RageTapSegment m61447h() {
            return new RageTapSegment(this);
        }

        /* JADX INFO: renamed from: i */
        public Builder m61448i(String str) {
            this.f68873a = str;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m61449j(long j3) {
            this.f68874b = j3;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m61450k(long j3) {
            this.f68875c = j3;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m61451l(int i3) {
            this.f68876d = i3;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m61452m(int i3) {
            this.f68878f = i3;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m61453n(int i3) {
            this.f68877e = i3;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m61454o(Session session) {
            this.f68879g = session;
            return this;
        }
    }

    private RageTapSegment(Builder builder) {
        super(builder.f68873a, 16, builder.f68879g, builder.f68877e);
        this.f68441b = builder.f68874b;
        this.f68449j = EventType.f68514v;
        this.f68446g = builder.f68878f;
        this.f68869o = Utility.m61506o(builder.f68873a, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
        this.f68870p = builder.f68874b;
        this.f68871q = builder.f68875c;
        this.f68872r = builder.f68876d;
        this.f68444e = true;
    }

    /* JADX INFO: renamed from: C */
    public String m61436C() {
        return this.f68869o;
    }

    /* JADX INFO: renamed from: D */
    public long m61437D() {
        return this.f68870p;
    }

    /* JADX INFO: renamed from: E */
    public long m61438E() {
        return this.f68871q;
    }

    /* JADX INFO: renamed from: F */
    public int m61439F() {
        return this.f68872r;
    }

    @Override // com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        return new RageTapEventWriter().m61434a(this);
    }
}
