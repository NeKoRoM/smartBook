package com.google.i18n.phonenumbers;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class PhoneNumberMatch {

    /* JADX INFO: renamed from: a */
    private final int f93011a;

    /* JADX INFO: renamed from: b */
    private final String f93012b;

    /* JADX INFO: renamed from: c */
    private final Phonenumber.PhoneNumber f93013c;

    PhoneNumberMatch(int i3, String str, Phonenumber.PhoneNumber phoneNumber) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Start index must be >= 0.");
        }
        if (str == null || phoneNumber == null) {
            throw null;
        }
        this.f93011a = i3;
        this.f93012b = str;
        this.f93013c = phoneNumber;
    }

    /* JADX INFO: renamed from: a */
    public int m87492a() {
        return this.f93011a + this.f93012b.length();
    }

    /* JADX INFO: renamed from: b */
    public int m87493b() {
        return this.f93011a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneNumberMatch)) {
            return false;
        }
        PhoneNumberMatch phoneNumberMatch = (PhoneNumberMatch) obj;
        return this.f93012b.equals(phoneNumberMatch.f93012b) && this.f93011a == phoneNumberMatch.f93011a && this.f93013c.equals(phoneNumberMatch.f93013c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f93011a), this.f93012b, this.f93013c});
    }

    public String toString() {
        int iM87493b = m87493b();
        int iM87492a = m87492a();
        String str = this.f93012b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 43);
        sb.append("PhoneNumberMatch [");
        sb.append(iM87493b);
        sb.append(StringUtils.COMMA);
        sb.append(iM87492a);
        sb.append(") ");
        sb.append(str);
        return sb.toString();
    }
}
