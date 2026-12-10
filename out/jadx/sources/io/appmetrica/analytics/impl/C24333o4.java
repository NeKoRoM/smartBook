package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o4 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24333o4 {

    /* JADX INFO: renamed from: a */
    public final String f165445a;

    /* JADX INFO: renamed from: b */
    public final Integer f165446b;

    /* JADX INFO: renamed from: c */
    public final String f165447c;

    public C24333o4(String str, Integer num, String str2) {
        this.f165445a = str;
        this.f165446b = num;
        this.f165447c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C24333o4.class != obj.getClass()) {
            return false;
        }
        C24333o4 c24333o4 = (C24333o4) obj;
        if (!this.f165445a.equals(c24333o4.f165445a)) {
            return false;
        }
        Integer num = this.f165446b;
        if (num == null ? c24333o4.f165446b != null : !num.equals(c24333o4.f165446b)) {
            return false;
        }
        String str = this.f165447c;
        String str2 = c24333o4.f165447c;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public final int hashCode() {
        int iHashCode = this.f165445a.hashCode() * 31;
        Integer num = this.f165446b;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f165447c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }
}
