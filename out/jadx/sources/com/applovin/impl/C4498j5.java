package com.applovin.impl;

import java.io.InputStream;

/* JADX INFO: renamed from: com.applovin.impl.j5 */
/* JADX INFO: loaded from: classes.dex */
public final class C4498j5 extends InputStream {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4425h5 f55374a;

    /* JADX INFO: renamed from: b */
    private final C4535k5 f55375b;

    /* JADX INFO: renamed from: f */
    private long f55379f;

    /* JADX INFO: renamed from: d */
    private boolean f55377d = false;

    /* JADX INFO: renamed from: e */
    private boolean f55378e = false;

    /* JADX INFO: renamed from: c */
    private final byte[] f55376c = new byte[1];

    public C4498j5(InterfaceC4425h5 interfaceC4425h5, C4535k5 c4535k5) {
        this.f55374a = interfaceC4425h5;
        this.f55375b = c4535k5;
    }

    /* JADX INFO: renamed from: a */
    private void m48928a() {
        if (this.f55377d) {
            return;
        }
        this.f55374a.mo46749a(this.f55375b);
        this.f55377d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f55378e) {
            return;
        }
        this.f55374a.close();
        this.f55378e = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f55376c) == -1) {
            return -1;
        }
        return this.f55376c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        AbstractC4198b1.m46369b(!this.f55378e);
        m48928a();
        int iMo45800a = this.f55374a.mo45800a(bArr, i3, i4);
        if (iMo45800a == -1) {
            return -1;
        }
        this.f55379f += (long) iMo45800a;
        return iMo45800a;
    }
}
