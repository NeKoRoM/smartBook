package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
final class cz0 {

    /* JADX INFO: renamed from: a */
    private final int f151220a;

    /* JADX INFO: renamed from: b */
    private boolean f151221b;

    /* JADX INFO: renamed from: c */
    private boolean f151222c;

    /* JADX INFO: renamed from: d */
    public byte[] f151223d;

    /* JADX INFO: renamed from: e */
    public int f151224e;

    public cz0(int i3) {
        this.f151220a = i3;
        byte[] bArr = new byte[131];
        this.f151223d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m135165a(byte[] bArr, int i3, int i4) {
        if (this.f151221b) {
            int i5 = i4 - i3;
            byte[] bArr2 = this.f151223d;
            int length = bArr2.length;
            int i6 = this.f151224e + i5;
            if (length < i6) {
                this.f151223d = Arrays.copyOf(bArr2, i6 * 2);
            }
            System.arraycopy(bArr, i3, this.f151223d, this.f151224e, i5);
            this.f151224e += i5;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m135166a() {
        return this.f151222c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m135167a(int i3) {
        if (!this.f151221b) {
            return false;
        }
        this.f151224e -= i3;
        this.f151221b = false;
        this.f151222c = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m135168b() {
        this.f151221b = false;
        this.f151222c = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m135169b(int i3) {
        if (this.f151221b) {
            throw new IllegalStateException();
        }
        boolean z2 = i3 == this.f151220a;
        this.f151221b = z2;
        if (z2) {
            this.f151224e = 3;
            this.f151222c = false;
        }
    }
}
