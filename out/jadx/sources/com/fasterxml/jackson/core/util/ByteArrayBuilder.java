package com.fasterxml.jackson.core.util;

import com.unity3d.services.UnityAdsConstants;
import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public final class ByteArrayBuilder extends OutputStream {

    /* JADX INFO: renamed from: h */
    public static final byte[] f69921h = new byte[0];

    /* JADX INFO: renamed from: b */
    private final BufferRecycler f69922b;

    /* JADX INFO: renamed from: c */
    private final LinkedList f69923c;

    /* JADX INFO: renamed from: d */
    private int f69924d;

    /* JADX INFO: renamed from: f */
    private byte[] f69925f;

    /* JADX INFO: renamed from: g */
    private int f69926g;

    public ByteArrayBuilder() {
        this((BufferRecycler) null);
    }

    public ByteArrayBuilder(int i3) {
        this(null, i3);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler) {
        this(bufferRecycler, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler, int i3) {
        this.f69923c = new LinkedList();
        this.f69922b = bufferRecycler;
        this.f69925f = bufferRecycler == null ? new byte[i3 > 131072 ? 131072 : i3] : bufferRecycler.m62777a(2);
    }

    private ByteArrayBuilder(BufferRecycler bufferRecycler, byte[] bArr, int i3) {
        this.f69923c = new LinkedList();
        this.f69922b = null;
        this.f69925f = bArr;
        this.f69926g = i3;
    }

    /* JADX INFO: renamed from: a */
    private void m62788a() {
        int length = this.f69924d + this.f69925f.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.f69924d = length;
        int iMax = Math.max(length >> 1, 1000);
        if (iMax > 131072) {
            iMax = 131072;
        }
        this.f69923c.add(this.f69925f);
        this.f69925f = new byte[iMax];
        this.f69926g = 0;
    }

    /* JADX INFO: renamed from: h */
    public static ByteArrayBuilder m62789h(byte[] bArr, int i3) {
        return new ByteArrayBuilder(null, bArr, i3);
    }

    /* JADX INFO: renamed from: b */
    public void m62790b(int i3) {
        if (this.f69926g >= this.f69925f.length) {
            m62788a();
        }
        byte[] bArr = this.f69925f;
        int i4 = this.f69926g;
        this.f69926g = i4 + 1;
        bArr[i4] = (byte) i3;
    }

    /* JADX INFO: renamed from: c */
    public void m62791c(int i3) {
        int i4 = this.f69926g;
        int i5 = i4 + 2;
        byte[] bArr = this.f69925f;
        if (i5 >= bArr.length) {
            m62790b(i3 >> 16);
            m62790b(i3 >> 8);
            m62790b(i3);
            return;
        }
        int i6 = i4 + 1;
        this.f69926g = i6;
        bArr[i4] = (byte) (i3 >> 16);
        int i7 = i4 + 2;
        this.f69926g = i7;
        bArr[i6] = (byte) (i3 >> 8);
        this.f69926g = i4 + 3;
        bArr[i7] = (byte) i3;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: d */
    public void m62792d(int i3) {
        int i4 = this.f69926g;
        int i5 = i4 + 1;
        byte[] bArr = this.f69925f;
        if (i5 >= bArr.length) {
            m62790b(i3 >> 8);
            m62790b(i3);
            return;
        }
        int i6 = i4 + 1;
        this.f69926g = i6;
        bArr[i4] = (byte) (i3 >> 8);
        this.f69926g = i4 + 2;
        bArr[i6] = (byte) i3;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m62793e(int i3) {
        this.f69926g = i3;
        return m62800n();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    /* JADX INFO: renamed from: g */
    public byte[] m62794g() {
        m62788a();
        return this.f69925f;
    }

    /* JADX INFO: renamed from: i */
    public byte[] m62795i() {
        return this.f69925f;
    }

    /* JADX INFO: renamed from: j */
    public int m62796j() {
        return this.f69926g;
    }

    /* JADX INFO: renamed from: k */
    public void m62797k() {
        this.f69924d = 0;
        this.f69926g = 0;
        if (this.f69923c.isEmpty()) {
            return;
        }
        this.f69923c.clear();
    }

    /* JADX INFO: renamed from: l */
    public byte[] m62798l() {
        m62797k();
        return this.f69925f;
    }

    /* JADX INFO: renamed from: m */
    public void m62799m(int i3) {
        this.f69926g = i3;
    }

    /* JADX INFO: renamed from: n */
    public byte[] m62800n() {
        int i3 = this.f69924d + this.f69926g;
        if (i3 == 0) {
            return f69921h;
        }
        byte[] bArr = new byte[i3];
        int i4 = 0;
        for (byte[] bArr2 : this.f69923c) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        System.arraycopy(this.f69925f, 0, bArr, i4, this.f69926g);
        int i5 = i4 + this.f69926g;
        if (i5 == i3) {
            if (!this.f69923c.isEmpty()) {
                m62797k();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i3 + ", copied " + i5 + " bytes");
    }

    public void release() {
        byte[] bArr;
        m62797k();
        BufferRecycler bufferRecycler = this.f69922b;
        if (bufferRecycler == null || (bArr = this.f69925f) == null) {
            return;
        }
        bufferRecycler.m62785i(2, bArr);
        this.f69925f = null;
    }

    @Override // java.io.OutputStream
    public void write(int i3) {
        m62790b(i3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) {
        while (true) {
            int iMin = Math.min(this.f69925f.length - this.f69926g, i4);
            if (iMin > 0) {
                System.arraycopy(bArr, i3, this.f69925f, this.f69926g, iMin);
                i3 += iMin;
                this.f69926g += iMin;
                i4 -= iMin;
            }
            if (i4 <= 0) {
                return;
            } else {
                m62788a();
            }
        }
    }
}
