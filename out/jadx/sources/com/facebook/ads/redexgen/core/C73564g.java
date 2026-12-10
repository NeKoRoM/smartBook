package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4g */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C73564g extends AbstractC7879DP {
    public static byte[] A05;
    public static String[] A06 = {"voi9qGMtYtobAgRqg", "i8JJ1VX9T6FbzCMQLBGPbtFPfD02EzPW", "v6oC9E02J21Vr04ahrJngYZMnVV2OVNY", "kicp0KggiDo3q7jvaFg8HsU4Xp8AQowh", "gvZaMgnlealTntma7jKFbyLF1vqDiERO", "AwReB6CJfKDfzaUmGsZwkLBxgWQy6imw", "anDXtkkAhMqJOECaQChOPQ3FzDPKJsLN", "7FMpk05V5nJPRxkKy5zgZ4SKnXISiLM1"};
    public static final Pattern A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final boolean A04;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-115, -82, -59, -64, -82, -30, -22, -79, -81, -64, -81, -59, -82, -30, -22, -79, -81, -64, -82, -30, -22, -79, -81, -82, -59, -64, -64, 2, -30, -76, -81, -82, -30, -22, -79, -81, -35, -18, 19, Ascii.f52493VT, Ascii.SYN, Ascii.f52481EM, 17, Ascii.f52492US, Ascii.f52489SI, -28, -54, -88, -47, -44, -49, -61, -42, -100, -126, -11, Ascii.f52480CR, Ascii.f52493VT, Ascii.DC2, Ascii.DC2, Ascii.f52493VT, Ascii.DLE, 9, -62, 6, Ascii.f52493VT, 3, Ascii.f52490SO, 17, 9, Ascii.ETB, 7, -62, Ascii.f52490SO, Ascii.f52493VT, Ascii.DLE, 7, -62, 4, 7, 8, 17, Ascii.DC4, 7, -62, 5, 17, Ascii.f52489SI, Ascii.DC2, Ascii.f52490SO, 7, Ascii.SYN, 7, -62, 8, 17, Ascii.DC4, Ascii.f52489SI, 3, Ascii.SYN, -36, -62, -24, 0, -2, 5, 5, -2, 3, -4, -75, -7, -2, -10, 1, 4, -4, 10, -6, -75, 1, -2, 3, -6, -75, Ascii.f52482FF, -2, 9, -3, -75, -5, -6, Ascii.f52482FF, -6, 7, -75, -8, 4, 1, 10, 2, 3, 8, -75, 9, -3, -10, 3, -75, -5, 4, 7, 2, -10, 9, -49, -75, -70, -46, -48, -41, -41, -48, -43, -50, -121, -48, -43, -35, -56, -45, -48, -53, -121, -37, -48, -44, -48, -43, -50, -95, -121, 17, 49, Ascii.f52492US, 2, 35, 33, 45, 34, 35, 48, Ascii.f52482FF, -10, 39, Ascii.SYN, Ascii.f52492US, 37, 36, Ascii.f52490SO, -31, -31, -45, -73, -73, -55, Ascii.NAK, 52, -25, -29, -8, Ascii.NAK, 54, -84, -75, -85, -47, -46, -65, -48, -46, 51, 36, 55, 51};
    }

    static {
        A03();
        A07 = Pattern.compile(A02(1, 35, 66));
    }

    public C73564g() {
        this(null);
    }

    public C73564g(List<byte[]> list) {
        super(A02(182, 10, 122));
        if (list != null && !list.isEmpty()) {
            this.A04 = true;
            String strA0Q = AbstractC8161IK.A0Q(list.get(0));
            String formatLine = A02(47, 8, 30);
            AbstractC8120Hf.A03(strA0Q.startsWith(formatLine));
            A06(strA0Q);
            A04(new C8145I4(list.get(1)));
            return;
        }
        this.A04 = false;
    }

    public static long A00(String str) {
        Matcher matcher = A07.matcher(str);
        if (!matcher.matches()) {
            return C16907C.TIME_UNSET;
        }
        return (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC7879DP
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C9082XK A0b(byte[] bArr, int i3, boolean z2) {
        ArrayList arrayList = new ArrayList();
        C8135Hu c8135Hu = new C8135Hu();
        C8145I4 c8145i4 = new C8145I4(bArr, i3);
        if (!this.A04) {
            A04(c8145i4);
        }
        A05(c8145i4, arrayList, c8135Hu);
        C8011Fs[] c8011FsArr = new C8011Fs[arrayList.size()];
        arrayList.toArray(c8011FsArr);
        return new C9082XK(c8011FsArr, c8135Hu.A05());
    }

    private void A04(C8145I4 c8145i4) {
        String strA0P;
        do {
            strA0P = c8145i4.A0P();
            if (strA0P == null) {
                return;
            }
        } while (!strA0P.startsWith(A02(PsExtractor.AUDIO_STREAM, 8, InterfaceC13347c3.d.b.f99516g)));
    }

    private void A05(C8145I4 c8145i4, List<C8011Fs> list, C8135Hu c8135Hu) {
        while (true) {
            String strA0P = c8145i4.A0P();
            if (strA0P != null) {
                if (!this.A04 && strA0P.startsWith(A02(47, 8, 30))) {
                    A06(strA0P);
                } else if (strA0P.startsWith(A02(37, 10, 102))) {
                    A07(strA0P, list, c8135Hu);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0040  */
    private void A06(String str) {
        String[] strArrSplit = TextUtils.split(str.substring(A02(47, 8, 30).length()), A02(36, 1, InterfaceC13347c3.d.b.f99516g));
        this.A01 = strArrSplit.length;
        this.A02 = -1;
        this.A00 = -1;
        this.A03 = -1;
        int i3 = 0;
        while (true) {
            byte b3 = 0;
            if (i3 >= this.A01) {
                if (this.A02 != -1) {
                    int i4 = this.A00;
                    String[] strArr = A06;
                    if (strArr[4].charAt(9) == strArr[7].charAt(9)) {
                        throw new RuntimeException();
                    }
                    A06[3] = "VBU3TrESEVpVzSlZYum2Chs6nvZkrBrf";
                    if (i4 != -1 && this.A03 != -1) {
                        return;
                    }
                }
                this.A01 = 0;
                return;
            }
            String strA0M = AbstractC8161IK.A0M(strArrSplit[i3].trim());
            switch (strA0M.hashCode()) {
                case 100571:
                    if (!strA0M.equals(A02(213, 3, 3))) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 3556653:
                    if (!strA0M.equals(A02(221, 4, 123))) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 109757538:
                    if (!strA0M.equals(A02(216, 5, 26))) {
                        b3 = -1;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    this.A02 = i3;
                    break;
                case 1:
                    this.A00 = i3;
                    break;
                case 2:
                    this.A03 = i3;
                    break;
            }
            i3++;
        }
    }

    private void A07(String str, List<C8011Fs> list, C8135Hu c8135Hu) {
        int i3 = this.A01;
        String strA02 = A02(182, 10, 122);
        if (i3 == 0) {
            Log.w(strA02, A02(55, 47, 94) + str);
            return;
        }
        String[] strArrSplit = str.substring(A02(37, 10, 102).length()).split(A02(36, 1, InterfaceC13347c3.d.b.f99516g), this.A01);
        if (strArrSplit.length != this.A01) {
            Log.w(strA02, A02(102, 55, 81) + str);
            return;
        }
        long startTimeUs = A00(strArrSplit[this.A02]);
        String strA03 = A02(157, 25, 35);
        if (startTimeUs == C16907C.TIME_UNSET) {
            Log.w(strA02, strA03 + str);
            return;
        }
        long jA00 = C16907C.TIME_UNSET;
        int i4 = this.A00;
        String[] strArr = A06;
        if (strArr[1].charAt(27) != strArr[2].charAt(27)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[6] = "8Z0lGBjOUyAgCpNAkEkptI9cCMl1oL4V";
        strArr2[5] = "T8saQGTCuSxjdg3XY2BQpttDIhhC0C66";
        String str2 = strArrSplit[i4];
        if (!str2.trim().isEmpty()) {
            jA00 = A00(str2);
            if (jA00 == C16907C.TIME_UNSET) {
                Log.w(strA02, strA03 + str);
                return;
            }
        }
        String endTimeString = strArrSplit[this.A03].replaceAll(A02(InterfaceC13347c3.c.b.f99508g, 7, 117), A02(0, 0, 39));
        String strA04 = A02(200, 3, 65);
        String strA05 = A02(0, 1, 63);
        list.add(new C8011Fs(endTimeString.replaceAll(strA04, strA05).replaceAll(A02(InterfaceC13347c3.c.b.f99505d, 3, 23), strA05)));
        c8135Hu.A04(startTimeUs);
        if (jA00 != C16907C.TIME_UNSET) {
            list.add(null);
            c8135Hu.A04(jA00);
        }
    }
}
