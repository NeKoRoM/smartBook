package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ei */
/* JADX INFO: loaded from: classes2.dex */
public class C19962Ei {

    /* JADX INFO: renamed from: a */
    public final long f145080a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final String f145081b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final List<Integer> f145082c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final List<Integer> f145083d;

    /* JADX INFO: renamed from: e */
    public final long f145084e;

    /* JADX INFO: renamed from: f */
    public final int f145085f;

    /* JADX INFO: renamed from: g */
    public final long f145086g;

    /* JADX INFO: renamed from: h */
    public final long f145087h;

    /* JADX INFO: renamed from: i */
    public final long f145088i;

    /* JADX INFO: renamed from: j */
    public final long f145089j;

    public C19962Ei(long j3, @NonNull String str, @NonNull List<Integer> list, @NonNull List<Integer> list2, long j4, int i3, long j5, long j6, long j7, long j8) {
        this.f145080a = j3;
        this.f145081b = str;
        this.f145082c = Collections.unmodifiableList(list);
        this.f145083d = Collections.unmodifiableList(list2);
        this.f145084e = j4;
        this.f145085f = i3;
        this.f145086g = j5;
        this.f145087h = j6;
        this.f145088i = j7;
        this.f145089j = j8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19962Ei.class != obj.getClass()) {
            return false;
        }
        C19962Ei c19962Ei = (C19962Ei) obj;
        if (this.f145080a == c19962Ei.f145080a && this.f145084e == c19962Ei.f145084e && this.f145085f == c19962Ei.f145085f && this.f145086g == c19962Ei.f145086g && this.f145087h == c19962Ei.f145087h && this.f145088i == c19962Ei.f145088i && this.f145089j == c19962Ei.f145089j && this.f145081b.equals(c19962Ei.f145081b) && this.f145082c.equals(c19962Ei.f145082c)) {
            return this.f145083d.equals(c19962Ei.f145083d);
        }
        return false;
    }

    public int hashCode() {
        long j3 = this.f145080a;
        int iHashCode = ((((((((int) (j3 ^ (j3 >>> 32))) * 31) + this.f145081b.hashCode()) * 31) + this.f145082c.hashCode()) * 31) + this.f145083d.hashCode()) * 31;
        long j4 = this.f145084e;
        int i3 = (((iHashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.f145085f) * 31;
        long j5 = this.f145086g;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f145087h;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f145088i;
        int i6 = (i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.f145089j;
        return i6 + ((int) (j8 ^ (j8 >>> 32)));
    }

    public String toString() {
        return "SocketConfig{secondsToLive=" + this.f145080a + ", token='" + this.f145081b + "', ports=" + this.f145082c + ", portsHttp=" + this.f145083d + ", firstDelaySeconds=" + this.f145084e + ", launchDelaySeconds=" + this.f145085f + ", openEventIntervalSeconds=" + this.f145086g + ", minFailedRequestIntervalSeconds=" + this.f145087h + ", minSuccessfulRequestIntervalSeconds=" + this.f145088i + ", openRetryIntervalSeconds=" + this.f145089j + '}';
    }
}
