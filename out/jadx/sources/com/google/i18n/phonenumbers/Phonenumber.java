package com.google.i18n.phonenumbers;

import java.io.Serializable;

/* JADX INFO: loaded from: classes14.dex */
public final class Phonenumber {

    /* JADX INFO: loaded from: classes11.dex */
    public static class PhoneNumber implements Serializable {

        /* JADX INFO: renamed from: b */
        private boolean f93192b;

        /* JADX INFO: renamed from: d */
        private boolean f93194d;

        /* JADX INFO: renamed from: g */
        private boolean f93196g;

        /* JADX INFO: renamed from: i */
        private boolean f93198i;

        /* JADX INFO: renamed from: k */
        private boolean f93200k;

        /* JADX INFO: renamed from: m */
        private boolean f93202m;

        /* JADX INFO: renamed from: o */
        private boolean f93204o;

        /* JADX INFO: renamed from: q */
        private boolean f93206q;

        /* JADX INFO: renamed from: c */
        private int f93193c = 0;

        /* JADX INFO: renamed from: f */
        private long f93195f = 0;

        /* JADX INFO: renamed from: h */
        private String f93197h = "";

        /* JADX INFO: renamed from: j */
        private boolean f93199j = false;

        /* JADX INFO: renamed from: l */
        private int f93201l = 1;

        /* JADX INFO: renamed from: n */
        private String f93203n = "";

        /* JADX INFO: renamed from: r */
        private String f93207r = "";

        /* JADX INFO: renamed from: p */
        private CountryCodeSource f93205p = CountryCodeSource.UNSPECIFIED;

        /* JADX INFO: loaded from: classes6.dex */
        public enum CountryCodeSource {
            FROM_NUMBER_WITH_PLUS_SIGN,
            FROM_NUMBER_WITH_IDD,
            FROM_NUMBER_WITHOUT_PLUS_SIGN,
            FROM_DEFAULT_COUNTRY,
            UNSPECIFIED
        }

        /* JADX INFO: renamed from: A */
        public PhoneNumber m87658A(String str) {
            str.getClass();
            this.f93206q = true;
            this.f93207r = str;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public PhoneNumber m87659B(String str) {
            str.getClass();
            this.f93202m = true;
            this.f93203n = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public PhoneNumber m87660a() {
            this.f93204o = false;
            this.f93205p = CountryCodeSource.UNSPECIFIED;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public PhoneNumber m87661b() {
            this.f93206q = false;
            this.f93207r = "";
            return this;
        }

        /* JADX INFO: renamed from: c */
        public PhoneNumber m87662c() {
            this.f93202m = false;
            this.f93203n = "";
            return this;
        }

        /* JADX INFO: renamed from: d */
        public boolean m87663d(PhoneNumber phoneNumber) {
            if (phoneNumber == null) {
                return false;
            }
            if (this == phoneNumber) {
                return true;
            }
            return this.f93193c == phoneNumber.f93193c && this.f93195f == phoneNumber.f93195f && this.f93197h.equals(phoneNumber.f93197h) && this.f93199j == phoneNumber.f93199j && this.f93201l == phoneNumber.f93201l && this.f93203n.equals(phoneNumber.f93203n) && this.f93205p == phoneNumber.f93205p && this.f93207r.equals(phoneNumber.f93207r) && m87675r() == phoneNumber.m87675r();
        }

        /* JADX INFO: renamed from: e */
        public int m87664e() {
            return this.f93193c;
        }

        public boolean equals(Object obj) {
            return (obj instanceof PhoneNumber) && m87663d((PhoneNumber) obj);
        }

        /* JADX INFO: renamed from: f */
        public CountryCodeSource m87665f() {
            return this.f93205p;
        }

        /* JADX INFO: renamed from: g */
        public String m87666g() {
            return this.f93197h;
        }

        public int hashCode() {
            return ((((((((((((((((2173 + m87664e()) * 53) + Long.valueOf(m87667i()).hashCode()) * 53) + m87666g().hashCode()) * 53) + (m87677t() ? 1231 : 1237)) * 53) + m87668j()) * 53) + m87670m().hashCode()) * 53) + m87665f().hashCode()) * 53) + m87669k().hashCode()) * 53) + (m87675r() ? 1231 : 1237);
        }

        /* JADX INFO: renamed from: i */
        public long m87667i() {
            return this.f93195f;
        }

        /* JADX INFO: renamed from: j */
        public int m87668j() {
            return this.f93201l;
        }

        /* JADX INFO: renamed from: k */
        public String m87669k() {
            return this.f93207r;
        }

        /* JADX INFO: renamed from: m */
        public String m87670m() {
            return this.f93203n;
        }

        /* JADX INFO: renamed from: n */
        public boolean m87671n() {
            return this.f93204o;
        }

        /* JADX INFO: renamed from: o */
        public boolean m87672o() {
            return this.f93196g;
        }

        /* JADX INFO: renamed from: p */
        public boolean m87673p() {
            return this.f93198i;
        }

        /* JADX INFO: renamed from: q */
        public boolean m87674q() {
            return this.f93200k;
        }

        /* JADX INFO: renamed from: r */
        public boolean m87675r() {
            return this.f93206q;
        }

        /* JADX INFO: renamed from: s */
        public boolean m87676s() {
            return this.f93202m;
        }

        /* JADX INFO: renamed from: t */
        public boolean m87677t() {
            return this.f93199j;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Country Code: ");
            sb.append(this.f93193c);
            sb.append(" National Number: ");
            sb.append(this.f93195f);
            if (m87673p() && m87677t()) {
                sb.append(" Leading Zero(s): true");
            }
            if (m87674q()) {
                sb.append(" Number of leading zeros: ");
                sb.append(this.f93201l);
            }
            if (m87672o()) {
                sb.append(" Extension: ");
                sb.append(this.f93197h);
            }
            if (m87671n()) {
                sb.append(" Country Code Source: ");
                sb.append(this.f93205p);
            }
            if (m87675r()) {
                sb.append(" Preferred Domestic Carrier Code: ");
                sb.append(this.f93207r);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: u */
        public PhoneNumber m87678u(int i3) {
            this.f93192b = true;
            this.f93193c = i3;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public PhoneNumber m87679v(CountryCodeSource countryCodeSource) {
            countryCodeSource.getClass();
            this.f93204o = true;
            this.f93205p = countryCodeSource;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public PhoneNumber m87680w(String str) {
            str.getClass();
            this.f93196g = true;
            this.f93197h = str;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public PhoneNumber m87681x(boolean z2) {
            this.f93198i = true;
            this.f93199j = z2;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public PhoneNumber m87682y(long j3) {
            this.f93194d = true;
            this.f93195f = j3;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public PhoneNumber m87683z(int i3) {
            this.f93200k = true;
            this.f93201l = i3;
            return this;
        }
    }
}
