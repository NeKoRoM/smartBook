package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e4 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24068e4 {

    /* JADX INFO: renamed from: a */
    public final String f164637a;

    /* JADX INFO: renamed from: b */
    public final String f164638b;

    /* JADX INFO: renamed from: c */
    public final Integer f164639c;

    /* JADX INFO: renamed from: d */
    public final String f164640d;

    /* JADX INFO: renamed from: e */
    public final CounterConfigurationReporterType f164641e;

    public C24068e4(String str, String str2, Integer num, String str3, CounterConfigurationReporterType counterConfigurationReporterType) {
        this.f164637a = str;
        this.f164638b = str2;
        this.f164639c = num;
        this.f164640d = str3;
        this.f164641e = counterConfigurationReporterType;
    }

    /* JADX INFO: renamed from: a */
    public static C24068e4 m145054a(C23912Y3 c23912y3) {
        return new C24068e4(c23912y3.f164187b.getApiKey(), c23912y3.f164186a.f163793a.getAsString("PROCESS_CFG_PACKAGE_NAME"), c23912y3.f164186a.f163793a.getAsInteger("PROCESS_CFG_PROCESS_ID"), c23912y3.f164186a.f163793a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID"), c23912y3.f164187b.getReporterType());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C24068e4.class != obj.getClass()) {
            return false;
        }
        C24068e4 c24068e4 = (C24068e4) obj;
        String str = this.f164637a;
        if (str == null ? c24068e4.f164637a != null : !str.equals(c24068e4.f164637a)) {
            return false;
        }
        if (!this.f164638b.equals(c24068e4.f164638b)) {
            return false;
        }
        Integer num = this.f164639c;
        if (num == null ? c24068e4.f164639c != null : !num.equals(c24068e4.f164639c)) {
            return false;
        }
        String str2 = this.f164640d;
        if (str2 == null ? c24068e4.f164640d == null : str2.equals(c24068e4.f164640d)) {
            return this.f164641e == c24068e4.f164641e;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f164637a;
        int iHashCode = (this.f164638b.hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        Integer num = this.f164639c;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f164640d;
        return this.f164641e.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ClientDescription{mApiKey='" + this.f164637a + "', mPackageName='" + this.f164638b + "', mProcessID=" + this.f164639c + ", mProcessSessionID='" + this.f164640d + "', mReporterType=" + this.f164641e + '}';
    }
}
