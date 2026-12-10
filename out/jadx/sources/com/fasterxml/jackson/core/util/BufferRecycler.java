package com.fasterxml.jackson.core.util;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes9.dex */
public class BufferRecycler {

    /* JADX INFO: renamed from: c */
    private static final int[] f69915c = {8000, 8000, 2000, 2000};

    /* JADX INFO: renamed from: d */
    private static final int[] f69916d = {4000, 4000, 200, 200};

    /* JADX INFO: renamed from: a */
    protected final AtomicReferenceArray f69917a;

    /* JADX INFO: renamed from: b */
    protected final AtomicReferenceArray f69918b;

    public BufferRecycler() {
        this(4, 4);
    }

    protected BufferRecycler(int i3, int i4) {
        this.f69917a = new AtomicReferenceArray(i3);
        this.f69918b = new AtomicReferenceArray(i4);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m62777a(int i3) {
        return m62778b(i3, 0);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m62778b(int i3, int i4) {
        int iM62782f = m62782f(i3);
        if (i4 < iM62782f) {
            i4 = iM62782f;
        }
        byte[] bArr = (byte[]) this.f69917a.getAndSet(i3, null);
        return (bArr == null || bArr.length < i4) ? m62781e(i4) : bArr;
    }

    /* JADX INFO: renamed from: c */
    public final char[] m62779c(int i3) {
        return m62780d(i3, 0);
    }

    /* JADX INFO: renamed from: d */
    public char[] m62780d(int i3, int i4) {
        int iM62784h = m62784h(i3);
        if (i4 < iM62784h) {
            i4 = iM62784h;
        }
        char[] cArr = (char[]) this.f69918b.getAndSet(i3, null);
        return (cArr == null || cArr.length < i4) ? m62783g(i4) : cArr;
    }

    /* JADX INFO: renamed from: e */
    protected byte[] m62781e(int i3) {
        return new byte[i3];
    }

    /* JADX INFO: renamed from: f */
    protected int m62782f(int i3) {
        return f69915c[i3];
    }

    /* JADX INFO: renamed from: g */
    protected char[] m62783g(int i3) {
        return new char[i3];
    }

    /* JADX INFO: renamed from: h */
    protected int m62784h(int i3) {
        return f69916d[i3];
    }

    /* JADX INFO: renamed from: i */
    public void m62785i(int i3, byte[] bArr) {
        this.f69917a.set(i3, bArr);
    }

    /* JADX INFO: renamed from: j */
    public void m62786j(int i3, char[] cArr) {
        this.f69918b.set(i3, cArr);
    }
}
