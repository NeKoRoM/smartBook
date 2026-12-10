package com.applovin.impl;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.applovin.impl.nb */
/* JADX INFO: loaded from: classes2.dex */
final class C4753nb {

    /* JADX INFO: renamed from: a */
    private int f56886a = 0;

    /* JADX INFO: renamed from: b */
    private int f56887b = -1;

    /* JADX INFO: renamed from: c */
    private int f56888c = 0;

    /* JADX INFO: renamed from: d */
    private int[] f56889d = new int[16];

    /* JADX INFO: renamed from: e */
    private int f56890e = 15;

    /* JADX INFO: renamed from: b */
    private void m50224b() {
        int[] iArr = this.f56889d;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i3 = this.f56886a;
        int i4 = length2 - i3;
        System.arraycopy(iArr, i3, iArr2, 0, i4);
        System.arraycopy(this.f56889d, 0, iArr2, i4, i3);
        this.f56886a = 0;
        this.f56887b = this.f56888c - 1;
        this.f56889d = iArr2;
        this.f56890e = length - 1;
    }

    /* JADX INFO: renamed from: a */
    public void m50225a() {
        this.f56886a = 0;
        this.f56887b = -1;
        this.f56888c = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m50226a(int i3) {
        if (this.f56888c == this.f56889d.length) {
            m50224b();
        }
        int i4 = (this.f56887b + 1) & this.f56890e;
        this.f56887b = i4;
        this.f56889d[i4] = i3;
        this.f56888c++;
    }

    /* JADX INFO: renamed from: c */
    public boolean m50227c() {
        return this.f56888c == 0;
    }

    /* JADX INFO: renamed from: d */
    public int m50228d() {
        int i3 = this.f56888c;
        if (i3 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f56889d;
        int i4 = this.f56886a;
        int i5 = iArr[i4];
        this.f56886a = (i4 + 1) & this.f56890e;
        this.f56888c = i3 - 1;
        return i5;
    }
}
