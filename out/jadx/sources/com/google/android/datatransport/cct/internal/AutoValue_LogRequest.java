package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_LogRequest extends LogRequest {

    /* JADX INFO: renamed from: a */
    private final long f72873a;

    /* JADX INFO: renamed from: b */
    private final long f72874b;

    /* JADX INFO: renamed from: c */
    private final ClientInfo f72875c;

    /* JADX INFO: renamed from: d */
    private final Integer f72876d;

    /* JADX INFO: renamed from: e */
    private final String f72877e;

    /* JADX INFO: renamed from: f */
    private final List f72878f;

    /* JADX INFO: renamed from: g */
    private final QosTier f72879g;

    /* JADX INFO: loaded from: classes3.dex */
    static final class Builder extends LogRequest.Builder {

        /* JADX INFO: renamed from: a */
        private Long f72880a;

        /* JADX INFO: renamed from: b */
        private Long f72881b;

        /* JADX INFO: renamed from: c */
        private ClientInfo f72882c;

        /* JADX INFO: renamed from: d */
        private Integer f72883d;

        /* JADX INFO: renamed from: e */
        private String f72884e;

        /* JADX INFO: renamed from: f */
        private List f72885f;

        /* JADX INFO: renamed from: g */
        private QosTier f72886g;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        /* JADX INFO: renamed from: a */
        public LogRequest mo66703a() {
            String str = "";
            if (this.f72880a == null) {
                str = " requestTimeMs";
            }
            if (this.f72881b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new AutoValue_LogRequest(this.f72880a.longValue(), this.f72881b.longValue(), this.f72882c, this.f72883d, this.f72884e, this.f72885f, this.f72886g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        /* JADX INFO: renamed from: b */
        public LogRequest.Builder mo66704b(ClientInfo clientInfo) {
            this.f72882c = clientInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        /* JADX INFO: renamed from: c */
        public LogRequest.Builder mo66705c(List list) {
            this.f72885f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        /* JADX INFO: renamed from: d */
        LogRequest.Builder mo66706d(Integer num) {
            this.f72883d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        /* JADX INFO: renamed from: e */
        LogRequest.Builder mo66707e(String str) {
            this.f72884e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        /* JADX INFO: renamed from: f */
        public LogRequest.Builder mo66708f(QosTier qosTier) {
            this.f72886g = qosTier;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        /* JADX INFO: renamed from: g */
        public LogRequest.Builder mo66709g(long j3) {
            this.f72880a = Long.valueOf(j3);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        /* JADX INFO: renamed from: h */
        public LogRequest.Builder mo66710h(long j3) {
            this.f72881b = Long.valueOf(j3);
            return this;
        }
    }

    private AutoValue_LogRequest(long j3, long j4, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.f72873a = j3;
        this.f72874b = j4;
        this.f72875c = clientInfo;
        this.f72876d = num;
        this.f72877e = str;
        this.f72878f = list;
        this.f72879g = qosTier;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    /* JADX INFO: renamed from: b */
    public ClientInfo mo66696b() {
        return this.f72875c;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    /* JADX INFO: renamed from: c */
    public List mo66697c() {
        return this.f72878f;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    /* JADX INFO: renamed from: d */
    public Integer mo66698d() {
        return this.f72876d;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    /* JADX INFO: renamed from: e */
    public String mo66699e() {
        return this.f72877e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogRequest)) {
            return false;
        }
        LogRequest logRequest = (LogRequest) obj;
        if (this.f72873a == logRequest.mo66701g() && this.f72874b == logRequest.mo66702h() && ((clientInfo = this.f72875c) != null ? clientInfo.equals(logRequest.mo66696b()) : logRequest.mo66696b() == null) && ((num = this.f72876d) != null ? num.equals(logRequest.mo66698d()) : logRequest.mo66698d() == null) && ((str = this.f72877e) != null ? str.equals(logRequest.mo66699e()) : logRequest.mo66699e() == null) && ((list = this.f72878f) != null ? list.equals(logRequest.mo66697c()) : logRequest.mo66697c() == null)) {
            QosTier qosTier = this.f72879g;
            if (qosTier == null) {
                if (logRequest.mo66700f() == null) {
                    return true;
                }
            } else if (qosTier.equals(logRequest.mo66700f())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    /* JADX INFO: renamed from: f */
    public QosTier mo66700f() {
        return this.f72879g;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    /* JADX INFO: renamed from: g */
    public long mo66701g() {
        return this.f72873a;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    /* JADX INFO: renamed from: h */
    public long mo66702h() {
        return this.f72874b;
    }

    public int hashCode() {
        long j3 = this.f72873a;
        long j4 = this.f72874b;
        int i3 = (((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003;
        ClientInfo clientInfo = this.f72875c;
        int iHashCode = (i3 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f72876d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f72877e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f72878f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f72879g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f72873a + ", requestUptimeMs=" + this.f72874b + ", clientInfo=" + this.f72875c + ", logSource=" + this.f72876d + ", logSourceName=" + this.f72877e + ", logEvents=" + this.f72878f + ", qosTier=" + this.f72879g + "}";
    }
}
