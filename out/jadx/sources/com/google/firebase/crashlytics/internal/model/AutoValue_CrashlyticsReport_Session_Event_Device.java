package com.google.firebase.crashlytics.internal.model;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes14.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Device extends CrashlyticsReport.Session.Event.Device {

    /* JADX INFO: renamed from: a */
    private final Double f89759a;

    /* JADX INFO: renamed from: b */
    private final int f89760b;

    /* JADX INFO: renamed from: c */
    private final boolean f89761c;

    /* JADX INFO: renamed from: d */
    private final int f89762d;

    /* JADX INFO: renamed from: e */
    private final long f89763e;

    /* JADX INFO: renamed from: f */
    private final long f89764f;

    /* JADX INFO: loaded from: classes7.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Device.Builder {

        /* JADX INFO: renamed from: a */
        private Double f89765a;

        /* JADX INFO: renamed from: b */
        private int f89766b;

        /* JADX INFO: renamed from: c */
        private boolean f89767c;

        /* JADX INFO: renamed from: d */
        private int f89768d;

        /* JADX INFO: renamed from: e */
        private long f89769e;

        /* JADX INFO: renamed from: f */
        private long f89770f;

        /* JADX INFO: renamed from: g */
        private byte f89771g;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Device mo83393a() {
            if (this.f89771g == 31) {
                return new AutoValue_CrashlyticsReport_Session_Event_Device(this.f89765a, this.f89766b, this.f89767c, this.f89768d, this.f89769e, this.f89770f);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f89771g & 1) == 0) {
                sb.append(" batteryVelocity");
            }
            if ((this.f89771g & 2) == 0) {
                sb.append(" proximityOn");
            }
            if ((this.f89771g & 4) == 0) {
                sb.append(" orientation");
            }
            if ((this.f89771g & 8) == 0) {
                sb.append(" ramUsed");
            }
            if ((this.f89771g & Ascii.DLE) == 0) {
                sb.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Device.Builder mo83394b(Double d3) {
            this.f89765a = d3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Device.Builder mo83395c(int i3) {
            this.f89766b = i3;
            this.f89771g = (byte) (this.f89771g | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Device.Builder mo83396d(long j3) {
            this.f89770f = j3;
            this.f89771g = (byte) (this.f89771g | Ascii.DLE);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.Device.Builder mo83397e(int i3) {
            this.f89768d = i3;
            this.f89771g = (byte) (this.f89771g | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Event.Device.Builder mo83398f(boolean z2) {
            this.f89767c = z2;
            this.f89771g = (byte) (this.f89771g | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* JADX INFO: renamed from: g */
        public CrashlyticsReport.Session.Event.Device.Builder mo83399g(long j3) {
            this.f89769e = j3;
            this.f89771g = (byte) (this.f89771g | 8);
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Event_Device(Double d3, int i3, boolean z2, int i4, long j3, long j4) {
        this.f89759a = d3;
        this.f89760b = i3;
        this.f89761c = z2;
        this.f89762d = i4;
        this.f89763e = j3;
        this.f89764f = j4;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* JADX INFO: renamed from: b */
    public Double mo83387b() {
        return this.f89759a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* JADX INFO: renamed from: c */
    public int mo83388c() {
        return this.f89760b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* JADX INFO: renamed from: d */
    public long mo83389d() {
        return this.f89764f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* JADX INFO: renamed from: e */
    public int mo83390e() {
        return this.f89762d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Device)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Device device = (CrashlyticsReport.Session.Event.Device) obj;
        Double d3 = this.f89759a;
        if (d3 != null ? d3.equals(device.mo83387b()) : device.mo83387b() == null) {
            if (this.f89760b == device.mo83388c() && this.f89761c == device.mo83392g() && this.f89762d == device.mo83390e() && this.f89763e == device.mo83391f() && this.f89764f == device.mo83389d()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* JADX INFO: renamed from: f */
    public long mo83391f() {
        return this.f89763e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* JADX INFO: renamed from: g */
    public boolean mo83392g() {
        return this.f89761c;
    }

    public int hashCode() {
        Double d3 = this.f89759a;
        int iHashCode = ((((((((d3 == null ? 0 : d3.hashCode()) ^ 1000003) * 1000003) ^ this.f89760b) * 1000003) ^ (this.f89761c ? 1231 : 1237)) * 1000003) ^ this.f89762d) * 1000003;
        long j3 = this.f89763e;
        long j4 = this.f89764f;
        return ((iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f89759a + ", batteryVelocity=" + this.f89760b + ", proximityOn=" + this.f89761c + ", orientation=" + this.f89762d + ", ramUsed=" + this.f89763e + ", diskUsed=" + this.f89764f + "}";
    }
}
