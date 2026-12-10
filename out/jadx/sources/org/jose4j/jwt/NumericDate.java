package org.jose4j.jwt;

import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class NumericDate {

    /* JADX INFO: renamed from: a */
    private long f186442a;

    /* JADX INFO: renamed from: a */
    private boolean m164006a() {
        long jM164007b = m164007b();
        long j3 = 1000 * jM164007b;
        return (jM164007b <= 0 || j3 >= jM164007b) && (jM164007b >= 0 || j3 <= jM164007b) && (jM164007b != 0 || j3 == 0);
    }

    /* JADX INFO: renamed from: b */
    public long m164007b() {
        return this.f186442a;
    }

    /* JADX INFO: renamed from: c */
    public long m164008c() {
        long jM164007b = m164007b();
        long j3 = 1000 * jM164007b;
        if (m164006a()) {
            return j3;
        }
        throw new ArithmeticException("converting " + jM164007b + " seconds to milliseconds (x1000) resulted in long integer overflow (" + j3 + ")");
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof NumericDate) && this.f186442a == ((NumericDate) obj).f186442a);
    }

    public int hashCode() {
        long j3 = this.f186442a;
        return (int) (j3 ^ (j3 >>> 32));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NumericDate");
        sb.append("{");
        sb.append(m164007b());
        if (m164006a()) {
            DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(2, 1);
            Date date = new Date(m164008c());
            sb.append(" -> ");
            sb.append(dateTimeInstance.format(date));
        }
        sb.append('}');
        return sb.toString();
    }
}
