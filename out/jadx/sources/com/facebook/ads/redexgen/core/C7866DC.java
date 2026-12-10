package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.List;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7866DC {
    public static byte[] A02;
    public static String[] A03 = {"bNHe44ulArk1xcRYAVyHtoGKVU", "QD", "aMTE8ODS1fB3wUoSeM6Q2gidKTvMoW4X", "4fY6lb", "", "aWVrp0mKdoUjEw5SYp1JNmLVN3TGGrgB", "smiAt4f5K0wNgaKDUiJHJwFhj8HF310X", "AdX7FICxySrq9cdTZMKXjUqVSoNzVC1J"};
    public final List<Format> A00;
    public final InterfaceC7801C9[] A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{116, 83, 75, 92, 81, 84, 89, Ascii.f52484GS, 94, 81, 82, 78, 88, 89, Ascii.f52484GS, 94, 92, 77, 73, 84, 82, 83, Ascii.f52484GS, 80, 84, 80, 88, Ascii.f52484GS, 73, 68, 77, 88, Ascii.f52484GS, 77, 79, 82, 75, 84, 89, 88, 89, 7, Ascii.f52484GS, 58, 43, 43, 55, 50, 56, 58, 47, 50, 52, 53, 116, 56, 62, 58, 118, 109, 107, 99, 113, 96, 96, 124, 121, 115, 113, 100, 121, Ascii.DEL, 126, Utf8.REPLACEMENT_BYTE, 115, 117, 113, 61, 39, 32, 40};
        String[] strArr = A03;
        if (strArr[0].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A03;
        strArr2[6] = "JlzGEhMpBCn7kPvihI6A0OtqgZKGmN9X";
        strArr2[2] = "Z5Nu5Vsju66DFZXsBOeO580LAuIeU0sX";
    }

    static {
        A01();
    }

    public C7866DC(List<Format> closedCaptionFormats) {
        this.A00 = closedCaptionFormats;
        this.A01 = new InterfaceC7801C9[closedCaptionFormats.size()];
    }

    public final void A02(long j3, C8145I4 c8145i4) {
        AbstractC8022G3.A03(j3, c8145i4, this.A01);
    }

    public final void A03(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        for (int i3 = 0; i3 < i; i3++) {
            c7871dh.A05();
            InterfaceC7801C9 output = interfaceC7791Bz.AHA(c7871dh.A03(), 3);
            Format format = this.A00.get(i3);
            String str = format.A0O;
            AbstractC8120Hf.A05(A00(43, 19, 23).equals(str) || A00(62, 19, 92).equals(str), A00(0, 43, 113) + str);
            output.A69(Format.A08(format.A0M != null ? format.A0M : c7871dh.A04(), str, null, -1, format.A0D, format.A0N, format.A03, null));
            this.A01[i3] = output;
        }
    }
}
