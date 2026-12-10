package com.yandex.mobile.ads.impl;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cx */
/* JADX INFO: loaded from: classes2.dex */
public final class C21435cx implements h40 {

    /* JADX INFO: renamed from: b */
    private final InterfaceC21369bt f151173b;

    /* JADX INFO: renamed from: c */
    private final long f151174c;

    /* JADX INFO: renamed from: d */
    private long f151175d;

    /* JADX INFO: renamed from: f */
    private int f151177f;

    /* JADX INFO: renamed from: g */
    private int f151178g;

    /* JADX INFO: renamed from: e */
    private byte[] f151176e = new byte[65536];

    /* JADX INFO: renamed from: a */
    private final byte[] f151172a = new byte[4096];

    static {
        b30.m134178a("goog.exo.extractor");
    }

    public C21435cx(InterfaceC21568et interfaceC21568et, long j3, long j4) {
        this.f151173b = interfaceC21568et;
        this.f151175d = j3;
        this.f151174c = j4;
    }

    /* JADX INFO: renamed from: a */
    private int m135095a(byte[] bArr, int i3, int i4, int i5, boolean z2) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i6 = this.f151173b.read(bArr, i3 + i5, i4 - i5);
        if (i6 != -1) {
            return i5 + i6;
        }
        if (i5 == 0 && z2) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: d */
    private void m135096d(int i3) {
        int i4 = this.f151178g - i3;
        this.f151178g = i4;
        this.f151177f = 0;
        byte[] bArr = this.f151176e;
        byte[] bArr2 = i4 < bArr.length - 524288 ? new byte[65536 + i4] : bArr;
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        this.f151176e = bArr2;
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: a */
    public final long mo135097a() {
        return this.f151175d;
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: a */
    public final void mo135098a(int i3) throws IOException {
        int iMin = Math.min(this.f151178g, i3);
        m135096d(iMin);
        int iM135095a = iMin;
        while (iM135095a < i3 && iM135095a != -1) {
            iM135095a = m135095a(this.f151172a, -iM135095a, Math.min(i3, this.f151172a.length + iM135095a), iM135095a, false);
        }
        if (iM135095a != -1) {
            this.f151175d += (long) iM135095a;
        }
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: a */
    public final void mo135099a(byte[] bArr, int i3, int i4) throws IOException {
        mo135105b(bArr, i3, i4, false);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m135100a(boolean z2, int i3) throws IOException {
        int i4 = this.f151177f + i3;
        byte[] bArr = this.f151176e;
        if (i4 > bArr.length) {
            int i5 = u12.f159069a;
            this.f151176e = Arrays.copyOf(this.f151176e, Math.max(65536 + i4, Math.min(bArr.length * 2, i4 + 524288)));
        }
        int iM135095a = this.f151178g - this.f151177f;
        while (iM135095a < i3) {
            iM135095a = m135095a(this.f151176e, this.f151177f, i3, iM135095a, z2);
            if (iM135095a == -1) {
                return false;
            }
            this.f151178g = this.f151177f + iM135095a;
        }
        this.f151177f += i3;
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: a */
    public final boolean mo135101a(byte[] bArr, int i3, int i4, boolean z2) throws IOException {
        int iM135095a;
        int i5 = this.f151178g;
        if (i5 == 0) {
            iM135095a = 0;
        } else {
            int iMin = Math.min(i5, i4);
            System.arraycopy(this.f151176e, 0, bArr, i3, iMin);
            m135096d(iMin);
            iM135095a = iMin;
        }
        while (iM135095a < i4 && iM135095a != -1) {
            iM135095a = m135095a(bArr, i3, i4, iM135095a, z2);
        }
        if (iM135095a != -1) {
            this.f151175d += (long) iM135095a;
        }
        return iM135095a != -1;
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: b */
    public final long mo135102b() {
        return this.f151174c;
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: b */
    public final void mo135103b(int i3) throws IOException {
        m135100a(false, i3);
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: b */
    public final void mo135104b(byte[] bArr, int i3, int i4) throws IOException {
        mo135101a(bArr, i3, i4, false);
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: b */
    public final boolean mo135105b(byte[] bArr, int i3, int i4, boolean z2) throws IOException {
        if (!m135100a(z2, i4)) {
            return false;
        }
        System.arraycopy(this.f151176e, this.f151177f - i4, bArr, i3, i4);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final int m135106c(int i3) throws IOException {
        int iMin = Math.min(this.f151178g, i3);
        m135096d(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f151172a;
            iMin = m135095a(bArr, 0, Math.min(i3, bArr.length), 0, true);
        }
        if (iMin != -1) {
            this.f151175d += (long) iMin;
        }
        return iMin;
    }

    /* JADX INFO: renamed from: c */
    public final int m135107c(byte[] bArr, int i3, int i4) throws IOException {
        int iMin;
        int i5 = this.f151177f + i4;
        byte[] bArr2 = this.f151176e;
        if (i5 > bArr2.length) {
            int i6 = u12.f159069a;
            this.f151176e = Arrays.copyOf(this.f151176e, Math.max(65536 + i5, Math.min(bArr2.length * 2, i5 + 524288)));
        }
        int i7 = this.f151178g;
        int i8 = this.f151177f;
        int i9 = i7 - i8;
        if (i9 == 0) {
            iMin = m135095a(this.f151176e, i8, i4, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f151178g += iMin;
        } else {
            iMin = Math.min(i4, i9);
        }
        System.arraycopy(this.f151176e, this.f151177f, bArr, i3, iMin);
        this.f151177f += iMin;
        return iMin;
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: c */
    public final void mo135108c() {
        this.f151177f = 0;
    }

    @Override // com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: d */
    public final long mo135109d() {
        return this.f151175d + ((long) this.f151177f);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.f151178g;
        int iM135095a = 0;
        if (i5 != 0) {
            int iMin = Math.min(i5, i4);
            System.arraycopy(this.f151176e, 0, bArr, i3, iMin);
            m135096d(iMin);
            iM135095a = iMin;
        }
        if (iM135095a == 0) {
            iM135095a = m135095a(bArr, i3, i4, 0, true);
        }
        if (iM135095a != -1) {
            this.f151175d += (long) iM135095a;
        }
        return iM135095a;
    }
}
