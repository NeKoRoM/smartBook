package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class NalUnitTargetBuffer {

    /* JADX INFO: renamed from: a */
    private final int f76166a;

    /* JADX INFO: renamed from: b */
    private boolean f76167b;

    /* JADX INFO: renamed from: c */
    private boolean f76168c;

    /* JADX INFO: renamed from: d */
    public byte[] f76169d;

    /* JADX INFO: renamed from: e */
    public int f76170e;

    public NalUnitTargetBuffer(int i3, int i4) {
        this.f76166a = i3;
        byte[] bArr = new byte[i4 + 3];
        this.f76169d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m69923a(byte[] bArr, int i3, int i4) {
        if (this.f76167b) {
            int i5 = i4 - i3;
            byte[] bArr2 = this.f76169d;
            int length = bArr2.length;
            int i6 = this.f76170e;
            if (length < i6 + i5) {
                this.f76169d = Arrays.copyOf(bArr2, (i6 + i5) * 2);
            }
            System.arraycopy(bArr, i3, this.f76169d, this.f76170e, i5);
            this.f76170e += i5;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m69924b(int i3) {
        if (!this.f76167b) {
            return false;
        }
        this.f76170e -= i3;
        this.f76167b = false;
        this.f76168c = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m69925c() {
        return this.f76168c;
    }

    /* JADX INFO: renamed from: d */
    public void m69926d() {
        this.f76167b = false;
        this.f76168c = false;
    }

    /* JADX INFO: renamed from: e */
    public void m69927e(int i3) {
        Assertions.m73588g(!this.f76167b);
        boolean z2 = i3 == this.f76166a;
        this.f76167b = z2;
        if (z2) {
            this.f76170e = 3;
            this.f76168c = false;
        }
    }
}
