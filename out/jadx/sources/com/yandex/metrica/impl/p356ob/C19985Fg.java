package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fg */
/* JADX INFO: loaded from: classes3.dex */
public final class C19985Fg {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f145174a;

    /* JADX INFO: renamed from: b */
    public final long f145175b;

    /* JADX INFO: renamed from: c */
    public final long f145176c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final a f145177d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fg$a */
    /* JADX INFO: loaded from: classes11.dex */
    public enum a {
        UNKNOWN("unknown"),
        GP("gpl"),
        HMS("hms-content-provider");


        /* JADX INFO: renamed from: a */
        public final String f145182a;

        a(String str) {
            this.f145182a = str;
        }
    }

    public C19985Fg(@NonNull String str, long j3, long j4, @NonNull a aVar) {
        this.f145174a = str;
        this.f145175b = j3;
        this.f145176c = j4;
        this.f145177d = aVar;
    }

    private C19985Fg(@NonNull byte[] bArr) throws C20576d {
        C20458Yf c20458YfM131682a = C20458Yf.m131682a(bArr);
        this.f145174a = c20458YfM131682a.f146849b;
        this.f145175b = c20458YfM131682a.f146851d;
        this.f145176c = c20458YfM131682a.f146850c;
        this.f145177d = m130307a(c20458YfM131682a.f146852e);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private a m130307a(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? a.UNKNOWN : a.HMS;
        }
        return a.GP;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static C19985Fg m130308a(@NonNull byte[] bArr) throws C20576d {
        if (C20345U2.m131420a(bArr)) {
            return null;
        }
        return new C19985Fg(bArr);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m130309a() {
        C20458Yf c20458Yf = new C20458Yf();
        c20458Yf.f146849b = this.f145174a;
        c20458Yf.f146851d = this.f145175b;
        c20458Yf.f146850c = this.f145176c;
        int iOrdinal = this.f145177d.ordinal();
        int i3 = 1;
        if (iOrdinal != 1) {
            i3 = 2;
            if (iOrdinal != 2) {
                i3 = 0;
            }
        }
        c20458Yf.f146852e = i3;
        return AbstractC20603e.m131990a(c20458Yf);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19985Fg.class != obj.getClass()) {
            return false;
        }
        C19985Fg c19985Fg = (C19985Fg) obj;
        return this.f145175b == c19985Fg.f145175b && this.f145176c == c19985Fg.f145176c && this.f145174a.equals(c19985Fg.f145174a) && this.f145177d == c19985Fg.f145177d;
    }

    public int hashCode() {
        int iHashCode = this.f145174a.hashCode() * 31;
        long j3 = this.f145175b;
        int i3 = (iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f145176c;
        return ((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.f145177d.hashCode();
    }

    public String toString() {
        return "ReferrerInfo{installReferrer='" + this.f145174a + "', referrerClickTimestampSeconds=" + this.f145175b + ", installBeginTimestampSeconds=" + this.f145176c + ", source=" + this.f145177d + '}';
    }
}
