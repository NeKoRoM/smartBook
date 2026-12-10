package org.apache.commons.p422io.input.buffer;

import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public class CircularByteBuffer {

    /* JADX INFO: renamed from: a */
    private final byte[] f185087a;

    /* JADX INFO: renamed from: b */
    private int f185088b;

    /* JADX INFO: renamed from: c */
    private int f185089c;

    /* JADX INFO: renamed from: d */
    private int f185090d;

    /* JADX INFO: renamed from: a */
    public void m162823a(byte[] bArr, int i3, int i4) {
        Objects.requireNonNull(bArr, "Buffer");
        if (i3 < 0 || i3 >= bArr.length) {
            throw new IllegalArgumentException("Illegal offset: " + i3);
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("Illegal length: " + i4);
        }
        if (this.f185090d + i4 > this.f185087a.length) {
            throw new IllegalStateException("No space available");
        }
        for (int i5 = 0; i5 < i4; i5++) {
            byte[] bArr2 = this.f185087a;
            int i6 = this.f185089c;
            bArr2[i6] = bArr[i3 + i5];
            int i7 = i6 + 1;
            this.f185089c = i7;
            if (i7 == bArr2.length) {
                this.f185089c = 0;
            }
        }
        this.f185090d += i4;
    }

    /* JADX INFO: renamed from: b */
    public void m162824b() {
        this.f185088b = 0;
        this.f185089c = 0;
        this.f185090d = 0;
    }

    /* JADX INFO: renamed from: c */
    public int m162825c() {
        return this.f185090d;
    }

    /* JADX INFO: renamed from: d */
    public int m162826d() {
        return this.f185087a.length - this.f185090d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m162827e() {
        return this.f185090d > 0;
    }

    /* JADX INFO: renamed from: f */
    public byte m162828f() {
        int i3 = this.f185090d;
        if (i3 <= 0) {
            throw new IllegalStateException("No bytes available.");
        }
        byte[] bArr = this.f185087a;
        int i4 = this.f185088b;
        byte b3 = bArr[i4];
        this.f185090d = i3 - 1;
        int i5 = i4 + 1;
        this.f185088b = i5;
        if (i5 == bArr.length) {
            this.f185088b = 0;
        }
        return b3;
    }
}
