package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ef */
/* JADX INFO: loaded from: classes10.dex */
public final class C23445Ef {

    /* JADX INFO: renamed from: a */
    public final String f163173a;

    /* JADX INFO: renamed from: b */
    public final long f163174b;

    /* JADX INFO: renamed from: c */
    public final long f163175c;

    /* JADX INFO: renamed from: d */
    public final EnumC23420Df f163176d;

    public C23445Ef(String str, long j3, long j4, EnumC23420Df enumC23420Df) {
        this.f163173a = str;
        this.f163174b = j3;
        this.f163175c = j4;
        this.f163176d = enumC23420Df;
    }

    public C23445Ef(byte[] bArr) throws InvalidProtocolBufferNanoException {
        C23469Ff c23469FfM144165a = C23469Ff.m144165a(bArr);
        this.f163173a = c23469FfM144165a.f163236a;
        this.f163174b = c23469FfM144165a.f163238c;
        this.f163175c = c23469FfM144165a.f163237b;
        this.f163176d = m144108a(c23469FfM144165a.f163239d);
    }

    /* JADX INFO: renamed from: a */
    public static EnumC23420Df m144108a(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? EnumC23420Df.f163116b : EnumC23420Df.f163118d;
        }
        return EnumC23420Df.f163117c;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m144109a() {
        C23469Ff c23469Ff = new C23469Ff();
        c23469Ff.f163236a = this.f163173a;
        c23469Ff.f163238c = this.f163174b;
        c23469Ff.f163237b = this.f163175c;
        int iOrdinal = this.f163176d.ordinal();
        int i3 = 1;
        if (iOrdinal != 1) {
            i3 = 2;
            if (iOrdinal != 2) {
                i3 = 0;
            }
        }
        c23469Ff.f163239d = i3;
        return MessageNano.toByteArray(c23469Ff);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C23445Ef.class != obj.getClass()) {
            return false;
        }
        C23445Ef c23445Ef = (C23445Ef) obj;
        return this.f163174b == c23445Ef.f163174b && this.f163175c == c23445Ef.f163175c && this.f163173a.equals(c23445Ef.f163173a) && this.f163176d == c23445Ef.f163176d;
    }

    public final int hashCode() {
        int iHashCode = this.f163173a.hashCode() * 31;
        long j3 = this.f163174b;
        int i3 = (iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f163175c;
        return this.f163176d.hashCode() + ((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31);
    }

    public final String toString() {
        return "ReferrerInfo{installReferrer='" + this.f163173a + "', referrerClickTimestampSeconds=" + this.f163174b + ", installBeginTimestampSeconds=" + this.f163175c + ", source=" + this.f163176d + '}';
    }
}
