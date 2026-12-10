package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.util.Base64;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.X8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9070X8 implements InterfaceC8078Gz {
    public static byte[] A03;
    public static String[] A04 = {"Ne7ZKUe", "PSO0U5rzFo7bmFbA9aIaTCLs4C45Ec76", "n2YcQoEvp", "A0Q5ZUOPoOCVUrviysnzG", "zb5q8BZfDBvmVPM7uFOoyQTMVCraB8xF", "52iGK0t26yzfPfzglwEyvTsLNRy5L", "Ycsm2ZrfC0lohk9KjHhsrMWfSuRqw1L2", "37ez3Sl1APBPbLkl98B7sVpsTL4MR"};
    public int A00;
    public C8082H3 A01;
    public byte[] A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Ascii.f52493VT, 115, 42, 41, 59, 45, 126, 124, 89, 110, 110, 115, 110, 60, 107, 116, 117, 112, 121, 60, 108, 125, 110, 111, 117, 114, 123, 60, 94, 125, 111, 121, 42, 40, 60, 121, 114, Ascii.DEL, 115, 120, 121, 120, 60, 111, 104, 110, 117, 114, 123, 38, 60, 2, 4, 122, Ascii.SYN, 4, Ascii.DC4, Ascii.f52488RS, Ascii.f52488RS, 69, 126, 117, 104, 96, 117, 115, 100, 117, 116, 48, 69, 66, 89, 48, 118, Ascii.DEL, 98, 125, 113, 100, 42, 48, 88, 99, 126, 120, 125, 125, 98, Ascii.DEL, 121, 104, 105, 45, 126, 110, 101, 104, 96, 104, 55, 45, 118, 115, 102, 115};
    }

    static {
        A01();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final Uri A8c() {
        if (this.A01 == null) {
            return null;
        }
        C8082H3 c8082h3 = this.A01;
        if (A04[0].length() == 15) {
            throw new RuntimeException();
        }
        A04[2] = "GK7vJTRqbjO3";
        return c8082h3.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final long AEE(C8082H3 c8082h3) throws IOException {
        this.A01 = c8082h3;
        Uri uri = c8082h3.A04;
        String scheme = uri.getScheme();
        if (A00(102, 4, 94).equals(scheme)) {
            String[] uriParts = AbstractC8161IK.A0l(uri.getSchemeSpecificPart(), A00(0, 1, 107));
            if (uriParts.length == 2) {
                String str = uriParts[1];
                String dataString = uriParts[0];
                if (dataString.contains(A00(1, 7, 4))) {
                    try {
                        this.A02 = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e3) {
                        String scheme2 = A00(8, 43, 80) + str;
                        throw new C7670A0(scheme2, e3);
                    }
                } else {
                    this.A02 = URLDecoder.decode(str, A00(51, 8, 27)).getBytes();
                }
                return this.A02.length;
            }
            String scheme3 = A00(59, 23, 92) + uri;
            throw new C7670A0(scheme3);
        }
        String scheme4 = A00(82, 20, 65) + scheme;
        throw new C7670A0(scheme4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final void close() throws IOException {
        this.A01 = null;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int length = this.A02.length;
        if (A04[2].length() == 11) {
            throw new RuntimeException();
        }
        A04[0] = "UkFdkMsPJijR7VnNGK8H6arT";
        int i5 = length - this.A00;
        if (i5 == 0) {
            return -1;
        }
        int iMin = Math.min(i4, i5);
        byte[] bArr2 = this.A02;
        int remainingBytes = this.A00;
        System.arraycopy(bArr2, remainingBytes, bArr, i3, iMin);
        int remainingBytes2 = this.A00;
        this.A00 = remainingBytes2 + iMin;
        return iMin;
    }
}
