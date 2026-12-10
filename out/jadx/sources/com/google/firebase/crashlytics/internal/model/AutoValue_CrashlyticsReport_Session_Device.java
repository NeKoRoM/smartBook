package com.google.firebase.crashlytics.internal.model;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_Device extends CrashlyticsReport.Session.Device {

    /* JADX INFO: renamed from: a */
    private final int f89648a;

    /* JADX INFO: renamed from: b */
    private final String f89649b;

    /* JADX INFO: renamed from: c */
    private final int f89650c;

    /* JADX INFO: renamed from: d */
    private final long f89651d;

    /* JADX INFO: renamed from: e */
    private final long f89652e;

    /* JADX INFO: renamed from: f */
    private final boolean f89653f;

    /* JADX INFO: renamed from: g */
    private final int f89654g;

    /* JADX INFO: renamed from: h */
    private final String f89655h;

    /* JADX INFO: renamed from: i */
    private final String f89656i;

    /* JADX INFO: loaded from: classes14.dex */
    static final class Builder extends CrashlyticsReport.Session.Device.Builder {

        /* JADX INFO: renamed from: a */
        private int f89657a;

        /* JADX INFO: renamed from: b */
        private String f89658b;

        /* JADX INFO: renamed from: c */
        private int f89659c;

        /* JADX INFO: renamed from: d */
        private long f89660d;

        /* JADX INFO: renamed from: e */
        private long f89661e;

        /* JADX INFO: renamed from: f */
        private boolean f89662f;

        /* JADX INFO: renamed from: g */
        private int f89663g;

        /* JADX INFO: renamed from: h */
        private String f89664h;

        /* JADX INFO: renamed from: i */
        private String f89665i;

        /* JADX INFO: renamed from: j */
        private byte f89666j;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Device mo83282a() {
            String str;
            String str2;
            String str3;
            if (this.f89666j == 63 && (str = this.f89658b) != null && (str2 = this.f89664h) != null && (str3 = this.f89665i) != null) {
                return new AutoValue_CrashlyticsReport_Session_Device(this.f89657a, str, this.f89659c, this.f89660d, this.f89661e, this.f89662f, this.f89663g, str2, str3);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f89666j & 1) == 0) {
                sb.append(" arch");
            }
            if (this.f89658b == null) {
                sb.append(" model");
            }
            if ((this.f89666j & 2) == 0) {
                sb.append(" cores");
            }
            if ((this.f89666j & 4) == 0) {
                sb.append(" ram");
            }
            if ((this.f89666j & 8) == 0) {
                sb.append(" diskSpace");
            }
            if ((this.f89666j & Ascii.DLE) == 0) {
                sb.append(" simulator");
            }
            if ((this.f89666j & 32) == 0) {
                sb.append(" state");
            }
            if (this.f89664h == null) {
                sb.append(" manufacturer");
            }
            if (this.f89665i == null) {
                sb.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Device.Builder mo83283b(int i3) {
            this.f89657a = i3;
            this.f89666j = (byte) (this.f89666j | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Device.Builder mo83284c(int i3) {
            this.f89659c = i3;
            this.f89666j = (byte) (this.f89666j | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Device.Builder mo83285d(long j3) {
            this.f89661e = j3;
            this.f89666j = (byte) (this.f89666j | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Device.Builder mo83286e(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f89664h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Device.Builder mo83287f(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f89658b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: g */
        public CrashlyticsReport.Session.Device.Builder mo83288g(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f89665i = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: h */
        public CrashlyticsReport.Session.Device.Builder mo83289h(long j3) {
            this.f89660d = j3;
            this.f89666j = (byte) (this.f89666j | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: i */
        public CrashlyticsReport.Session.Device.Builder mo83290i(boolean z2) {
            this.f89662f = z2;
            this.f89666j = (byte) (this.f89666j | Ascii.DLE);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* JADX INFO: renamed from: j */
        public CrashlyticsReport.Session.Device.Builder mo83291j(int i3) {
            this.f89663g = i3;
            this.f89666j = (byte) (this.f89666j | 32);
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Device(int i3, String str, int i4, long j3, long j4, boolean z2, int i5, String str2, String str3) {
        this.f89648a = i3;
        this.f89649b = str;
        this.f89650c = i4;
        this.f89651d = j3;
        this.f89652e = j4;
        this.f89653f = z2;
        this.f89654g = i5;
        this.f89655h = str2;
        this.f89656i = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: b */
    public int mo83273b() {
        return this.f89648a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: c */
    public int mo83274c() {
        return this.f89650c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: d */
    public long mo83275d() {
        return this.f89652e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: e */
    public String mo83276e() {
        return this.f89655h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Device)) {
            return false;
        }
        CrashlyticsReport.Session.Device device = (CrashlyticsReport.Session.Device) obj;
        return this.f89648a == device.mo83273b() && this.f89649b.equals(device.mo83277f()) && this.f89650c == device.mo83274c() && this.f89651d == device.mo83279h() && this.f89652e == device.mo83275d() && this.f89653f == device.mo83281j() && this.f89654g == device.mo83280i() && this.f89655h.equals(device.mo83276e()) && this.f89656i.equals(device.mo83278g());
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: f */
    public String mo83277f() {
        return this.f89649b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: g */
    public String mo83278g() {
        return this.f89656i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: h */
    public long mo83279h() {
        return this.f89651d;
    }

    public int hashCode() {
        int iHashCode = (((((this.f89648a ^ 1000003) * 1000003) ^ this.f89649b.hashCode()) * 1000003) ^ this.f89650c) * 1000003;
        long j3 = this.f89651d;
        int i3 = (iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.f89652e;
        return ((((((((i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ (this.f89653f ? 1231 : 1237)) * 1000003) ^ this.f89654g) * 1000003) ^ this.f89655h.hashCode()) * 1000003) ^ this.f89656i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: i */
    public int mo83280i() {
        return this.f89654g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* JADX INFO: renamed from: j */
    public boolean mo83281j() {
        return this.f89653f;
    }

    public String toString() {
        return "Device{arch=" + this.f89648a + ", model=" + this.f89649b + ", cores=" + this.f89650c + ", ram=" + this.f89651d + ", diskSpace=" + this.f89652e + ", simulator=" + this.f89653f + ", state=" + this.f89654g + ", manufacturer=" + this.f89655h + ", modelClass=" + this.f89656i + "}";
    }
}
