package net.lingala.zip4j.crypto.PBKDF2;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes13.dex */
public class PBKDF2Engine {

    /* JADX INFO: renamed from: a */
    protected PBKDF2Parameters f183560a;

    /* JADX INFO: renamed from: b */
    protected PRF f183561b = null;

    public PBKDF2Engine(PBKDF2Parameters pBKDF2Parameters) {
        this.f183560a = pBKDF2Parameters;
    }

    /* JADX INFO: renamed from: a */
    protected void m161223a(byte[] bArr, int i3, int i4) {
        bArr[i3] = (byte) (i4 / 16777216);
        bArr[i3 + 1] = (byte) (i4 / 65536);
        bArr[i3 + 2] = (byte) (i4 / 256);
        bArr[i3 + 3] = (byte) i4;
    }

    /* JADX INFO: renamed from: b */
    protected byte[] m161224b(PRF prf, byte[] bArr, int i3, int i4) {
        byte[] bArr2 = bArr == null ? new byte[0] : bArr;
        int iMo161218a = prf.mo161218a();
        int iM161227e = m161227e(i4, iMo161218a);
        int i5 = i4 - ((iM161227e - 1) * iMo161218a);
        byte[] bArr3 = new byte[iM161227e * iMo161218a];
        int i6 = 0;
        for (int i7 = 1; i7 <= iM161227e; i7++) {
            m161225c(bArr3, i6, prf, bArr2, i3, i7);
            i6 += iMo161218a;
        }
        if (i5 >= iMo161218a) {
            return bArr3;
        }
        byte[] bArr4 = new byte[i4];
        System.arraycopy(bArr3, 0, bArr4, 0, i4);
        return bArr4;
    }

    /* JADX INFO: renamed from: c */
    protected void m161225c(byte[] bArr, int i3, PRF prf, byte[] bArr2, int i4, int i5) {
        int iMo161218a = prf.mo161218a();
        byte[] bArr3 = new byte[iMo161218a];
        byte[] bArrMo161220c = new byte[bArr2.length + 4];
        System.arraycopy(bArr2, 0, bArrMo161220c, 0, bArr2.length);
        m161223a(bArrMo161220c, bArr2.length, i5);
        for (int i6 = 0; i6 < i4; i6++) {
            bArrMo161220c = prf.mo161220c(bArrMo161220c);
            m161229g(bArr3, bArrMo161220c);
        }
        System.arraycopy(bArr3, 0, bArr, i3, iMo161218a);
    }

    /* JADX INFO: renamed from: d */
    protected void m161226d(byte[] bArr) {
        if (this.f183561b == null) {
            this.f183561b = new MacBasedPRF(this.f183560a.m161230a());
        }
        this.f183561b.mo161219b(bArr);
    }

    /* JADX INFO: renamed from: e */
    protected int m161227e(int i3, int i4) {
        return (i3 / i4) + (i3 % i4 > 0 ? 1 : 0);
    }

    /* JADX INFO: renamed from: f */
    public byte[] m161228f(String str, int i3) {
        String strM161231b = this.f183560a.m161231b();
        if (str == null) {
            str = "";
        }
        try {
            m161226d(strM161231b == null ? str.getBytes() : str.getBytes(strM161231b));
            if (i3 == 0) {
                i3 = this.f183561b.mo161218a();
            }
            return m161224b(this.f183561b, this.f183560a.m161233d(), this.f183560a.m161232c(), i3);
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: g */
    protected void m161229g(byte[] bArr, byte[] bArr2) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ bArr2[i3]);
        }
    }
}
