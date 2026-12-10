package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
final class AutoValue_LogEvent extends LogEvent {

    /* JADX INFO: renamed from: a */
    private final long f72855a;

    /* JADX INFO: renamed from: b */
    private final Integer f72856b;

    /* JADX INFO: renamed from: c */
    private final ComplianceData f72857c;

    /* JADX INFO: renamed from: d */
    private final long f72858d;

    /* JADX INFO: renamed from: e */
    private final byte[] f72859e;

    /* JADX INFO: renamed from: f */
    private final String f72860f;

    /* JADX INFO: renamed from: g */
    private final long f72861g;

    /* JADX INFO: renamed from: h */
    private final NetworkConnectionInfo f72862h;

    /* JADX INFO: renamed from: i */
    private final ExperimentIds f72863i;

    /* JADX INFO: loaded from: classes6.dex */
    static final class Builder extends LogEvent.Builder {

        /* JADX INFO: renamed from: a */
        private Long f72864a;

        /* JADX INFO: renamed from: b */
        private Integer f72865b;

        /* JADX INFO: renamed from: c */
        private ComplianceData f72866c;

        /* JADX INFO: renamed from: d */
        private Long f72867d;

        /* JADX INFO: renamed from: e */
        private byte[] f72868e;

        /* JADX INFO: renamed from: f */
        private String f72869f;

        /* JADX INFO: renamed from: g */
        private Long f72870g;

        /* JADX INFO: renamed from: h */
        private NetworkConnectionInfo f72871h;

        /* JADX INFO: renamed from: i */
        private ExperimentIds f72872i;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: a */
        public LogEvent mo66686a() {
            String str = "";
            if (this.f72864a == null) {
                str = " eventTimeMs";
            }
            if (this.f72867d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f72870g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new AutoValue_LogEvent(this.f72864a.longValue(), this.f72865b, this.f72866c, this.f72867d.longValue(), this.f72868e, this.f72869f, this.f72870g.longValue(), this.f72871h, this.f72872i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: b */
        public LogEvent.Builder mo66687b(ComplianceData complianceData) {
            this.f72866c = complianceData;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: c */
        public LogEvent.Builder mo66688c(Integer num) {
            this.f72865b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: d */
        public LogEvent.Builder mo66689d(long j3) {
            this.f72864a = Long.valueOf(j3);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: e */
        public LogEvent.Builder mo66690e(long j3) {
            this.f72867d = Long.valueOf(j3);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: f */
        public LogEvent.Builder mo66691f(ExperimentIds experimentIds) {
            this.f72872i = experimentIds;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: g */
        public LogEvent.Builder mo66692g(NetworkConnectionInfo networkConnectionInfo) {
            this.f72871h = networkConnectionInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: h */
        LogEvent.Builder mo66693h(byte[] bArr) {
            this.f72868e = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: i */
        LogEvent.Builder mo66694i(String str) {
            this.f72869f = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        /* JADX INFO: renamed from: j */
        public LogEvent.Builder mo66695j(long j3) {
            this.f72870g = Long.valueOf(j3);
            return this;
        }
    }

    private AutoValue_LogEvent(long j3, Integer num, ComplianceData complianceData, long j4, byte[] bArr, String str, long j5, NetworkConnectionInfo networkConnectionInfo, ExperimentIds experimentIds) {
        this.f72855a = j3;
        this.f72856b = num;
        this.f72857c = complianceData;
        this.f72858d = j4;
        this.f72859e = bArr;
        this.f72860f = str;
        this.f72861g = j5;
        this.f72862h = networkConnectionInfo;
        this.f72863i = experimentIds;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: b */
    public ComplianceData mo66677b() {
        return this.f72857c;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: c */
    public Integer mo66678c() {
        return this.f72856b;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: d */
    public long mo66679d() {
        return this.f72855a;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: e */
    public long mo66680e() {
        return this.f72858d;
    }

    public boolean equals(Object obj) {
        Integer num;
        ComplianceData complianceData;
        String str;
        NetworkConnectionInfo networkConnectionInfo;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogEvent)) {
            return false;
        }
        LogEvent logEvent = (LogEvent) obj;
        if (this.f72855a == logEvent.mo66679d() && ((num = this.f72856b) != null ? num.equals(logEvent.mo66678c()) : logEvent.mo66678c() == null) && ((complianceData = this.f72857c) != null ? complianceData.equals(logEvent.mo66677b()) : logEvent.mo66677b() == null) && this.f72858d == logEvent.mo66680e()) {
            if (Arrays.equals(this.f72859e, logEvent instanceof AutoValue_LogEvent ? ((AutoValue_LogEvent) logEvent).f72859e : logEvent.mo66683h()) && ((str = this.f72860f) != null ? str.equals(logEvent.mo66684i()) : logEvent.mo66684i() == null) && this.f72861g == logEvent.mo66685j() && ((networkConnectionInfo = this.f72862h) != null ? networkConnectionInfo.equals(logEvent.mo66682g()) : logEvent.mo66682g() == null)) {
                ExperimentIds experimentIds = this.f72863i;
                if (experimentIds == null) {
                    if (logEvent.mo66681f() == null) {
                        return true;
                    }
                } else if (experimentIds.equals(logEvent.mo66681f())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: f */
    public ExperimentIds mo66681f() {
        return this.f72863i;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: g */
    public NetworkConnectionInfo mo66682g() {
        return this.f72862h;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: h */
    public byte[] mo66683h() {
        return this.f72859e;
    }

    public int hashCode() {
        long j3 = this.f72855a;
        int i3 = (((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f72856b;
        int iHashCode = (i3 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ComplianceData complianceData = this.f72857c;
        int iHashCode2 = complianceData == null ? 0 : complianceData.hashCode();
        long j4 = this.f72858d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f72859e)) * 1000003;
        String str = this.f72860f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j5 = this.f72861g;
        int i4 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f72862h;
        int iHashCode5 = (i4 ^ (networkConnectionInfo == null ? 0 : networkConnectionInfo.hashCode())) * 1000003;
        ExperimentIds experimentIds = this.f72863i;
        return iHashCode5 ^ (experimentIds != null ? experimentIds.hashCode() : 0);
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: i */
    public String mo66684i() {
        return this.f72860f;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    /* JADX INFO: renamed from: j */
    public long mo66685j() {
        return this.f72861g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f72855a + ", eventCode=" + this.f72856b + ", complianceData=" + this.f72857c + ", eventUptimeMs=" + this.f72858d + ", sourceExtension=" + Arrays.toString(this.f72859e) + ", sourceExtensionJsonProto3=" + this.f72860f + ", timezoneOffsetSeconds=" + this.f72861g + ", networkConnectionInfo=" + this.f72862h + ", experimentIds=" + this.f72863i + "}";
    }
}
