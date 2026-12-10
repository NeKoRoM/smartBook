package com.fasterxml.jackson.core.p195io;

import com.fasterxml.jackson.core.SerializableString;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class SerializedString implements SerializableString, Serializable {

    /* JADX INFO: renamed from: g */
    private static final JsonStringEncoder f69668g = JsonStringEncoder.m62285j();

    /* JADX INFO: renamed from: b */
    protected final String f69669b;

    /* JADX INFO: renamed from: c */
    protected byte[] f69670c;

    /* JADX INFO: renamed from: d */
    protected byte[] f69671d;

    /* JADX INFO: renamed from: f */
    protected char[] f69672f;

    public SerializedString(String str) {
        if (str == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.f69669b = str;
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    /* JADX INFO: renamed from: a */
    public final char[] mo62089a() {
        char[] cArr = this.f69672f;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrM62287k = f69668g.m62287k(this.f69669b);
        this.f69672f = cArrM62287k;
        return cArrM62287k;
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    /* JADX INFO: renamed from: b */
    public final byte[] mo62090b() {
        byte[] bArr = this.f69670c;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArrM62288l = f69668g.m62288l(this.f69669b);
        this.f69670c = bArrM62288l;
        return bArrM62288l;
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    /* JADX INFO: renamed from: c */
    public int mo62091c(byte[] bArr, int i3) {
        byte[] bArrM62288l = this.f69670c;
        if (bArrM62288l == null) {
            bArrM62288l = f69668g.m62288l(this.f69669b);
            this.f69670c = bArrM62288l;
        }
        int length = bArrM62288l.length;
        if (i3 + length > bArr.length) {
            return -1;
        }
        System.arraycopy(bArrM62288l, 0, bArr, i3, length);
        return length;
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    /* JADX INFO: renamed from: d */
    public int mo62092d(char[] cArr, int i3) {
        String str = this.f69669b;
        int length = str.length();
        if (i3 + length > cArr.length) {
            return -1;
        }
        str.getChars(0, length, cArr, i3);
        return length;
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    /* JADX INFO: renamed from: e */
    public int mo62093e(byte[] bArr, int i3) {
        byte[] bArrM62286i = this.f69671d;
        if (bArrM62286i == null) {
            bArrM62286i = f69668g.m62286i(this.f69669b);
            this.f69671d = bArrM62286i;
        }
        int length = bArrM62286i.length;
        if (i3 + length > bArr.length) {
            return -1;
        }
        System.arraycopy(bArrM62286i, 0, bArr, i3, length);
        return length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this.f69669b.equals(((SerializedString) obj).f69669b);
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    /* JADX INFO: renamed from: f */
    public int mo62094f(char[] cArr, int i3) {
        char[] cArrM62287k = this.f69672f;
        if (cArrM62287k == null) {
            cArrM62287k = f69668g.m62287k(this.f69669b);
            this.f69672f = cArrM62287k;
        }
        int length = cArrM62287k.length;
        if (i3 + length > cArr.length) {
            return -1;
        }
        System.arraycopy(cArrM62287k, 0, cArr, i3, length);
        return length;
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    /* JADX INFO: renamed from: g */
    public final byte[] mo62095g() {
        byte[] bArr = this.f69671d;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArrM62286i = f69668g.m62286i(this.f69669b);
        this.f69671d = bArrM62286i;
        return bArrM62286i;
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    public final String getValue() {
        return this.f69669b;
    }

    public final int hashCode() {
        return this.f69669b.hashCode();
    }

    public final String toString() {
        return this.f69669b;
    }
}
