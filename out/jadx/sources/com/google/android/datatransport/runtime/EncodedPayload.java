package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class EncodedPayload {

    /* JADX INFO: renamed from: a */
    private final Encoding f73029a;

    /* JADX INFO: renamed from: b */
    private final byte[] f73030b;

    public EncodedPayload(Encoding encoding, byte[] bArr) {
        if (encoding == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f73029a = encoding;
        this.f73030b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m66790a() {
        return this.f73030b;
    }

    /* JADX INFO: renamed from: b */
    public Encoding m66791b() {
        return this.f73029a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncodedPayload)) {
            return false;
        }
        EncodedPayload encodedPayload = (EncodedPayload) obj;
        if (this.f73029a.equals(encodedPayload.f73029a)) {
            return Arrays.equals(this.f73030b, encodedPayload.f73030b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f73029a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f73030b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f73029a + ", bytes=[...]}";
    }
}
