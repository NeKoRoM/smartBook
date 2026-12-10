package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class by1<V> {

    /* JADX INFO: renamed from: a */
    private long[] f150679a;

    /* JADX INFO: renamed from: b */
    private V[] f150680b;

    /* JADX INFO: renamed from: c */
    private int f150681c;

    /* JADX INFO: renamed from: d */
    private int f150682d;

    public by1() {
        this(0);
    }

    public by1(int i3) {
        this.f150679a = new long[10];
        this.f150680b = (V[]) m134646b();
    }

    /* JADX INFO: renamed from: b */
    private static Object[] m134646b() {
        return new Object[10];
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized V m134647a(long j3) {
        V v2;
        long j4 = Long.MAX_VALUE;
        v2 = null;
        while (true) {
            try {
                int i3 = this.f150682d;
                if (i3 <= 0) {
                    break;
                }
                long[] jArr = this.f150679a;
                int i4 = this.f150681c;
                long j5 = j3 - jArr[i4];
                if (j5 < 0 && (-j5) >= j4) {
                    break;
                }
                if (i3 <= 0) {
                    throw new IllegalStateException();
                }
                V[] vArr = this.f150680b;
                v2 = vArr[i4];
                vArr[i4] = null;
                this.f150681c = (i4 + 1) % vArr.length;
                this.f150682d = i3 - 1;
                j4 = j5;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v2;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m134648a() {
        this.f150681c = 0;
        this.f150682d = 0;
        Arrays.fill(this.f150680b, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m134649a(Object obj, long j3) {
        try {
            int i3 = this.f150682d;
            if (i3 > 0) {
                if (j3 <= this.f150679a[((this.f150681c + i3) - 1) % this.f150680b.length]) {
                    m134648a();
                }
            }
            int length = this.f150680b.length;
            if (this.f150682d >= length) {
                int i4 = length * 2;
                long[] jArr = new long[i4];
                V[] vArr = (V[]) new Object[i4];
                int i5 = this.f150681c;
                int i6 = length - i5;
                System.arraycopy(this.f150679a, i5, jArr, 0, i6);
                System.arraycopy(this.f150680b, this.f150681c, vArr, 0, i6);
                int i7 = this.f150681c;
                if (i7 > 0) {
                    System.arraycopy(this.f150679a, 0, jArr, i6, i7);
                    System.arraycopy(this.f150680b, 0, vArr, i6, this.f150681c);
                }
                this.f150679a = jArr;
                this.f150680b = vArr;
                this.f150681c = 0;
            }
            int i8 = this.f150681c;
            int i9 = this.f150682d;
            Object[] objArr = (V[]) this.f150680b;
            int length2 = (i8 + i9) % objArr.length;
            this.f150679a[length2] = j3;
            objArr[length2] = obj;
            this.f150682d = i9 + 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final synchronized V m134650b(long j3) {
        V v2;
        v2 = null;
        while (true) {
            try {
                int i3 = this.f150682d;
                if (i3 <= 0) {
                    break;
                }
                long[] jArr = this.f150679a;
                int i4 = this.f150681c;
                if (j3 - jArr[i4] < 0) {
                    break;
                }
                if (i3 <= 0) {
                    throw new IllegalStateException();
                }
                V[] vArr = this.f150680b;
                V v3 = vArr[i4];
                vArr[i4] = null;
                this.f150681c = (i4 + 1) % vArr.length;
                this.f150682d = i3 - 1;
                v2 = v3;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v2;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final synchronized V m134651c() {
        V v2;
        int i3 = this.f150682d;
        v2 = null;
        if (i3 != 0) {
            if (i3 <= 0) {
                throw new IllegalStateException();
            }
            V[] vArr = this.f150680b;
            int i4 = this.f150681c;
            V v3 = vArr[i4];
            vArr[i4] = null;
            this.f150681c = (i4 + 1) % vArr.length;
            this.f150682d = i3 - 1;
            v2 = v3;
        }
        return v2;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized int m134652d() {
        return this.f150682d;
    }
}
