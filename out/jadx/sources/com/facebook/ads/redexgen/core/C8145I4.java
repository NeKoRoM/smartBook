package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.I4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8145I4 {
    public static byte[] A03;
    public static String[] A04 = {"BUPkySTcvyKGzFoXb8xNfxJs2vcj6SI6", "", "9t9QVMNm", "OEPmW7llGTv5RugeZAnT8CJpnv71Deb6", "l81c8yE1UXyvzPuTPm0IGIR5VvYUnp6F", "GkKhWAhOLudlAi1KBbGzOYTYZtsrVTXq", "47Bu8gqHgcKZB6yF", "qEfz1IOL"};
    public byte[] A00;
    public int A01;
    public int A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Ascii.f52493VT, 48, 56, 35, 46, 43, 38, -30, Ascii.ETB, Ascii.SYN, 8, -17, -6, -30, 53, 39, 51, 55, 39, 48, 37, 39, -30, 37, 49, 48, 54, 43, 48, 55, 35, 54, 43, 49, 48, -30, 36, 59, 54, 39, -4, -30, -52, -15, -7, -28, -17, -20, -25, -93, -40, -41, -55, -80, -69, -93, -10, -24, -12, -8, -24, -15, -26, -24, -93, -23, -20, -11, -10, -9, -93, -27, -4, -9, -24, -67, -93, -12, Ascii.f52489SI, Ascii.DLE, -64, 2, 9, Ascii.DC4, -64, Ascii.f52490SO, Ascii.f52489SI, Ascii.DC4, -64, Ascii.SUB, 5, Ascii.DC2, Ascii.f52489SI, -38, -64, -24, -25, -39, -64, -53};
    }

    static {
        A01();
    }

    public C8145I4() {
    }

    public C8145I4(int i3) {
        this.A00 = new byte[i3];
        this.A01 = i3;
    }

    public C8145I4(byte[] bArr) {
        this.A00 = bArr;
        this.A01 = bArr.length;
    }

    public C8145I4(byte[] bArr, int i3) {
        this.A00 = bArr;
        this.A01 = i3;
    }

    public final char A02() {
        return (char) (((this.A00[this.A02] & 255) << 8) | (this.A00[this.A02 + 1] & 255));
    }

    public final double A03() {
        return Double.longBitsToDouble(A0L());
    }

    public final int A04() {
        return this.A01 - this.A02;
    }

    public final int A05() {
        if (this.A00 == null) {
            return 0;
        }
        return this.A00.length;
    }

    public final int A06() {
        return this.A02;
    }

    public final int A07() {
        return this.A01;
    }

    public final int A08() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        int i4 = (bArr[i3] & 255) << 24;
        byte[] bArr2 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        int i6 = i4 | ((bArr2[i5] & 255) << 16);
        byte[] bArr3 = this.A00;
        int i7 = this.A02;
        this.A02 = i7 + 1;
        int i8 = i6 | ((bArr3[i7] & 255) << 8);
        byte[] bArr4 = this.A00;
        int i9 = this.A02;
        this.A02 = i9 + 1;
        return i8 | (bArr4[i9] & 255);
    }

    public final int A09() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        int i4 = ((bArr[i3] & 255) << 24) >> 8;
        byte[] bArr2 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        int i6 = i4 | ((bArr2[i5] & 255) << 8);
        byte[] bArr3 = this.A00;
        int i7 = this.A02;
        this.A02 = i7 + 1;
        return i6 | (bArr3[i7] & 255);
    }

    public final int A0A() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        int i4 = bArr[i3] & 255;
        byte[] bArr2 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        int i6 = i4 | ((bArr2[i5] & 255) << 8);
        byte[] bArr3 = this.A00;
        int i7 = this.A02;
        this.A02 = i7 + 1;
        int i8 = i6 | ((bArr3[i7] & 255) << 16);
        byte[] bArr4 = this.A00;
        int i9 = this.A02;
        this.A02 = i9 + 1;
        return i8 | ((bArr4[i9] & 255) << 24);
    }

    public final int A0B() {
        int iA0A = A0A();
        if (iA0A >= 0) {
            return iA0A;
        }
        throw new IllegalStateException(A00(77, 18, 70) + iA0A);
    }

    public final int A0C() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        int i4 = bArr[i3] & 255;
        byte[] bArr2 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        return i4 | ((bArr2[i5] & 255) << 8);
    }

    public final int A0D() {
        int b3 = A0E();
        int b4 = A0E();
        int b5 = A0E();
        int b6 = A0E();
        int b7 = (b3 << 21) | (b4 << 14);
        int b8 = b5 << 7;
        return b7 | b8 | b6;
    }

    public final int A0E() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        return bArr[i3] & 255;
    }

    public final int A0F() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        int i4 = (bArr[i3] & 255) << 8;
        byte[] bArr2 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        int i6 = i4 | (bArr2[i5] & 255);
        int result = this.A02;
        this.A02 = result + 2;
        return i6;
    }

    public final int A0G() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        int i4 = (bArr[i3] & 255) << 16;
        byte[] bArr2 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        int i6 = i4 | ((bArr2[i5] & 255) << 8);
        byte[] bArr3 = this.A00;
        int i7 = this.A02;
        this.A02 = i7 + 1;
        return i6 | (bArr3[i7] & 255);
    }

    public final int A0H() {
        int iA08 = A08();
        if (iA08 >= 0) {
            return iA08;
        }
        throw new IllegalStateException(A00(77, 18, 70) + iA08);
    }

    public final int A0I() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        int i4 = (bArr[i3] & 255) << 8;
        byte[] bArr2 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        return i4 | (bArr2[i5] & 255);
    }

    public final long A0J() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        long j3 = ((long) bArr[i3]) & 255;
        byte[] bArr2 = this.A00;
        int i4 = this.A02;
        this.A02 = i4 + 1;
        long j4 = j3 | ((((long) bArr2[i4]) & 255) << 8);
        byte[] bArr3 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        long j5 = j4 | ((((long) bArr3[i5]) & 255) << 16);
        byte[] bArr4 = this.A00;
        int i6 = this.A02;
        this.A02 = i6 + 1;
        long j6 = j5 | ((((long) bArr4[i6]) & 255) << 24);
        byte[] bArr5 = this.A00;
        int i7 = this.A02;
        this.A02 = i7 + 1;
        long j7 = j6 | ((((long) bArr5[i7]) & 255) << 32);
        byte[] bArr6 = this.A00;
        int i8 = this.A02;
        this.A02 = i8 + 1;
        long j8 = j7 | ((((long) bArr6[i8]) & 255) << 40);
        byte[] bArr7 = this.A00;
        int i9 = this.A02;
        this.A02 = i9 + 1;
        long j9 = j8 | ((((long) bArr7[i9]) & 255) << 48);
        byte[] bArr8 = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        return j9 | ((255 & ((long) bArr8[i10])) << 56);
    }

    public final long A0K() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        long j3 = ((long) bArr[i3]) & 255;
        byte[] bArr2 = this.A00;
        int i4 = this.A02;
        this.A02 = i4 + 1;
        long j4 = j3 | ((((long) bArr2[i4]) & 255) << 8);
        byte[] bArr3 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        long j5 = j4 | ((((long) bArr3[i5]) & 255) << 16);
        byte[] bArr4 = this.A00;
        int i6 = this.A02;
        this.A02 = i6 + 1;
        return j5 | ((255 & ((long) bArr4[i6])) << 24);
    }

    public final long A0L() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        long j3 = (((long) bArr[i3]) & 255) << 56;
        byte[] bArr2 = this.A00;
        int i4 = this.A02;
        this.A02 = i4 + 1;
        long j4 = j3 | ((((long) bArr2[i4]) & 255) << 48);
        byte[] bArr3 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        long j5 = j4 | ((((long) bArr3[i5]) & 255) << 40);
        byte[] bArr4 = this.A00;
        int i6 = this.A02;
        this.A02 = i6 + 1;
        long j6 = j5 | ((((long) bArr4[i6]) & 255) << 32);
        byte[] bArr5 = this.A00;
        int i7 = this.A02;
        this.A02 = i7 + 1;
        long j7 = j6 | ((((long) bArr5[i7]) & 255) << 24);
        byte[] bArr6 = this.A00;
        int i8 = this.A02;
        this.A02 = i8 + 1;
        long j8 = j7 | ((((long) bArr6[i8]) & 255) << 16);
        byte[] bArr7 = this.A00;
        int i9 = this.A02;
        this.A02 = i9 + 1;
        long j9 = j8 | ((((long) bArr7[i9]) & 255) << 8);
        byte[] bArr8 = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        return j9 | (255 & ((long) bArr8[i10]));
    }

    public final long A0M() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        long j3 = (((long) bArr[i3]) & 255) << 24;
        byte[] bArr2 = this.A00;
        int i4 = this.A02;
        this.A02 = i4 + 1;
        long j4 = j3 | ((((long) bArr2[i4]) & 255) << 16);
        byte[] bArr3 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        long j5 = j4 | ((((long) bArr3[i5]) & 255) << 8);
        byte[] bArr4 = this.A00;
        int i6 = this.A02;
        this.A02 = i6 + 1;
        return j5 | (255 & ((long) bArr4[i6]));
    }

    public final long A0N() {
        long jA0L = A0L();
        if (jA0L >= 0) {
            return jA0L;
        }
        throw new IllegalStateException(A00(77, 18, 70) + jA0L);
    }

    public final long A0O() {
        byte b3;
        int i3 = 0;
        byte[] bArr = this.A00;
        int length = this.A02;
        long j3 = bArr[length];
        for (int i4 = 7; i4 >= 0; i4--) {
            int length2 = 1 << i4;
            long j4 = ((long) length2) & j3;
            String[] strArr = A04;
            String str = strArr[3];
            String str2 = strArr[0];
            int iCharAt = str.charAt(13);
            int length3 = str2.charAt(13);
            if (iCharAt == length3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[2] = "8vK315ay";
            strArr2[7] = "jAQDKlNg";
            if (j4 == 0) {
                if (i4 < 6) {
                    int length4 = 1 << i4;
                    j3 &= (long) (length4 - 1);
                    i3 = 7 - i4;
                    break;
                }
                if (i4 != 7) {
                    break;
                }
                i3 = 1;
                break;
            }
        }
        if (i3 != 0) {
            for (int x2 = 1; x2 < i3; x2++) {
                byte[] bArr2 = this.A00;
                if (A04[4].charAt(3) != 'S') {
                    A04[1] = "x";
                    int length5 = this.A02;
                    b3 = bArr2[length5 + x2];
                    if ((b3 & 192) == 128) {
                        int length6 = b3 & Utf8.REPLACEMENT_BYTE;
                        j3 = (j3 << 6) | ((long) length6);
                    } else {
                        throw new NumberFormatException(A00(0, 42, 104) + j3);
                    }
                } else {
                    A04[5] = "n5PcJgzDrPqbI2Nld6vWULHVZbuOfTZA";
                    int length7 = this.A02;
                    b3 = bArr2[length7 + x2];
                    if ((b3 & 192) == 92) {
                        int length8 = b3 & Utf8.REPLACEMENT_BYTE;
                        j3 = (j3 << 6) | ((long) length8);
                    } else {
                        throw new NumberFormatException(A00(0, 42, 104) + j3);
                    }
                }
            }
            int length9 = this.A02;
            this.A02 = length9 + i3;
            return j3;
        }
        throw new NumberFormatException(A00(42, 35, 41) + j3);
    }

    public final String A0P() {
        if (A04() == 0) {
            return null;
        }
        int i3 = this.A02;
        while (i3 < lineLimit) {
            int lineLimit = this.A00[i3];
            if (AbstractC8161IK.A0d(lineLimit)) {
                break;
            }
            i3++;
        }
        int lineLimit2 = this.A02;
        if (i3 - lineLimit2 >= 3) {
            byte[] bArr = this.A00;
            int lineLimit3 = this.A02;
            if (bArr[lineLimit3] == -17) {
                byte[] bArr2 = this.A00;
                int lineLimit4 = this.A02;
                if (bArr2[lineLimit4 + 1] == -69) {
                    byte[] bArr3 = this.A00;
                    int lineLimit5 = this.A02;
                    if (bArr3[lineLimit5 + 2] == -65) {
                        int lineLimit6 = this.A02;
                        this.A02 = lineLimit6 + 3;
                    }
                }
            }
        }
        byte[] bArr4 = this.A00;
        if (A04[6].length() == 17) {
            throw new RuntimeException();
        }
        A04[5] = "0OPZ9wXiOG88J5thRDM8zE849EKoF2PW";
        int i4 = this.A02;
        int lineLimit7 = this.A02;
        String strA0R = AbstractC8161IK.A0R(bArr4, i4, i3 - lineLimit7);
        this.A02 = i3;
        int i5 = this.A02;
        int lineLimit8 = this.A01;
        if (i5 == lineLimit8) {
            return strA0R;
        }
        byte[] bArr5 = this.A00;
        int lineLimit9 = this.A02;
        if (bArr5[lineLimit9] == 13) {
            int lineLimit10 = this.A02;
            this.A02 = lineLimit10 + 1;
            int i6 = this.A02;
            int lineLimit11 = this.A01;
            if (i6 == lineLimit11) {
                return strA0R;
            }
        }
        byte[] bArr6 = this.A00;
        int lineLimit12 = this.A02;
        if (bArr6[lineLimit12] == 10) {
            int lineLimit13 = this.A02;
            this.A02 = lineLimit13 + 1;
        }
        return strA0R;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    public final String A0Q() {
        if (A04() == 0) {
            return null;
        }
        int i3 = this.A02;
        while (true) {
            int i4 = this.A01;
            if (A04[4].charAt(3) == 'S') {
                throw new RuntimeException();
            }
            A04[6] = "7q14VOks0nwB3sOQXz";
            if (i3 >= i4) {
                break;
            }
            int stringLimit = this.A00[i3];
            if (stringLimit == 0) {
                break;
            }
            i3++;
        }
        byte[] bArr = this.A00;
        int i5 = this.A02;
        int stringLimit2 = this.A02;
        String strA0R = AbstractC8161IK.A0R(bArr, i5, i3 - stringLimit2);
        this.A02 = i3;
        int i6 = this.A02;
        if (A04[1].length() != 11) {
            A04[1] = "UHIahekmnsnG1d53o8blPpYvLvDdhHQg";
            int stringLimit3 = this.A01;
            if (i6 < stringLimit3) {
                int stringLimit4 = this.A02;
                this.A02 = stringLimit4 + 1;
            }
        } else {
            int stringLimit5 = this.A01;
            if (i6 < stringLimit5) {
                int stringLimit6 = this.A02;
                this.A02 = stringLimit6 + 1;
            }
        }
        return strA0R;
    }

    public final String A0R(int i3) {
        if (i3 == 0) {
            return A00(0, 0, InterfaceC13347c3.d.b.f99518i);
        }
        int i4 = i3;
        int stringLength = this.A02;
        int lastIndex = (stringLength + i3) - 1;
        int stringLength2 = this.A01;
        if (lastIndex < stringLength2) {
            int stringLength3 = this.A00[lastIndex];
            if (stringLength3 == 0) {
                i4--;
            }
        }
        byte[] bArr = this.A00;
        int stringLength4 = this.A02;
        String strA0R = AbstractC8161IK.A0R(bArr, stringLength4, i4);
        int stringLength5 = this.A02;
        this.A02 = stringLength5 + i3;
        return strA0R;
    }

    public final String A0S(int i3) {
        return A0T(i3, Charset.forName(A00(95, 5, 57)));
    }

    public final String A0T(int i3, Charset charset) {
        String str = new String(this.A00, this.A02, i3, charset);
        this.A02 += i3;
        return str;
    }

    public final short A0U() {
        byte[] bArr = this.A00;
        int i3 = this.A02;
        this.A02 = i3 + 1;
        int i4 = (bArr[i3] & 255) << 8;
        byte[] bArr2 = this.A00;
        int i5 = this.A02;
        this.A02 = i5 + 1;
        return (short) (i4 | (bArr2[i5] & 255));
    }

    public final void A0V() {
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0W(int i3) {
        A0b(A05() < i3 ? new byte[i3] : this.A00, i3);
    }

    public final void A0X(int i3) {
        AbstractC8120Hf.A03(i3 >= 0 && i3 <= this.A00.length);
        this.A01 = i3;
    }

    public final void A0Y(int i3) {
        AbstractC8120Hf.A03(i3 >= 0 && i3 <= this.A01);
        this.A02 = i3;
    }

    public final void A0Z(int i3) {
        A0Y(this.A02 + i3);
    }

    public final void A0a(C8144I3 c8144i3, int i3) {
        A0c(c8144i3.A00, 0, i3);
        c8144i3.A07(0);
    }

    public final void A0b(byte[] bArr, int i3) {
        this.A00 = bArr;
        this.A01 = i3;
        this.A02 = 0;
    }

    public final void A0c(byte[] bArr, int i3, int i4) {
        System.arraycopy(this.A00, this.A02, bArr, i3, i4);
        this.A02 += i4;
    }
}
