package androidx.media3.common.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class LongArrayQueue {

    /* JADX INFO: renamed from: a */
    private int f39898a;

    /* JADX INFO: renamed from: b */
    private int f39899b;

    /* JADX INFO: renamed from: c */
    private int f39900c;

    /* JADX INFO: renamed from: d */
    private long[] f39901d;

    /* JADX INFO: renamed from: e */
    private int f39902e;

    public LongArrayQueue() {
        this(16);
    }

    public LongArrayQueue(int i3) {
        Assertions.m32640a(i3 >= 0 && i3 <= 1073741824);
        i3 = i3 == 0 ? 1 : i3;
        i3 = Integer.bitCount(i3) != 1 ? Integer.highestOneBit(i3 - 1) << 1 : i3;
        this.f39898a = 0;
        this.f39899b = -1;
        this.f39900c = 0;
        long[] jArr = new long[i3];
        this.f39901d = jArr;
        this.f39902e = jArr.length - 1;
    }

    /* JADX INFO: renamed from: c */
    private void m32776c() {
        long[] jArr = this.f39901d;
        int length = jArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i3 = this.f39898a;
        int i4 = length2 - i3;
        System.arraycopy(jArr, i3, jArr2, 0, i4);
        System.arraycopy(this.f39901d, 0, jArr2, i4, i3);
        this.f39898a = 0;
        this.f39899b = this.f39900c - 1;
        this.f39901d = jArr2;
        this.f39902e = jArr2.length - 1;
    }

    /* JADX INFO: renamed from: a */
    public void m32777a(long j3) {
        if (this.f39900c == this.f39901d.length) {
            m32776c();
        }
        int i3 = (this.f39899b + 1) & this.f39902e;
        this.f39899b = i3;
        this.f39901d[i3] = j3;
        this.f39900c++;
    }

    /* JADX INFO: renamed from: b */
    public void m32778b() {
        this.f39898a = 0;
        this.f39899b = -1;
        this.f39900c = 0;
    }

    /* JADX INFO: renamed from: d */
    public long m32779d() {
        if (this.f39900c != 0) {
            return this.f39901d[this.f39898a];
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: e */
    public boolean m32780e() {
        return this.f39900c == 0;
    }

    /* JADX INFO: renamed from: f */
    public long m32781f() {
        int i3 = this.f39900c;
        if (i3 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f39901d;
        int i4 = this.f39898a;
        long j3 = jArr[i4];
        this.f39898a = this.f39902e & (i4 + 1);
        this.f39900c = i3 - 1;
        return j3;
    }

    /* JADX INFO: renamed from: g */
    public int m32782g() {
        return this.f39900c;
    }
}
