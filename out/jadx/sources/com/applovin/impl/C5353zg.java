package com.applovin.impl;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.applovin.impl.zg */
/* JADX INFO: loaded from: classes3.dex */
public final class C5353zg {

    /* JADX INFO: renamed from: a */
    public byte[] f60903a;

    /* JADX INFO: renamed from: b */
    private int f60904b;

    /* JADX INFO: renamed from: c */
    private int f60905c;

    /* JADX INFO: renamed from: d */
    private int f60906d;

    public C5353zg() {
        this.f60903a = AbstractC5288xp.f60492f;
    }

    public C5353zg(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C5353zg(byte[] bArr, int i3) {
        this.f60903a = bArr;
        this.f60906d = i3;
    }

    /* JADX INFO: renamed from: a */
    private void m54468a() {
        int i3;
        int i4 = this.f60904b;
        AbstractC4198b1.m46369b(i4 >= 0 && (i4 < (i3 = this.f60906d) || (i4 == i3 && this.f60905c == 0)));
    }

    /* JADX INFO: renamed from: a */
    public int m54469a(int i3) {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        this.f60905c += i3;
        int i5 = 0;
        while (true) {
            i4 = this.f60905c;
            if (i4 <= 8) {
                break;
            }
            int i6 = i4 - 8;
            this.f60905c = i6;
            byte[] bArr = this.f60903a;
            int i7 = this.f60904b;
            this.f60904b = i7 + 1;
            i5 |= (bArr[i7] & 255) << i6;
        }
        byte[] bArr2 = this.f60903a;
        int i8 = this.f60904b;
        int i9 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i8] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.f60905c = 0;
            this.f60904b = i8 + 1;
        }
        m54468a();
        return i9;
    }

    /* JADX INFO: renamed from: a */
    public String m54470a(int i3, Charset charset) {
        byte[] bArr = new byte[i3];
        m54478b(bArr, 0, i3);
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: a */
    public void m54471a(int i3, int i4) {
        if (i4 < 32) {
            i3 &= (1 << i4) - 1;
        }
        int iMin = Math.min(8 - this.f60905c, i4);
        int i5 = this.f60905c;
        int i6 = (8 - i5) - iMin;
        byte[] bArr = this.f60903a;
        int i7 = this.f60904b;
        byte b3 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr[i7]);
        bArr[i7] = b3;
        int i8 = i4 - iMin;
        bArr[i7] = (byte) (b3 | ((i3 >>> i8) << i6));
        int i9 = i7 + 1;
        while (i8 > 8) {
            this.f60903a[i9] = (byte) (i3 >>> (i8 - 8));
            i8 -= 8;
            i9++;
        }
        int i10 = 8 - i8;
        byte[] bArr2 = this.f60903a;
        byte b4 = (byte) (bArr2[i9] & ((1 << i10) - 1));
        bArr2[i9] = b4;
        bArr2[i9] = (byte) (((i3 & ((1 << i8) - 1)) << i10) | b4);
        m54482d(i4);
        m54468a();
    }

    /* JADX INFO: renamed from: a */
    public void m54472a(C4177ah c4177ah) {
        m54474a(c4177ah.m46087c(), c4177ah.m46090e());
        m54480c(c4177ah.m46088d() * 8);
    }

    /* JADX INFO: renamed from: a */
    public void m54473a(byte[] bArr) {
        m54474a(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public void m54474a(byte[] bArr, int i3) {
        this.f60903a = bArr;
        this.f60904b = 0;
        this.f60905c = 0;
        this.f60906d = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m54475a(byte[] bArr, int i3, int i4) {
        int i5 = (i4 >> 3) + i3;
        while (i3 < i5) {
            byte[] bArr2 = this.f60903a;
            int i6 = this.f60904b;
            int i7 = i6 + 1;
            this.f60904b = i7;
            byte b3 = bArr2[i6];
            int i8 = this.f60905c;
            byte b4 = (byte) (b3 << i8);
            bArr[i3] = b4;
            bArr[i3] = (byte) (((255 & bArr2[i7]) >> (8 - i8)) | b4);
            i3++;
        }
        int i9 = i4 & 7;
        if (i9 == 0) {
            return;
        }
        byte b5 = (byte) (bArr[i5] & (255 >> i9));
        bArr[i5] = b5;
        int i10 = this.f60905c;
        if (i10 + i9 > 8) {
            byte[] bArr3 = this.f60903a;
            int i11 = this.f60904b;
            this.f60904b = i11 + 1;
            bArr[i5] = (byte) (b5 | ((bArr3[i11] & 255) << i10));
            this.f60905c = i10 - 8;
        }
        int i12 = this.f60905c + i9;
        this.f60905c = i12;
        byte[] bArr4 = this.f60903a;
        int i13 = this.f60904b;
        bArr[i5] = (byte) (((byte) (((255 & bArr4[i13]) >> (8 - i12)) << (8 - i9))) | bArr[i5]);
        if (i12 == 8) {
            this.f60905c = 0;
            this.f60904b = i13 + 1;
        }
        m54468a();
    }

    /* JADX INFO: renamed from: b */
    public int m54476b() {
        return ((this.f60906d - this.f60904b) * 8) - this.f60905c;
    }

    /* JADX INFO: renamed from: b */
    public long m54477b(int i3) {
        return i3 <= 32 ? AbstractC5288xp.m53996i(m54469a(i3)) : AbstractC5288xp.m53975c(m54469a(i3 - 32), m54469a(32));
    }

    /* JADX INFO: renamed from: b */
    public void m54478b(byte[] bArr, int i3, int i4) {
        AbstractC4198b1.m46369b(this.f60905c == 0);
        System.arraycopy(this.f60903a, this.f60904b, bArr, i3, i4);
        this.f60904b += i4;
        m54468a();
    }

    /* JADX INFO: renamed from: c */
    public void m54479c() {
        if (this.f60905c == 0) {
            return;
        }
        this.f60905c = 0;
        this.f60904b++;
        m54468a();
    }

    /* JADX INFO: renamed from: c */
    public void m54480c(int i3) {
        int i4 = i3 / 8;
        this.f60904b = i4;
        this.f60905c = i3 - (i4 * 8);
        m54468a();
    }

    /* JADX INFO: renamed from: d */
    public int m54481d() {
        AbstractC4198b1.m46369b(this.f60905c == 0);
        return this.f60904b;
    }

    /* JADX INFO: renamed from: d */
    public void m54482d(int i3) {
        int i4 = i3 / 8;
        int i5 = this.f60904b + i4;
        this.f60904b = i5;
        int i6 = this.f60905c + (i3 - (i4 * 8));
        this.f60905c = i6;
        if (i6 > 7) {
            this.f60904b = i5 + 1;
            this.f60905c = i6 - 8;
        }
        m54468a();
    }

    /* JADX INFO: renamed from: e */
    public int m54483e() {
        return (this.f60904b * 8) + this.f60905c;
    }

    /* JADX INFO: renamed from: e */
    public void m54484e(int i3) {
        AbstractC4198b1.m46369b(this.f60905c == 0);
        this.f60904b += i3;
        m54468a();
    }

    /* JADX INFO: renamed from: f */
    public boolean m54485f() {
        boolean z2 = (this.f60903a[this.f60904b] & (128 >> this.f60905c)) != 0;
        m54486g();
        return z2;
    }

    /* JADX INFO: renamed from: g */
    public void m54486g() {
        int i3 = this.f60905c + 1;
        this.f60905c = i3;
        if (i3 == 8) {
            this.f60905c = 0;
            this.f60904b++;
        }
        m54468a();
    }
}
