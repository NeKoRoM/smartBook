package com.applovin.impl;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.a6 */
/* JADX INFO: loaded from: classes.dex */
public final class C4125a6 implements InterfaceC4538k8 {

    /* JADX INFO: renamed from: b */
    private final InterfaceC4351f5 f52863b;

    /* JADX INFO: renamed from: c */
    private final long f52864c;

    /* JADX INFO: renamed from: d */
    private long f52865d;

    /* JADX INFO: renamed from: f */
    private int f52867f;

    /* JADX INFO: renamed from: g */
    private int f52868g;

    /* JADX INFO: renamed from: e */
    private byte[] f52866e = new byte[65536];

    /* JADX INFO: renamed from: a */
    private final byte[] f52862a = new byte[4096];

    public C4125a6(InterfaceC4351f5 interfaceC4351f5, long j3, long j4) {
        this.f52863b = interfaceC4351f5;
        this.f52865d = j3;
        this.f52864c = j4;
    }

    /* JADX INFO: renamed from: a */
    private int m45794a(byte[] bArr, int i3, int i4, int i5, boolean z2) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iMo45800a = this.f52863b.mo45800a(bArr, i3 + i5, i4 - i5);
        if (iMo45800a != -1) {
            return i5 + iMo45800a;
        }
        if (i5 == 0 && z2) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: d */
    private void m45795d(int i3) {
        if (i3 != -1) {
            this.f52865d += (long) i3;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m45796e(byte[] bArr, int i3, int i4) {
        int i5 = this.f52868g;
        if (i5 == 0) {
            return 0;
        }
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.f52866e, 0, bArr, i3, iMin);
        m45799g(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    private void m45797e(int i3) {
        int i4 = this.f52867f + i3;
        byte[] bArr = this.f52866e;
        if (i4 > bArr.length) {
            this.f52866e = Arrays.copyOf(this.f52866e, AbstractC5288xp.m53913a(bArr.length * 2, 65536 + i4, i4 + 524288));
        }
    }

    /* JADX INFO: renamed from: f */
    private int m45798f(int i3) {
        int iMin = Math.min(this.f52868g, i3);
        m45799g(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: g */
    private void m45799g(int i3) {
        int i4 = this.f52868g - i3;
        this.f52868g = i4;
        this.f52867f = 0;
        byte[] bArr = this.f52866e;
        byte[] bArr2 = i4 < bArr.length - 524288 ? new byte[65536 + i4] : bArr;
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        this.f52866e = bArr2;
    }

    @Override // com.applovin.impl.InterfaceC4538k8, com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        int iM45796e = m45796e(bArr, i3, i4);
        if (iM45796e == 0) {
            iM45796e = m45794a(bArr, i3, i4, 0, true);
        }
        m45795d(iM45796e);
        return iM45796e;
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: a */
    public long mo45801a() {
        return this.f52864c;
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: a */
    public void mo45802a(int i3) throws EOFException, InterruptedIOException {
        m45808b(i3, false);
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: a */
    public boolean mo45803a(int i3, boolean z2) throws EOFException, InterruptedIOException {
        m45797e(i3);
        int iM45794a = this.f52868g - this.f52867f;
        while (iM45794a < i3) {
            iM45794a = m45794a(this.f52866e, this.f52867f, i3, iM45794a, z2);
            if (iM45794a == -1) {
                return false;
            }
            this.f52868g = this.f52867f + iM45794a;
        }
        this.f52867f += i3;
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: a */
    public boolean mo45804a(byte[] bArr, int i3, int i4, boolean z2) throws EOFException, InterruptedIOException {
        int iM45796e = m45796e(bArr, i3, i4);
        while (iM45796e < i4 && iM45796e != -1) {
            iM45796e = m45794a(bArr, i3, i4, iM45796e, z2);
        }
        m45795d(iM45796e);
        return iM45796e != -1;
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: b */
    public int mo45805b(int i3) throws EOFException, InterruptedIOException {
        int iM45798f = m45798f(i3);
        if (iM45798f == 0) {
            byte[] bArr = this.f52862a;
            iM45798f = m45794a(bArr, 0, Math.min(i3, bArr.length), 0, true);
        }
        m45795d(iM45798f);
        return iM45798f;
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: b */
    public int mo45806b(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        int iMin;
        m45797e(i4);
        int i5 = this.f52868g;
        int i6 = this.f52867f;
        int i7 = i5 - i6;
        if (i7 == 0) {
            iMin = m45794a(this.f52866e, i6, i4, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f52868g += iMin;
        } else {
            iMin = Math.min(i4, i7);
        }
        System.arraycopy(this.f52866e, this.f52867f, bArr, i3, iMin);
        this.f52867f += iMin;
        return iMin;
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: b */
    public void mo45807b() {
        this.f52867f = 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m45808b(int i3, boolean z2) throws EOFException, InterruptedIOException {
        int iM45798f = m45798f(i3);
        while (iM45798f < i3 && iM45798f != -1) {
            iM45798f = m45794a(this.f52862a, -iM45798f, Math.min(i3, this.f52862a.length + iM45798f), iM45798f, z2);
        }
        m45795d(iM45798f);
        return iM45798f != -1;
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: b */
    public boolean mo45809b(byte[] bArr, int i3, int i4, boolean z2) {
        if (!mo45803a(i4, z2)) {
            return false;
        }
        System.arraycopy(this.f52866e, this.f52867f - i4, bArr, i3, i4);
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: c */
    public void mo45810c(int i3) throws EOFException, InterruptedIOException {
        mo45803a(i3, false);
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: c */
    public void mo45811c(byte[] bArr, int i3, int i4) {
        mo45809b(bArr, i3, i4, false);
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: d */
    public long mo45812d() {
        return this.f52865d + ((long) this.f52867f);
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: d */
    public void mo45813d(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        mo45804a(bArr, i3, i4, false);
    }

    @Override // com.applovin.impl.InterfaceC4538k8
    /* JADX INFO: renamed from: f */
    public long mo45814f() {
        return this.f52865d;
    }
}
