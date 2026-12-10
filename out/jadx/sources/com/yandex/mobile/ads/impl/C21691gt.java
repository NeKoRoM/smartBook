package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gt */
/* JADX INFO: loaded from: classes10.dex */
public final class C21691gt extends InputStream {

    /* JADX INFO: renamed from: b */
    private final InterfaceC21568et f152933b;

    /* JADX INFO: renamed from: c */
    private final C21884jt f152934c;

    /* JADX INFO: renamed from: e */
    private boolean f152936e = false;

    /* JADX INFO: renamed from: f */
    private boolean f152937f = false;

    /* JADX INFO: renamed from: d */
    private final byte[] f152935d = new byte[1];

    public C21691gt(qv1 qv1Var, C21884jt c21884jt) {
        this.f152933b = qv1Var;
        this.f152934c = c21884jt;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f152937f) {
            return;
        }
        this.f152933b.close();
        this.f152937f = true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = this.f152935d;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return this.f152935d[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f152937f) {
            throw new IllegalStateException();
        }
        if (!this.f152936e) {
            this.f152933b.mo135066a(this.f152934c);
            this.f152936e = true;
        }
        int i5 = this.f152933b.read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        return i5;
    }
}
