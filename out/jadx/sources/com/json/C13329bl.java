package com.json;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.bl */
/* JADX INFO: loaded from: classes4.dex */
public final class C13329bl {

    /* JADX INFO: renamed from: d */
    private static final byte[] f99420d = {-128, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    private b f99421a;

    /* JADX INFO: renamed from: b */
    private b f99422b;

    /* JADX INFO: renamed from: c */
    private int[] f99423c = new int[16];

    /* JADX INFO: renamed from: com.ironsource.bl$b */
    /* JADX INFO: loaded from: classes3.dex */
    private class b {

        /* JADX INFO: renamed from: a */
        private boolean f99424a;

        /* JADX INFO: renamed from: b */
        private int[] f99425b;

        /* JADX INFO: renamed from: c */
        private long f99426c;

        /* JADX INFO: renamed from: d */
        private byte[] f99427d;

        private b() {
            this.f99424a = true;
            this.f99425b = new int[4];
            this.f99427d = new byte[64];
            m93742a();
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ long m93741a(b bVar, long j3) {
            long j4 = bVar.f99426c + j3;
            bVar.f99426c = j4;
            return j4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m93742a() {
            int[] iArr = this.f99425b;
            iArr[0] = 1732584193;
            iArr[1] = -271733879;
            iArr[2] = -1732584194;
            iArr[3] = 271733878;
            this.f99426c = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m93750f(b bVar) {
            byte[] bArr = bVar.f99427d;
            byte[] bArr2 = this.f99427d;
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
            int[] iArr = bVar.f99425b;
            int[] iArr2 = this.f99425b;
            System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
            this.f99424a = bVar.f99424a;
            this.f99426c = bVar.f99426c;
        }
    }

    C13329bl() {
        this.f99421a = new b();
        this.f99422b = new b();
        m93740c();
    }

    /* JADX INFO: renamed from: a */
    private static int m93721a(int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = i3 + ((i5 & i4) | (i6 & (~i4))) + i7 + i9;
        return ((i10 >>> (32 - i8)) | (i10 << i8)) + i4;
    }

    /* JADX INFO: renamed from: a */
    public static String m93722a(String str) {
        C13329bl c13329bl = new C13329bl();
        c13329bl.m93737b(str);
        return c13329bl.m93736b();
    }

    /* JADX INFO: renamed from: a */
    private static String m93723a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b3 : bArr) {
            int i3 = b3 & 255;
            if (i3 < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toHexString(i3));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m93724a(b bVar, byte[] bArr, int i3, int i4) {
        int i5 = 0;
        this.f99422b.f99424a = false;
        if (i4 + i3 > bArr.length) {
            i4 = bArr.length - i3;
        }
        int i6 = ((int) (bVar.f99426c >>> 3)) & 63;
        b.m93741a(bVar, i4 << 3);
        int i7 = 64 - i6;
        if (i4 >= i7) {
            System.arraycopy(bArr, i3, bVar.f99427d, i6, i7);
            m93725a(bVar, m93728a(bVar.f99427d, 64, 0));
            while (i7 + 63 < i4) {
                m93725a(bVar, m93728a(bArr, 64, i7));
                i7 += 64;
            }
            i5 = i7;
            i6 = 0;
        }
        if (i5 < i4) {
            for (int i8 = i5; i8 < i4; i8++) {
                bVar.f99427d[(i6 + i8) - i5] = bArr[i8 + i3];
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m93725a(b bVar, int[] iArr) {
        int i3 = bVar.f99425b[0];
        int i4 = bVar.f99425b[1];
        int i5 = bVar.f99425b[2];
        int i6 = bVar.f99425b[3];
        int iM93721a = m93721a(i3, i4, i5, i6, iArr[0], 7, -680876936);
        int iM93721a2 = m93721a(i6, iM93721a, i4, i5, iArr[1], 12, -389564586);
        int iM93721a3 = m93721a(i5, iM93721a2, iM93721a, i4, iArr[2], 17, 606105819);
        int iM93721a4 = m93721a(i4, iM93721a3, iM93721a2, iM93721a, iArr[3], 22, -1044525330);
        int iM93721a5 = m93721a(iM93721a, iM93721a4, iM93721a3, iM93721a2, iArr[4], 7, -176418897);
        int iM93721a6 = m93721a(iM93721a2, iM93721a5, iM93721a4, iM93721a3, iArr[5], 12, 1200080426);
        int iM93721a7 = m93721a(iM93721a3, iM93721a6, iM93721a5, iM93721a4, iArr[6], 17, -1473231341);
        int iM93721a8 = m93721a(iM93721a4, iM93721a7, iM93721a6, iM93721a5, iArr[7], 22, -45705983);
        int iM93721a9 = m93721a(iM93721a5, iM93721a8, iM93721a7, iM93721a6, iArr[8], 7, 1770035416);
        int iM93721a10 = m93721a(iM93721a6, iM93721a9, iM93721a8, iM93721a7, iArr[9], 12, -1958414417);
        int iM93721a11 = m93721a(iM93721a7, iM93721a10, iM93721a9, iM93721a8, iArr[10], 17, -42063);
        int iM93721a12 = m93721a(iM93721a8, iM93721a11, iM93721a10, iM93721a9, iArr[11], 22, -1990404162);
        int iM93721a13 = m93721a(iM93721a9, iM93721a12, iM93721a11, iM93721a10, iArr[12], 7, 1804603682);
        int iM93721a14 = m93721a(iM93721a10, iM93721a13, iM93721a12, iM93721a11, iArr[13], 12, -40341101);
        int iM93721a15 = m93721a(iM93721a11, iM93721a14, iM93721a13, iM93721a12, iArr[14], 17, -1502002290);
        int iM93721a16 = m93721a(iM93721a12, iM93721a15, iM93721a14, iM93721a13, iArr[15], 22, 1236535329);
        int iM93729b = m93729b(iM93721a13, iM93721a16, iM93721a15, iM93721a14, iArr[1], 5, -165796510);
        int iM93729b2 = m93729b(iM93721a14, iM93729b, iM93721a16, iM93721a15, iArr[6], 9, -1069501632);
        int iM93729b3 = m93729b(iM93721a15, iM93729b2, iM93729b, iM93721a16, iArr[11], 14, 643717713);
        int iM93729b4 = m93729b(iM93721a16, iM93729b3, iM93729b2, iM93729b, iArr[0], 20, -373897302);
        int iM93729b5 = m93729b(iM93729b, iM93729b4, iM93729b3, iM93729b2, iArr[5], 5, -701558691);
        int iM93729b6 = m93729b(iM93729b2, iM93729b5, iM93729b4, iM93729b3, iArr[10], 9, 38016083);
        int iM93729b7 = m93729b(iM93729b3, iM93729b6, iM93729b5, iM93729b4, iArr[15], 14, -660478335);
        int iM93729b8 = m93729b(iM93729b4, iM93729b7, iM93729b6, iM93729b5, iArr[4], 20, -405537848);
        int iM93729b9 = m93729b(iM93729b5, iM93729b8, iM93729b7, iM93729b6, iArr[9], 5, 568446438);
        int iM93729b10 = m93729b(iM93729b6, iM93729b9, iM93729b8, iM93729b7, iArr[14], 9, -1019803690);
        int iM93729b11 = m93729b(iM93729b7, iM93729b10, iM93729b9, iM93729b8, iArr[3], 14, -187363961);
        int iM93729b12 = m93729b(iM93729b8, iM93729b11, iM93729b10, iM93729b9, iArr[8], 20, 1163531501);
        int iM93729b13 = m93729b(iM93729b9, iM93729b12, iM93729b11, iM93729b10, iArr[13], 5, -1444681467);
        int iM93729b14 = m93729b(iM93729b10, iM93729b13, iM93729b12, iM93729b11, iArr[2], 9, -51403784);
        int iM93729b15 = m93729b(iM93729b11, iM93729b14, iM93729b13, iM93729b12, iArr[7], 14, 1735328473);
        int iM93729b16 = m93729b(iM93729b12, iM93729b15, iM93729b14, iM93729b13, iArr[12], 20, -1926607734);
        int iM93730c = m93730c(iM93729b13, iM93729b16, iM93729b15, iM93729b14, iArr[5], 4, -378558);
        int iM93730c2 = m93730c(iM93729b14, iM93730c, iM93729b16, iM93729b15, iArr[8], 11, -2022574463);
        int iM93730c3 = m93730c(iM93729b15, iM93730c2, iM93730c, iM93729b16, iArr[11], 16, 1839030562);
        int iM93730c4 = m93730c(iM93729b16, iM93730c3, iM93730c2, iM93730c, iArr[14], 23, -35309556);
        int iM93730c5 = m93730c(iM93730c, iM93730c4, iM93730c3, iM93730c2, iArr[1], 4, -1530992060);
        int iM93730c6 = m93730c(iM93730c2, iM93730c5, iM93730c4, iM93730c3, iArr[4], 11, 1272893353);
        int iM93730c7 = m93730c(iM93730c3, iM93730c6, iM93730c5, iM93730c4, iArr[7], 16, -155497632);
        int iM93730c8 = m93730c(iM93730c4, iM93730c7, iM93730c6, iM93730c5, iArr[10], 23, -1094730640);
        int iM93730c9 = m93730c(iM93730c5, iM93730c8, iM93730c7, iM93730c6, iArr[13], 4, 681279174);
        int iM93730c10 = m93730c(iM93730c6, iM93730c9, iM93730c8, iM93730c7, iArr[0], 11, -358537222);
        int iM93730c11 = m93730c(iM93730c7, iM93730c10, iM93730c9, iM93730c8, iArr[3], 16, -722521979);
        int iM93730c12 = m93730c(iM93730c8, iM93730c11, iM93730c10, iM93730c9, iArr[6], 23, 76029189);
        int iM93730c13 = m93730c(iM93730c9, iM93730c12, iM93730c11, iM93730c10, iArr[9], 4, -640364487);
        int iM93730c14 = m93730c(iM93730c10, iM93730c13, iM93730c12, iM93730c11, iArr[12], 11, -421815835);
        int iM93730c15 = m93730c(iM93730c11, iM93730c14, iM93730c13, iM93730c12, iArr[15], 16, 530742520);
        int iM93730c16 = m93730c(iM93730c12, iM93730c15, iM93730c14, iM93730c13, iArr[2], 23, -995338651);
        int iM93731d = m93731d(iM93730c13, iM93730c16, iM93730c15, iM93730c14, iArr[0], 6, -198630844);
        int iM93731d2 = m93731d(iM93730c14, iM93731d, iM93730c16, iM93730c15, iArr[7], 10, 1126891415);
        int iM93731d3 = m93731d(iM93730c15, iM93731d2, iM93731d, iM93730c16, iArr[14], 15, -1416354905);
        int iM93731d4 = m93731d(iM93730c16, iM93731d3, iM93731d2, iM93731d, iArr[5], 21, -57434055);
        int iM93731d5 = m93731d(iM93731d, iM93731d4, iM93731d3, iM93731d2, iArr[12], 6, 1700485571);
        int iM93731d6 = m93731d(iM93731d2, iM93731d5, iM93731d4, iM93731d3, iArr[3], 10, -1894986606);
        int iM93731d7 = m93731d(iM93731d3, iM93731d6, iM93731d5, iM93731d4, iArr[10], 15, -1051523);
        int iM93731d8 = m93731d(iM93731d4, iM93731d7, iM93731d6, iM93731d5, iArr[1], 21, -2054922799);
        int iM93731d9 = m93731d(iM93731d5, iM93731d8, iM93731d7, iM93731d6, iArr[8], 6, 1873313359);
        int iM93731d10 = m93731d(iM93731d6, iM93731d9, iM93731d8, iM93731d7, iArr[15], 10, -30611744);
        int iM93731d11 = m93731d(iM93731d7, iM93731d10, iM93731d9, iM93731d8, iArr[6], 15, -1560198380);
        int iM93731d12 = m93731d(iM93731d8, iM93731d11, iM93731d10, iM93731d9, iArr[13], 21, 1309151649);
        int iM93731d13 = m93731d(iM93731d9, iM93731d12, iM93731d11, iM93731d10, iArr[4], 6, -145523070);
        int iM93731d14 = m93731d(iM93731d10, iM93731d13, iM93731d12, iM93731d11, iArr[11], 10, -1120210379);
        int iM93731d15 = m93731d(iM93731d11, iM93731d14, iM93731d13, iM93731d12, iArr[2], 15, 718787259);
        int iM93731d16 = m93731d(iM93731d12, iM93731d15, iM93731d14, iM93731d13, iArr[9], 21, -343485551);
        int[] iArr2 = bVar.f99425b;
        iArr2[0] = iArr2[0] + iM93731d13;
        int[] iArr3 = bVar.f99425b;
        iArr3[1] = iArr3[1] + iM93731d16;
        int[] iArr4 = bVar.f99425b;
        iArr4[2] = iArr4[2] + iM93731d15;
        int[] iArr5 = bVar.f99425b;
        iArr5[3] = iArr5[3] + iM93731d14;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m93726a(long j3) {
        return new byte[]{(byte) (j3 & 255), (byte) ((j3 >>> 8) & 255), (byte) ((j3 >>> 16) & 255), (byte) ((j3 >>> 24) & 255), (byte) ((j3 >>> 32) & 255), (byte) ((j3 >>> 40) & 255), (byte) ((j3 >>> 48) & 255), (byte) ((j3 >>> 56) & 255)};
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m93727a(int[] iArr, int i3) {
        byte[] bArr = new byte[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5 += 4) {
            int i6 = iArr[i4];
            bArr[i5] = (byte) (i6 & 255);
            bArr[i5 + 1] = (byte) ((i6 >>> 8) & 255);
            bArr[i5 + 2] = (byte) ((i6 >>> 16) & 255);
            bArr[i5 + 3] = (byte) ((i6 >>> 24) & 255);
            i4++;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    private int[] m93728a(byte[] bArr, int i3, int i4) {
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6 += 4) {
            this.f99423c[i5] = (bArr[i6 + i4] & 255) | ((bArr[(i6 + 1) + i4] & 255) << 8) | ((bArr[(i6 + 2) + i4] & 255) << 16) | ((bArr[(i6 + 3) + i4] & 255) << 24);
            i5++;
        }
        return this.f99423c;
    }

    /* JADX INFO: renamed from: b */
    private static int m93729b(int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = i3 + ((i5 & (~i6)) | (i4 & i6)) + i7 + i9;
        return ((i10 >>> (32 - i8)) | (i10 << i8)) + i4;
    }

    /* JADX INFO: renamed from: c */
    private static int m93730c(int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = i3 + ((i5 ^ i4) ^ i6) + i7 + i9;
        return ((i10 >>> (32 - i8)) | (i10 << i8)) + i4;
    }

    /* JADX INFO: renamed from: d */
    private static int m93731d(int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = i3 + (i5 ^ ((~i6) | i4)) + i7 + i9;
        return ((i10 >>> (32 - i8)) | (i10 << i8)) + i4;
    }

    /* JADX INFO: renamed from: a */
    public void m93732a(byte b3) {
        m93734a(new byte[]{b3}, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m93733a(String str, String str2) throws UnsupportedEncodingException {
        m93738b(str.getBytes(str2));
    }

    /* JADX INFO: renamed from: a */
    public void m93734a(byte[] bArr, int i3) {
        m93739b(bArr, 0, i3);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m93735a() {
        if (!this.f99422b.f99424a) {
            this.f99422b.m93750f(this.f99421a);
            long j3 = this.f99422b.f99426c;
            int i3 = (int) ((j3 >>> 3) & 63);
            m93724a(this.f99422b, f99420d, 0, i3 < 56 ? 56 - i3 : 120 - i3);
            m93724a(this.f99422b, m93726a(j3), 0, 8);
            this.f99422b.f99424a = true;
        }
        return m93727a(this.f99422b.f99425b, 16);
    }

    /* JADX INFO: renamed from: b */
    public String m93736b() {
        return m93723a(m93735a());
    }

    /* JADX INFO: renamed from: b */
    public void m93737b(String str) {
        m93738b(str.getBytes());
    }

    /* JADX INFO: renamed from: b */
    public void m93738b(byte[] bArr) {
        m93739b(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: b */
    public void m93739b(byte[] bArr, int i3, int i4) {
        m93724a(this.f99421a, bArr, i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public void m93740c() {
        this.f99421a.m93742a();
        this.f99422b.f99424a = false;
    }

    public String toString() {
        return m93736b();
    }
}
