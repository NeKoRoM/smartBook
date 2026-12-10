package com.dynatrace.android.agent.crash;

/* JADX INFO: loaded from: classes14.dex */
public class StacktraceData {

    /* JADX INFO: renamed from: a */
    private final String f68752a;

    /* JADX INFO: renamed from: b */
    private final String f68753b;

    /* JADX INFO: renamed from: c */
    private final String f68754c;

    /* JADX INFO: renamed from: d */
    private final PlatformType f68755d;

    public StacktraceData(String str, String str2, String str3, PlatformType platformType) {
        this.f68752a = str;
        this.f68753b = str2;
        this.f68754c = str3;
        this.f68755d = platformType;
    }

    /* JADX INFO: renamed from: a */
    public String m61306a() {
        return this.f68752a;
    }

    /* JADX INFO: renamed from: b */
    public String m61307b() {
        return this.f68753b;
    }

    /* JADX INFO: renamed from: c */
    public String m61308c() {
        return this.f68754c;
    }

    /* JADX INFO: renamed from: d */
    public PlatformType m61309d() {
        return this.f68755d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StacktraceData stacktraceData = (StacktraceData) obj;
        String str = this.f68752a;
        if (str == null ? stacktraceData.f68752a != null : !str.equals(stacktraceData.f68752a)) {
            return false;
        }
        String str2 = this.f68753b;
        if (str2 == null ? stacktraceData.f68753b != null : !str2.equals(stacktraceData.f68753b)) {
            return false;
        }
        String str3 = this.f68754c;
        if (str3 == null ? stacktraceData.f68754c == null : str3.equals(stacktraceData.f68754c)) {
            return this.f68755d == stacktraceData.f68755d;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f68752a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f68753b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f68754c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        PlatformType platformType = this.f68755d;
        return iHashCode3 + (platformType != null ? platformType.hashCode() : 0);
    }

    public String toString() {
        return "StacktraceData{name='" + this.f68752a + "', reason='" + this.f68753b + "', stacktrace='" + this.f68754c + "', type=" + this.f68755d + '}';
    }
}
