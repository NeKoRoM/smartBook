package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.xf */
/* JADX INFO: loaded from: classes3.dex */
final class C5278xf {

    /* JADX INFO: renamed from: a */
    private final int f60431a;

    /* JADX INFO: renamed from: b */
    private boolean f60432b;

    /* JADX INFO: renamed from: c */
    private boolean f60433c;

    /* JADX INFO: renamed from: d */
    public byte[] f60434d;

    /* JADX INFO: renamed from: e */
    public int f60435e;

    public C5278xf(int i3, int i4) {
        this.f60431a = i3;
        byte[] bArr = new byte[i4 + 3];
        this.f60434d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m53843a(byte[] bArr, int i3, int i4) {
        if (this.f60432b) {
            int i5 = i4 - i3;
            byte[] bArr2 = this.f60434d;
            int length = bArr2.length;
            int i6 = this.f60435e + i5;
            if (length < i6) {
                this.f60434d = Arrays.copyOf(bArr2, i6 * 2);
            }
            System.arraycopy(bArr, i3, this.f60434d, this.f60435e, i5);
            this.f60435e += i5;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m53844a() {
        return this.f60433c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m53845a(int i3) {
        if (!this.f60432b) {
            return false;
        }
        this.f60435e -= i3;
        this.f60432b = false;
        this.f60433c = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m53846b() {
        this.f60432b = false;
        this.f60433c = false;
    }

    /* JADX INFO: renamed from: b */
    public void m53847b(int i3) {
        AbstractC4198b1.m46369b(!this.f60432b);
        boolean z2 = i3 == this.f60431a;
        this.f60432b = z2;
        if (z2) {
            this.f60435e = 3;
            this.f60433c = false;
        }
    }
}
