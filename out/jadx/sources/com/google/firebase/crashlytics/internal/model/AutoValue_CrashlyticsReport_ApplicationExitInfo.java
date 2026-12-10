package com.google.firebase.crashlytics.internal.model;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
final class AutoValue_CrashlyticsReport_ApplicationExitInfo extends CrashlyticsReport.ApplicationExitInfo {

    /* JADX INFO: renamed from: a */
    private final int f89571a;

    /* JADX INFO: renamed from: b */
    private final String f89572b;

    /* JADX INFO: renamed from: c */
    private final int f89573c;

    /* JADX INFO: renamed from: d */
    private final int f89574d;

    /* JADX INFO: renamed from: e */
    private final long f89575e;

    /* JADX INFO: renamed from: f */
    private final long f89576f;

    /* JADX INFO: renamed from: g */
    private final long f89577g;

    /* JADX INFO: renamed from: h */
    private final String f89578h;

    /* JADX INFO: renamed from: i */
    private final List f89579i;

    /* JADX INFO: loaded from: classes13.dex */
    static final class Builder extends CrashlyticsReport.ApplicationExitInfo.Builder {

        /* JADX INFO: renamed from: a */
        private int f89580a;

        /* JADX INFO: renamed from: b */
        private String f89581b;

        /* JADX INFO: renamed from: c */
        private int f89582c;

        /* JADX INFO: renamed from: d */
        private int f89583d;

        /* JADX INFO: renamed from: e */
        private long f89584e;

        /* JADX INFO: renamed from: f */
        private long f89585f;

        /* JADX INFO: renamed from: g */
        private long f89586g;

        /* JADX INFO: renamed from: h */
        private String f89587h;

        /* JADX INFO: renamed from: i */
        private List f89588i;

        /* JADX INFO: renamed from: j */
        private byte f89589j;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.ApplicationExitInfo mo83200a() {
            String str;
            if (this.f89589j == 63 && (str = this.f89581b) != null) {
                return new AutoValue_CrashlyticsReport_ApplicationExitInfo(this.f89580a, str, this.f89582c, this.f89583d, this.f89584e, this.f89585f, this.f89586g, this.f89587h, this.f89588i);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f89589j & 1) == 0) {
                sb.append(" pid");
            }
            if (this.f89581b == null) {
                sb.append(" processName");
            }
            if ((this.f89589j & 2) == 0) {
                sb.append(" reasonCode");
            }
            if ((this.f89589j & 4) == 0) {
                sb.append(" importance");
            }
            if ((this.f89589j & 8) == 0) {
                sb.append(" pss");
            }
            if ((this.f89589j & Ascii.DLE) == 0) {
                sb.append(" rss");
            }
            if ((this.f89589j & 32) == 0) {
                sb.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83201b(List list) {
            this.f89588i = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83202c(int i3) {
            this.f89583d = i3;
            this.f89589j = (byte) (this.f89589j | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83203d(int i3) {
            this.f89580a = i3;
            this.f89589j = (byte) (this.f89589j | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83204e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f89581b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83205f(long j3) {
            this.f89584e = j3;
            this.f89589j = (byte) (this.f89589j | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: g */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83206g(int i3) {
            this.f89582c = i3;
            this.f89589j = (byte) (this.f89589j | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: h */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83207h(long j3) {
            this.f89585f = j3;
            this.f89589j = (byte) (this.f89589j | Ascii.DLE);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: i */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83208i(long j3) {
            this.f89586g = j3;
            this.f89589j = (byte) (this.f89589j | 32);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        /* JADX INFO: renamed from: j */
        public CrashlyticsReport.ApplicationExitInfo.Builder mo83209j(String str) {
            this.f89587h = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_ApplicationExitInfo(int i3, String str, int i4, int i5, long j3, long j4, long j5, String str2, List list) {
        this.f89571a = i3;
        this.f89572b = str;
        this.f89573c = i4;
        this.f89574d = i5;
        this.f89575e = j3;
        this.f89576f = j4;
        this.f89577g = j5;
        this.f89578h = str2;
        this.f89579i = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: b */
    public List mo83191b() {
        return this.f89579i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: c */
    public int mo83192c() {
        return this.f89574d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: d */
    public int mo83193d() {
        return this.f89571a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: e */
    public String mo83194e() {
        return this.f89572b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.ApplicationExitInfo)) {
            return false;
        }
        CrashlyticsReport.ApplicationExitInfo applicationExitInfo = (CrashlyticsReport.ApplicationExitInfo) obj;
        if (this.f89571a == applicationExitInfo.mo83193d() && this.f89572b.equals(applicationExitInfo.mo83194e()) && this.f89573c == applicationExitInfo.mo83196g() && this.f89574d == applicationExitInfo.mo83192c() && this.f89575e == applicationExitInfo.mo83195f() && this.f89576f == applicationExitInfo.mo83197h() && this.f89577g == applicationExitInfo.mo83198i() && ((str = this.f89578h) != null ? str.equals(applicationExitInfo.mo83199j()) : applicationExitInfo.mo83199j() == null)) {
            List list = this.f89579i;
            if (list == null) {
                if (applicationExitInfo.mo83191b() == null) {
                    return true;
                }
            } else if (list.equals(applicationExitInfo.mo83191b())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: f */
    public long mo83195f() {
        return this.f89575e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: g */
    public int mo83196g() {
        return this.f89573c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: h */
    public long mo83197h() {
        return this.f89576f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f89571a ^ 1000003) * 1000003) ^ this.f89572b.hashCode()) * 1000003) ^ this.f89573c) * 1000003) ^ this.f89574d) * 1000003;
        long j3 = this.f89575e;
        int i3 = (iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.f89576f;
        int i4 = (i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        long j5 = this.f89577g;
        int i5 = (i4 ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        String str = this.f89578h;
        int iHashCode2 = (i5 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f89579i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: i */
    public long mo83198i() {
        return this.f89577g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    /* JADX INFO: renamed from: j */
    public String mo83199j() {
        return this.f89578h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f89571a + ", processName=" + this.f89572b + ", reasonCode=" + this.f89573c + ", importance=" + this.f89574d + ", pss=" + this.f89575e + ", rss=" + this.f89576f + ", timestamp=" + this.f89577g + ", traceFile=" + this.f89578h + ", buildIdMappingForArch=" + this.f89579i + "}";
    }
}
