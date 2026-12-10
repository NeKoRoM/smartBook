package com.facebook.ads.redexgen.core;

import android.text.Html;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.text.ttml.TtmlRegion;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13864o6;
import com.json.C14244x8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9087XP implements InterfaceC8014Fv {
    public static byte[] A00;
    public static String[] A01 = {"q1g32zvoAQJitbnj3kQF8wmNW7veOCWn", "KsaAC8YjoMGJChouvV8VId7KrUuqOJCk", "o6f3mRIKrW8efzr6XwfXPwRcZoghN3oD", "REIwhco5kB4G3k30FaVNZH5vs6sRKT21", "qQ8hwRe1NnEjdiH7DukqvWEYyVCX6RS7", "NOEtA1tjy6NxfLNTeEpIfmePtNQlRpNw", "432pej62syR5Z0UxeGKhT0qGaSDmzBGz", "Pr1x84V6QjFlC6ENVmoBp9zzcVDIgNGT"};

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{57, Ascii.f52482FF, Ascii.f52482FF, Ascii.f52484GS, Ascii.NAK, 8, Ascii.f52482FF, Ascii.f52484GS, Ascii.f52483FS, 88, Ascii.f52482FF, Ascii.ETB, 88, Ascii.ESC, 10, Ascii.f52484GS, Ascii.f52481EM, Ascii.f52482FF, Ascii.f52484GS, 88, Ascii.f52483FS, Ascii.f52484GS, Ascii.ESC, Ascii.ETB, Ascii.f52483FS, Ascii.f52484GS, 10, 88, Ascii.f52488RS, Ascii.ETB, 10, 88, Ascii.f52480CR, Ascii.SYN, Ascii.f52493VT, Ascii.f52480CR, 8, 8, Ascii.ETB, 10, Ascii.f52482FF, Ascii.f52484GS, Ascii.f52483FS, 88, Ascii.f52488RS, Ascii.ETB, 10, Ascii.NAK, Ascii.f52481EM, Ascii.f52482FF, 1, Ascii.DLE, Ascii.DLE, Ascii.f52482FF, 9, 3, 1, Ascii.DC4, 9, Ascii.f52489SI, Ascii.f52490SO, 79, 3, 5, 1, 77, 86, 80, 88, 118, 103, 103, 123, 126, 116, 118, 99, 126, 120, 121, 56, 116, 114, 118, 58, 32, 39, 47, 120, 105, 105, 117, 112, 122, 120, 109, 112, 118, 119, 54, 125, 111, 123, 106, 108, 123, 106, 49, 32, 32, 60, 57, 51, 49, 36, 57, Utf8.REPLACEMENT_BYTE, 62, Ascii.DEL, 32, 55, 35, Ascii.f52480CR, Ascii.f52483FS, Ascii.f52483FS, 0, 5, Ascii.f52489SI, Ascii.f52480CR, Ascii.CAN, 5, 3, 2, 67, Ascii.CAN, Ascii.CAN, 1, 0, 71, Ascii.DC4, 1, 0, 100, 117, 117, 105, 108, 102, 100, 113, 108, 106, 107, 42, 125, 40, 104, 117, 49, 40, 102, 96, 100, 40, 51, 53, 61, Ascii.DC4, 5, 5, Ascii.f52481EM, Ascii.f52483FS, Ascii.SYN, Ascii.DC4, 1, Ascii.f52483FS, Ascii.SUB, Ascii.ESC, 90, Ascii.f52480CR, 88, Ascii.CAN, 5, 65, 88, 3, 1, 1, 1, Ascii.DLE, Ascii.DLE, Ascii.f52482FF, 9, 3, 1, Ascii.DC4, 9, Ascii.f52489SI, Ascii.f52490SO, 79, Ascii.CAN, 77, 17, Ascii.NAK, 9, 3, Ascii.f52493VT, Ascii.DC4, 9, Ascii.f52480CR, 5, 77, Ascii.DC4, Ascii.CAN, 83, 7, 126, 111, 111, 115, 118, 124, 126, 107, 118, 112, 113, 48, 103, 50, 108, 106, 125, 109, 118, 111, 77, 92, 65, 77, Ascii.SYN, 79, 77, 77, 17, 0, Ascii.f52484GS, 17, 74, Ascii.f52484GS, 72, Ascii.SYN, Ascii.SYN, 4};
    }

    static {
        A01();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8014Fv
    public final InterfaceC9088XQ A4v(Format format) {
        byte b3;
        String str = format.A0O;
        switch (str.hashCode()) {
            case -1351681404:
                if (!str.equals(A00(88, 19, 38))) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -1248334819:
                if (!str.equals(A00(107, 15, InterfaceC13347c3.d.b.f99518i))) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -1026075066:
                if (!str.equals(A00(167, 21, 74))) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1004728940:
                if (!str.equals(A00(236, 8, 6))) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 691401887:
                if (!str.equals(A00(188, 28, 95))) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 822864842:
                if (!str.equals(A00(244, 10, 90))) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 930165504:
                if (!str.equals(A00(142, 25, 58))) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1566015601:
                if (!str.equals(A00(50, 19, 95))) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 1566016562:
                if (!str.equals(A00(69, 19, 40))) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 1668750253:
                if (!str.equals(A00(216, 20, 32))) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 1693976202:
                if (!str.equals(A00(122, 20, 83))) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return new AbstractC7879DP() { // from class: com.facebook.ads.redexgen.X.44
                    public static byte[] A05;
                    public static String[] A06 = {"5F5cxYdx0LKPil0ajw3GbpYLT7etgF31", "fOxzE9ZV4JlsRGjdoo7dV8KulyNBfr9E", "eEUtzxx4vW", "aDPglCd54FV7XTVXwPGrLoRK5PMilD0L", "T8", "NkWz0HAqjAnp44zCa91cwSe9MeY1HrSH", "IMzm5Ejj5mH4jimf0JzHbRqQJ285LAhr", "T9e7N5pQDbPcuWmbFwNGAPupqQB687yI"};
                    public final C8042GN A00;
                    public final C8048GT A01;
                    public final C8051GW A02;
                    public final C8145I4 A03;
                    public final List<C8046GR> A04;

                    public static String A02(int i3, int i4, int i5) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
                        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 93);
                        }
                        return new String(bArrCopyOfRange);
                    }

                    public static void A03() {
                        A05 = new byte[]{-51, -84, -1, 0, 5, -8, -15, -84, -18, -8, -5, -17, -9, -84, 3, -19, -1, -84, -14, -5, 1, -6, -16, -84, -19, -14, 0, -15, -2, -84, 0, -12, -15, -84, -14, -11, -2, -1, 0, -84, -17, 1, -15, -70, -84, -83, -78, -93, -15, -14, -9, -22, -29, -66, -52, -55, -35, -37, -37, -85, -52, -54, -42, -53, -52, -39};
                    }

                    static {
                        A03();
                    }

                    {
                        A02(53, 13, 10);
                        this.A02 = new C8051GW();
                        this.A03 = new C8145I4();
                        this.A01 = new C8048GT();
                        this.A00 = new C8042GN();
                        this.A04 = new ArrayList();
                    }

                    public static int A00(C8145I4 c8145i4) {
                        int currentInputPosition = -1;
                        int iA06 = 0;
                        while (currentInputPosition == -1) {
                            iA06 = c8145i4.A06();
                            String strA0P = c8145i4.A0P();
                            if (strA0P == null) {
                                currentInputPosition = 0;
                            } else if (A02(48, 5, 65).equals(strA0P)) {
                                currentInputPosition = 2;
                            } else if (A02(44, 4, 1).startsWith(strA0P)) {
                                currentInputPosition = 1;
                            } else {
                                currentInputPosition = 3;
                            }
                        }
                        c8145i4.A0Y(iA06);
                        return currentInputPosition;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.facebook.ads.redexgen.core.AbstractC7879DP
                    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
                    public final C9076XE A0b(byte[] bArr, int i3, boolean z2) throws C8013Fu {
                        this.A03.A0b(bArr, i3);
                        this.A01.A0E();
                        this.A04.clear();
                        AbstractC8052GX.A04(this.A03);
                        while (!TextUtils.isEmpty(this.A03.A0P())) {
                        }
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            int iA00 = A00(this.A03);
                            if (iA00 != 0) {
                                if (iA00 == 1) {
                                    A04(this.A03);
                                } else if (iA00 == 2) {
                                    if (arrayList.isEmpty()) {
                                        this.A03.A0P();
                                        C8046GR styleBlock = this.A00.A0E(this.A03);
                                        if (styleBlock != null) {
                                            this.A04.add(styleBlock);
                                        }
                                    } else {
                                        throw new C8013Fu(A02(0, 44, 47));
                                    }
                                } else if (iA00 == 3 && this.A02.A0G(this.A03, this.A01, this.A04)) {
                                    arrayList.add(this.A01.A0D());
                                    this.A01.A0E();
                                }
                            } else {
                                return new C9076XE(arrayList);
                            }
                        }
                    }

                    public static void A04(C8145I4 c8145i4) {
                        boolean zIsEmpty;
                        do {
                            zIsEmpty = TextUtils.isEmpty(c8145i4.A0P());
                            if (A06[0].charAt(19) != 'G') {
                                throw new RuntimeException();
                            }
                            A06[6] = "CZqzLdLpoWwYlPjJuNUsakBQS84mnH0T";
                        } while (!zIsEmpty);
                    }
                };
            case 1:
                return new C73564g(format.A0P);
            case 2:
                return new AbstractC7879DP() { // from class: com.facebook.ads.redexgen.X.45
                    public static byte[] A02;
                    public static String[] A03 = {"jrvdoaDBM3cqePrWf", "m40r4JyL3iKqeGLO2h6Tk", "RcvraOg6mbbP34aEVmi7jYPv5OcRlKTM", "myTPvQ3QT6z6", "YpxDkO8RECuwBTRpYFK7ysMlySnmjB", "CwlHvyUXkKbItp91Wk", "ZsF2mL", "xPpZ8RCHbSet6uyWCTIV2"};
                    public static final int A04;
                    public static final int A05;
                    public static final int A06;
                    public final C8048GT A00;
                    public final C8145I4 A01;

                    public static String A02(int i3, int i4, int i5) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
                        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 9);
                        }
                        return new String(bArrCopyOfRange);
                    }

                    public static void A03() {
                        A02 = new byte[]{124, -95, -106, -94, -96, -93, -97, -104, -89, -104, 83, -128, -93, 103, -118, -104, -107, -87, -89, -89, 83, -121, -94, -93, 83, Ascii.DEL, -104, -87, -104, -97, 83, -107, -94, -85, 83, -101, -104, -108, -105, -104, -91, 83, -103, -94, -88, -95, -105, 97, 83, 120, 109, 121, 119, 122, 118, 111, 126, 111, 42, -128, 126, 126, 42, 109, Ascii.DEL, 111, 42, 108, 121, -126, 42, 114, 111, 107, 110, 111, 124, 42, 112, 121, Ascii.DEL, 120, 110, 56, -61, -26, -86, -51, -37, -40, -20, -22, -22, -70, -37, -39, -27, -38, -37, -24, -80, -95, -71, -84, -55, -54, -54, -67, -109, -111, -111, -128};
                    }

                    static {
                        A03();
                        A04 = AbstractC8161IK.A08(A02(100, 4, 55));
                        A05 = AbstractC8161IK.A08(A02(104, 4, 77));
                        A06 = AbstractC8161IK.A08(A02(108, 4, 20));
                    }

                    {
                        A02(84, 16, InterfaceC13347c3.d.b.f99516g);
                        this.A01 = new C8145I4();
                        this.A00 = new C8048GT();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.facebook.ads.redexgen.core.AbstractC7879DP
                    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
                    public final C9078XG A0b(byte[] bArr, int i3, boolean z2) throws C8013Fu {
                        this.A01.A0b(bArr, i3);
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            int iA04 = this.A01.A04();
                            String[] strArr = A03;
                            if (strArr[6].length() == strArr[5].length()) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A03;
                            strArr2[3] = "2AOvC9NWdqZd";
                            strArr2[0] = "YZRt9rHsEfBtjbBQ4";
                            if (iA04 > 0) {
                                if (this.A01.A04() >= 8) {
                                    int iA08 = this.A01.A08();
                                    int boxSize = this.A01.A08();
                                    if (boxSize == A06) {
                                        arrayList.add(A01(this.A01, this.A00, iA08 - 8));
                                    } else {
                                        this.A01.A0Z(iA08 - 8);
                                    }
                                } else {
                                    throw new C8013Fu(A02(0, 48, 42));
                                }
                            } else {
                                return new C9078XG(arrayList);
                            }
                        }
                    }

                    public static C9077XF A01(C8145I4 c8145i4, C8048GT c8048gt, int i3) throws C8013Fu {
                        c8048gt.A0E();
                        while (i3 > 0) {
                            if (i3 >= 8) {
                                int boxSize = c8145i4.A08();
                                int iA08 = c8145i4.A08();
                                int payloadLength = boxSize - 8;
                                byte[] bArr = c8145i4.A00;
                                int boxSize2 = c8145i4.A06();
                                String strA0R = AbstractC8161IK.A0R(bArr, boxSize2, payloadLength);
                                c8145i4.A0Z(payloadLength);
                                i3 = (i3 - 8) - payloadLength;
                                int boxSize3 = A05;
                                if (iA08 == boxSize3) {
                                    C8051GW.A08(strA0R, c8048gt);
                                } else {
                                    int boxSize4 = A04;
                                    if (iA08 == boxSize4) {
                                        C8051GW.A0C(null, strA0R.trim(), c8048gt, Collections.emptyList());
                                    }
                                }
                            } else {
                                throw new C8013Fu(A02(48, 36, 1));
                            }
                        }
                        return c8048gt.A0D();
                    }
                };
            case 3:
                return new AbstractC7879DP() { // from class: com.facebook.ads.redexgen.X.47
                    public static byte[] A01;
                    public static String[] A02 = {"Q7JJv3z7PkgXqFR6EtNnsFWUhkJfDLEs", "gmWMr9Qk53qaXSdnVHvemR", "OW99De4FTdA6Oa6qk4bO3w", "WoL", "rm8iY0Glnb70LQ8B0", "dizBvxRUVycGfpYpaNZ336Cn8ei27tcP", "ilEcyhsvi9H23eDmjQBvPkD3CdelIFai", "Rua8GDCisFLxJnBCYVdBnrEUaSrihtBi"};
                    public static final C8033GE A03;
                    public static final C8034GF A04;
                    public static final Pattern A05;
                    public static final Pattern A06;
                    public static final Pattern A07;
                    public static final Pattern A08;
                    public static final Pattern A09;
                    public final XmlPullParserFactory A00;

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
                    /* JADX WARN: Code duplicated, block: B:23:0x0095 A[PHI: r6
                      0x0095: PHI (r6v7 double) = (r6v0 double), (r6v1 double), (r6v2 double), (r6v3 double), (r6v4 double), (r6v5 double), (r6v6 double) binds: [B:22:0x0092, B:34:0x00e3, B:33:0x00df, B:32:0x00d8, B:31:0x00cf, B:30:0x00cd, B:27:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
                    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
                    /* JADX WARN: Code duplicated, block: B:30:0x00cd  */
                    /* JADX WARN: Code duplicated, block: B:31:0x00cf  */
                    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
                    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
                    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
                    /* JADX WARN: Failed to parse debug info
                    java.lang.ArrayIndexOutOfBoundsException
                     */
                    public static long A00(String str2, C8034GF c8034gf) throws C8013Fu {
                        double d3;
                        int i3;
                        Matcher matcher = A06.matcher(str2);
                        byte b4 = 5;
                        if (matcher.matches()) {
                            double d4 = (Long.parseLong(matcher.group(1)) * 3600) + (Long.parseLong(matcher.group(2)) * 60) + Long.parseLong(matcher.group(3));
                            String strGroup = matcher.group(4);
                            double d5 = d4 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
                            String strGroup2 = matcher.group(5);
                            double d6 = d5 + (strGroup2 != null ? Long.parseLong(strGroup2) / c8034gf.A00 : 0.0d);
                            String strGroup3 = matcher.group(6);
                            return (long) (1000000.0d * (d6 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) c8034gf.A01)) / ((double) c8034gf.A00) : 0.0d)));
                        }
                        Matcher matcher2 = A08.matcher(str2);
                        if (!matcher2.matches()) {
                            throw new C8013Fu(A08(556, 27, 28) + str2);
                        }
                        double d7 = Double.parseDouble(matcher2.group(1));
                        String strGroup4 = matcher2.group(2);
                        switch (strGroup4.hashCode()) {
                            case 102:
                                if (strGroup4.equals(A08(1072, 1, 64))) {
                                    b4 = 4;
                                } else {
                                    b4 = -1;
                                }
                                switch (b4) {
                                    case 0:
                                        d7 *= 3600.0d;
                                        return (long) (1000000.0d * d7);
                                    case 1:
                                        d7 *= 60.0d;
                                        return (long) (1000000.0d * d7);
                                    case 2:
                                    default:
                                        return (long) (1000000.0d * d7);
                                    case 3:
                                        d7 /= 1000.0d;
                                        return (long) (1000000.0d * d7);
                                    case 4:
                                        d3 = c8034gf.A00;
                                        if (A02[5].charAt(13) != 'p') {
                                            d7 /= d3;
                                        } else {
                                            A02[5] = "GvE1N8GiPZru1pUKh0LjeI06hxDnqyMK";
                                            d7 /= d3;
                                        }
                                        return (long) (1000000.0d * d7);
                                    case 5:
                                        i3 = c8034gf.A02;
                                        if (A02[3].length() != 29) {
                                            String[] strArr = A02;
                                            strArr[1] = "4PYxPVSLae5R2XdfCVSnOC";
                                            strArr[2] = "YaYW7qCWZNcJQz4EdrDzpH";
                                            d7 /= (double) i3;
                                            return (long) (1000000.0d * d7);
                                        }
                                        throw new RuntimeException();
                                }
                            case 104:
                                if (strGroup4.equals(A08(1178, 1, InterfaceC13347c3.d.b.f99517h))) {
                                    b4 = 0;
                                } else {
                                    b4 = -1;
                                }
                                switch (b4) {
                                    case 0:
                                        d7 *= 3600.0d;
                                        return (long) (1000000.0d * d7);
                                    case 1:
                                        d7 *= 60.0d;
                                        return (long) (1000000.0d * d7);
                                    case 2:
                                    default:
                                        return (long) (1000000.0d * d7);
                                    case 3:
                                        d7 /= 1000.0d;
                                        return (long) (1000000.0d * d7);
                                    case 4:
                                        d3 = c8034gf.A00;
                                        if (A02[5].charAt(13) != 'p') {
                                            d7 /= d3;
                                        } else {
                                            A02[5] = "GvE1N8GiPZru1pUKh0LjeI06hxDnqyMK";
                                            d7 /= d3;
                                        }
                                        return (long) (1000000.0d * d7);
                                    case 5:
                                        i3 = c8034gf.A02;
                                        if (A02[3].length() != 29) {
                                            String[] strArr2 = A02;
                                            strArr2[1] = "4PYxPVSLae5R2XdfCVSnOC";
                                            strArr2[2] = "YaYW7qCWZNcJQz4EdrDzpH";
                                            d7 /= (double) i3;
                                            return (long) (1000000.0d * d7);
                                        }
                                        throw new RuntimeException();
                                }
                            case InterfaceC13347c3.d.b.f99516g /* 109 */:
                                if (strGroup4.equals(A08(1247, 1, 49))) {
                                    b4 = 1;
                                } else {
                                    b4 = -1;
                                }
                                switch (b4) {
                                    case 0:
                                        d7 *= 3600.0d;
                                        return (long) (1000000.0d * d7);
                                    case 1:
                                        d7 *= 60.0d;
                                        return (long) (1000000.0d * d7);
                                    case 2:
                                    default:
                                        return (long) (1000000.0d * d7);
                                    case 3:
                                        d7 /= 1000.0d;
                                        return (long) (1000000.0d * d7);
                                    case 4:
                                        d3 = c8034gf.A00;
                                        if (A02[5].charAt(13) != 'p') {
                                            d7 /= d3;
                                        } else {
                                            A02[5] = "GvE1N8GiPZru1pUKh0LjeI06hxDnqyMK";
                                            d7 /= d3;
                                        }
                                        return (long) (1000000.0d * d7);
                                    case 5:
                                        i3 = c8034gf.A02;
                                        if (A02[3].length() != 29) {
                                            String[] strArr3 = A02;
                                            strArr3[1] = "4PYxPVSLae5R2XdfCVSnOC";
                                            strArr3[2] = "YaYW7qCWZNcJQz4EdrDzpH";
                                            d7 /= (double) i3;
                                            return (long) (1000000.0d * d7);
                                        }
                                        throw new RuntimeException();
                                }
                            case BuildConfig.API_LEVEL /* 115 */:
                                String[] strArr4 = A02;
                                if (strArr4[1].length() == strArr4[2].length()) {
                                    A02[3] = "4AHzGHVHs5GrGlqc";
                                    if (strGroup4.equals(A08(IronSourceConstants.RV_AUCTION_SUCCESS, 1, 73))) {
                                        b4 = 2;
                                    } else {
                                        b4 = -1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            d7 *= 3600.0d;
                                            return (long) (1000000.0d * d7);
                                        case 1:
                                            d7 *= 60.0d;
                                            return (long) (1000000.0d * d7);
                                        case 2:
                                        default:
                                            return (long) (1000000.0d * d7);
                                        case 3:
                                            d7 /= 1000.0d;
                                            return (long) (1000000.0d * d7);
                                        case 4:
                                            d3 = c8034gf.A00;
                                            if (A02[5].charAt(13) != 'p') {
                                                d7 /= d3;
                                            } else {
                                                A02[5] = "GvE1N8GiPZru1pUKh0LjeI06hxDnqyMK";
                                                d7 /= d3;
                                            }
                                            return (long) (1000000.0d * d7);
                                        case 5:
                                            i3 = c8034gf.A02;
                                            if (A02[3].length() != 29) {
                                                String[] strArr5 = A02;
                                                strArr5[1] = "4PYxPVSLae5R2XdfCVSnOC";
                                                strArr5[2] = "YaYW7qCWZNcJQz4EdrDzpH";
                                                d7 /= (double) i3;
                                                return (long) (1000000.0d * d7);
                                            }
                                            break;
                                    }
                                }
                                throw new RuntimeException();
                            case 116:
                                if (!strGroup4.equals(A08(1374, 1, 62))) {
                                    b4 = -1;
                                }
                                switch (b4) {
                                    case 0:
                                        d7 *= 3600.0d;
                                        return (long) (1000000.0d * d7);
                                    case 1:
                                        d7 *= 60.0d;
                                        return (long) (1000000.0d * d7);
                                    case 2:
                                    default:
                                        return (long) (1000000.0d * d7);
                                    case 3:
                                        d7 /= 1000.0d;
                                        return (long) (1000000.0d * d7);
                                    case 4:
                                        d3 = c8034gf.A00;
                                        if (A02[5].charAt(13) != 'p') {
                                            d7 /= d3;
                                        } else {
                                            A02[5] = "GvE1N8GiPZru1pUKh0LjeI06hxDnqyMK";
                                            d7 /= d3;
                                        }
                                        return (long) (1000000.0d * d7);
                                    case 5:
                                        i3 = c8034gf.A02;
                                        if (A02[3].length() != 29) {
                                            String[] strArr6 = A02;
                                            strArr6[1] = "4PYxPVSLae5R2XdfCVSnOC";
                                            strArr6[2] = "YaYW7qCWZNcJQz4EdrDzpH";
                                            d7 /= (double) i3;
                                            return (long) (1000000.0d * d7);
                                        }
                                        throw new RuntimeException();
                                }
                            case 3494:
                                String[] strArr7 = A02;
                                if (strArr7[6].charAt(31) != strArr7[7].charAt(31)) {
                                    throw new RuntimeException();
                                }
                                A02[5] = "fa3Cjx2CI1Qa8pGSOxwZ2EhJfzDhw0hA";
                                if (strGroup4.equals(A08(1256, 2, 81))) {
                                    b4 = 3;
                                } else {
                                    b4 = -1;
                                }
                                switch (b4) {
                                    case 0:
                                        d7 *= 3600.0d;
                                        return (long) (1000000.0d * d7);
                                    case 1:
                                        d7 *= 60.0d;
                                        return (long) (1000000.0d * d7);
                                    case 2:
                                    default:
                                        return (long) (1000000.0d * d7);
                                    case 3:
                                        d7 /= 1000.0d;
                                        return (long) (1000000.0d * d7);
                                    case 4:
                                        d3 = c8034gf.A00;
                                        if (A02[5].charAt(13) != 'p') {
                                            d7 /= d3;
                                        } else {
                                            A02[5] = "GvE1N8GiPZru1pUKh0LjeI06hxDnqyMK";
                                            d7 /= d3;
                                        }
                                        return (long) (1000000.0d * d7);
                                    case 5:
                                        i3 = c8034gf.A02;
                                        if (A02[3].length() != 29) {
                                            String[] strArr8 = A02;
                                            strArr8[1] = "4PYxPVSLae5R2XdfCVSnOC";
                                            strArr8[2] = "YaYW7qCWZNcJQz4EdrDzpH";
                                            d7 /= (double) i3;
                                            return (long) (1000000.0d * d7);
                                        }
                                        throw new RuntimeException();
                                }
                            default:
                                b4 = -1;
                                switch (b4) {
                                    case 0:
                                        d7 *= 3600.0d;
                                        return (long) (1000000.0d * d7);
                                    case 1:
                                        d7 *= 60.0d;
                                        return (long) (1000000.0d * d7);
                                    case 2:
                                    default:
                                        return (long) (1000000.0d * d7);
                                    case 3:
                                        d7 /= 1000.0d;
                                        return (long) (1000000.0d * d7);
                                    case 4:
                                        d3 = c8034gf.A00;
                                        if (A02[5].charAt(13) != 'p') {
                                            d7 /= d3;
                                        } else {
                                            A02[5] = "GvE1N8GiPZru1pUKh0LjeI06hxDnqyMK";
                                            d7 /= d3;
                                        }
                                        return (long) (1000000.0d * d7);
                                    case 5:
                                        i3 = c8034gf.A02;
                                        if (A02[3].length() != 29) {
                                            String[] strArr9 = A02;
                                            strArr9[1] = "4PYxPVSLae5R2XdfCVSnOC";
                                            strArr9[2] = "YaYW7qCWZNcJQz4EdrDzpH";
                                            d7 /= (double) i3;
                                            return (long) (1000000.0d * d7);
                                        }
                                        throw new RuntimeException();
                                }
                        }
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:10:0x0057  */
                    /* JADX WARN: Code duplicated, block: B:18:0x0085  */
                    /* JADX WARN: Failed to parse debug info
                    java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 23
                    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
                    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
                    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
                    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
                    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
                     */
                    private C8035GG A03(XmlPullParser xmlPullParser, C8035GG c8035gg, Map<String, C8036GH> map, C8034GF c8034gf) throws C8013Fu {
                        byte b4;
                        C732247 c732247 = this;
                        long jA00 = C16907C.TIME_UNSET;
                        long jA01 = C16907C.TIME_UNSET;
                        long jA02 = C16907C.TIME_UNSET;
                        String strA08 = A08(0, 0, 90);
                        String[] strArr = null;
                        int attributeCount = xmlPullParser.getAttributeCount();
                        C8041GM c8041gmA06 = c732247.A06(xmlPullParser, null);
                        int i3 = 0;
                        while (i3 < attributeCount) {
                            String attributeName = xmlPullParser.getAttributeName(i3);
                            String[] strArr2 = A02;
                            if (strArr2[1].length() == strArr2[2].length()) {
                                A02[4] = "YixuFoEwtSnXH8w7l";
                                String attributeValue = xmlPullParser.getAttributeValue(i3);
                                switch (attributeName.hashCode()) {
                                    case -934795532:
                                        if (!attributeName.equals(A08(1291, 6, 32))) {
                                            b4 = -1;
                                        } else {
                                            b4 = 4;
                                        }
                                        break;
                                    case 99841:
                                        if (!attributeName.equals(A08(1058, 3, 21))) {
                                            b4 = -1;
                                        } else {
                                            b4 = 2;
                                        }
                                        break;
                                    case 100571:
                                        if (!attributeName.equals(A08(1063, 3, 72))) {
                                            b4 = -1;
                                        } else {
                                            b4 = 1;
                                        }
                                        break;
                                    case 93616297:
                                        if (!attributeName.equals(A08(1003, 5, 98))) {
                                            b4 = -1;
                                        } else {
                                            b4 = 0;
                                        }
                                        break;
                                    case 109780401:
                                        if (!attributeName.equals(A08(1350, 5, InterfaceC13347c3.d.b.f99513d))) {
                                            b4 = -1;
                                        } else {
                                            b4 = 3;
                                        }
                                        break;
                                    default:
                                        b4 = -1;
                                        break;
                                }
                                switch (b4) {
                                    case 0:
                                        jA01 = A00(attributeValue, c8034gf);
                                        if (A02[3].length() == 29) {
                                            throw new RuntimeException();
                                        }
                                        A02[4] = "dQoDQglF0B7EvNpDs";
                                        break;
                                        break;
                                    case 1:
                                        jA02 = A00(attributeValue, c8034gf);
                                        if (A02[0].charAt(22) != 'S') {
                                            A02[4] = "ntIDxfuQXDdGI2t9y";
                                        }
                                        break;
                                    case 2:
                                        jA00 = A00(attributeValue, c8034gf);
                                        break;
                                    case 3:
                                        String[] strArrA0D = c732247.A0D(attributeValue);
                                        if (strArrA0D.length > 0) {
                                            strArr = strArrA0D;
                                        }
                                        break;
                                    case 4:
                                        boolean zContainsKey = map.containsKey(attributeValue);
                                        String[] strArr3 = A02;
                                        if (strArr3[6].charAt(31) == strArr3[7].charAt(31)) {
                                            A02[3] = "L0ZtifNqpxSGUOW";
                                            if (zContainsKey) {
                                                strA08 = attributeValue;
                                            }
                                        } else {
                                            A02[0] = "5h0BzYvwjwJJ0RRHlMSIfGfJueQmiYKk";
                                            if (zContainsKey) {
                                                strA08 = attributeValue;
                                            }
                                        }
                                        break;
                                }
                                i3++;
                                c732247 = this;
                            }
                            throw new RuntimeException();
                        }
                        if (c8035gg != null && c8035gg.A02 != C16907C.TIME_UNSET) {
                            if (jA01 != C16907C.TIME_UNSET) {
                                jA01 += c8035gg.A02;
                            }
                            if (jA02 != C16907C.TIME_UNSET) {
                                jA02 += c8035gg.A02;
                            }
                        }
                        if (jA02 == C16907C.TIME_UNSET) {
                            if (jA00 != C16907C.TIME_UNSET) {
                                jA02 = jA01 + jA00;
                            } else if (c8035gg != null) {
                                long j3 = c8035gg.A01;
                                if (A02[5].charAt(13) != 'p') {
                                    throw new RuntimeException();
                                }
                                A02[0] = "hz7aEmxbm3wpG3zoF0cWffVXztLcHnN4";
                                if (j3 != C16907C.TIME_UNSET) {
                                    jA02 = c8035gg.A01;
                                }
                            }
                        }
                        return C8035GG.A05(xmlPullParser.getName(), jA01, jA02, c8041gmA06, strArr, strA08);
                    }

                    public static String A08(int i3, int i4, int i5) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
                        int i6 = 0;
                        while (true) {
                            int length = bArrCopyOfRange.length;
                            if (A02[3].length() == 29) {
                                throw new RuntimeException();
                            }
                            A02[5] = "lfPYUvG2csO3ophSdE9ghMM7c7M5WNIy";
                            if (i6 >= length) {
                                return new String(bArrCopyOfRange);
                            }
                            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 70);
                            i6++;
                        }
                    }

                    /* JADX WARN: Failed to parse debug info
                    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
                    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
                    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
                    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
                    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
                    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
                     */
                    private Map<String, C8041GM> A09(XmlPullParser xmlPullParser, Map<String, C8041GM> map, Map<String, C8036GH> map2, C8033GE c8033ge) throws XmlPullParserException, IOException {
                        C8036GH c8036ghA04;
                        do {
                            xmlPullParser.next();
                            String strA08 = A08(1350, 5, InterfaceC13347c3.d.b.f99513d);
                            if (AbstractC8162IL.A04(xmlPullParser, strA08)) {
                                String strA00 = AbstractC8162IL.A00(xmlPullParser, strA08);
                                C8041GM c8041gmA06 = A06(xmlPullParser, new C8041GM());
                                if (strA00 != null) {
                                    String[] strArrA0D = A0D(strA00);
                                    for (String str2 : strArrA0D) {
                                        c8041gmA06.A0E(map.get(str2));
                                    }
                                }
                                String strA0M = c8041gmA06.A0M();
                                if (A02[4].length() != 17) {
                                    throw new RuntimeException();
                                }
                                A02[5] = "7fn6ufwdKmfvopYXTYWOtezKPVwS6HMn";
                                if (strA0M != null) {
                                    map.put(c8041gmA06.A0M(), c8041gmA06);
                                }
                            } else if (AbstractC8162IL.A04(xmlPullParser, A08(1291, 6, 32)) && (c8036ghA04 = A04(xmlPullParser, c8033ge)) != null) {
                                map2.put(c8036ghA04.A07, c8036ghA04);
                            }
                        } while (!AbstractC8162IL.A03(xmlPullParser, A08(1179, 4, 5)));
                        return map;
                    }

                    public static void A0A() {
                        A01 = new byte[]{Ascii.f52480CR, 60, Ascii.f52480CR, 4, 70, 33, Ascii.f52480CR, Ascii.ETB, Ascii.f52490SO, 6, Ascii.f52482FF, 69, Ascii.SYN, 66, 1, Ascii.DLE, 7, 3, Ascii.SYN, 7, 66, 58, Ascii.f52489SI, Ascii.f52490SO, 50, Ascii.ETB, Ascii.f52490SO, Ascii.f52490SO, 50, 3, Ascii.DLE, 17, 7, Ascii.DLE, 36, 3, 1, Ascii.SYN, Ascii.f52480CR, Ascii.DLE, Ascii.ESC, 66, Ascii.f52493VT, Ascii.f52482FF, 17, Ascii.SYN, 3, Ascii.f52482FF, 1, 7, 83, 116, 124, 121, 112, 113, 53, 101, 116, 103, 102, 124, 123, 114, 53, 119, 116, 118, 126, 114, 103, 122, 96, 123, 113, 53, 99, 116, 121, 96, 112, 47, 53, Ascii.f52483FS, 59, 51, 54, Utf8.REPLACEMENT_BYTE, 62, 122, 42, 59, 40, 41, 51, 52, 61, 122, 57, 53, 54, 53, 40, 122, 44, 59, 54, 47, Utf8.REPLACEMENT_BYTE, 96, 122, 96, 71, 79, 74, 67, 66, 6, 86, 71, 84, 85, 79, 72, 65, 6, 64, 73, 72, 82, 117, 79, 92, 67, 6, 80, 71, 74, 83, 67, Ascii.f52483FS, 6, 94, 112, 121, 120, 101, 126, 121, 112, 55, 122, 118, 123, 113, 120, 101, 122, 114, 115, 55, 116, 114, 123, 123, 55, 101, 114, 100, 120, 123, 98, 99, 126, 120, 121, 45, 55, 64, 110, 103, 102, 123, 96, 103, 110, 41, 123, 108, 110, 96, 102, 103, 41, 126, 96, 125, 97, 41, 100, 104, 101, 111, 102, 123, 100, 108, 109, 41, 108, 113, 125, 108, 103, 125, 51, 41, Utf8.REPLACEMENT_BYTE, 17, Ascii.CAN, Ascii.f52481EM, 4, Ascii.f52492US, Ascii.CAN, 17, 86, 4, 19, 17, Ascii.f52492US, Ascii.f52481EM, Ascii.CAN, 86, 1, Ascii.f52492US, 2, Ascii.f52488RS, 86, Ascii.ESC, Ascii.ETB, Ascii.SUB, Ascii.DLE, Ascii.f52481EM, 4, Ascii.ESC, 19, Ascii.DC2, 86, Ascii.f52481EM, 4, Ascii.f52492US, 17, Ascii.f52492US, Ascii.CAN, 76, 86, Utf8.REPLACEMENT_BYTE, 17, Ascii.CAN, Ascii.f52481EM, 4, Ascii.f52492US, Ascii.CAN, 17, 86, 4, 19, 17, Ascii.f52492US, Ascii.f52481EM, Ascii.CAN, 86, 1, Ascii.f52492US, 2, Ascii.f52488RS, 86, 3, Ascii.CAN, 5, 3, 6, 6, Ascii.f52481EM, 4, 2, 19, Ascii.DC2, 86, 19, Ascii.f52490SO, 2, 19, Ascii.CAN, 2, 76, 86, Ascii.f52481EM, 55, 62, Utf8.REPLACEMENT_BYTE, 34, 57, 62, 55, 112, 34, 53, 55, 57, Utf8.REPLACEMENT_BYTE, 62, 112, 39, 57, 36, 56, 112, 37, 62, 35, 37, 32, 32, Utf8.REPLACEMENT_BYTE, 34, 36, 53, 52, 112, Utf8.REPLACEMENT_BYTE, 34, 57, 55, 57, 62, 106, 112, 84, 122, 115, 114, 111, 116, 115, 122, 61, 111, 120, 122, 116, 114, 115, 61, 106, 116, 105, 117, 114, 104, 105, 61, 124, 115, 61, 120, 101, 105, 120, 115, 105, 37, Ascii.f52493VT, 2, 3, Ascii.f52488RS, 5, 2, Ascii.f52493VT, 76, Ascii.f52488RS, 9, Ascii.f52493VT, 5, 3, 2, 76, Ascii.ESC, 5, Ascii.CAN, 4, 3, Ascii.f52481EM, Ascii.CAN, 76, Ascii.f52480CR, 2, 76, 3, Ascii.f52488RS, 5, Ascii.f52493VT, 5, 2, 112, 94, 87, 86, 75, 80, 87, 94, Ascii.f52481EM, 76, 87, 74, 76, 73, 73, 86, 75, 77, 92, 93, Ascii.f52481EM, 77, 88, 94, 3, Ascii.f52481EM, 99, 68, 92, 75, 70, 67, 78, 10, 73, 79, 70, 70, 10, 88, 79, 89, 69, 70, 95, 94, 67, 69, 68, 10, 123, 92, 68, 83, 94, 91, 86, Ascii.DC2, 87, 74, 66, 64, 87, 65, 65, 91, 93, 92, Ascii.DC2, 84, 93, 64, Ascii.DC2, 84, 93, 92, 70, 97, 91, 72, 87, 8, Ascii.DC2, Ascii.NAK, 32, 7, Ascii.f52492US, 8, 5, 0, Ascii.f52480CR, 73, 7, Ascii.f52483FS, 4, Ascii.f52493VT, Ascii.f52482FF, Ascii.ESC, 73, 6, Ascii.f52489SI, 73, Ascii.f52482FF, 7, Ascii.f52484GS, Ascii.ESC, 0, Ascii.f52482FF, Ascii.SUB, 73, Ascii.f52489SI, 6, Ascii.ESC, 73, Ascii.f52489SI, 6, 7, Ascii.f52484GS, 58, 0, 19, Ascii.f52482FF, 83, 73, Ascii.f52481EM, 62, 38, 49, 60, 57, 52, 112, 37, 62, 57, 36, 112, 54, Utf8.REPLACEMENT_BYTE, 34, 112, 54, Utf8.REPLACEMENT_BYTE, 62, 36, 3, 57, 42, 53, 106, 112, 119, Ascii.ETB, 59, 54, 60, 53, 40, 55, Utf8.REPLACEMENT_BYTE, 62, 122, 46, 51, 55, Utf8.REPLACEMENT_BYTE, 122, Utf8.REPLACEMENT_BYTE, 34, 42, 40, Utf8.REPLACEMENT_BYTE, 41, 41, 51, 53, 52, 96, 122, 73, 113, 104, 112, 109, 116, 104, 97, 36, 114, 101, 104, 113, 97, 119, 36, 109, 106, 36, 98, 107, 106, 112, 87, 109, 126, 97, 36, 101, 112, 112, 118, 109, 102, 113, 112, 97, 42, 36, 84, 109, 103, 111, 109, 106, 99, 36, 112, 108, 97, 36, 119, 97, 103, 107, 106, 96, 36, 114, 101, 104, 113, 97, 36, 98, 107, 118, 36, 114, 97, 118, 112, 109, 103, 101, 104, 36, 98, 107, 106, 112, 36, 119, 109, 126, 97, 36, 101, 106, 96, 36, 109, 99, 106, 107, 118, 109, 106, 99, 36, 112, 108, 97, 36, 98, 109, 118, 119, 112, 42, 40, Ascii.f52490SO, Ascii.f52493VT, Ascii.f52493VT, 9, Ascii.f52488RS, 8, 8, Ascii.DC2, Ascii.NAK, Ascii.f52483FS, 91, Ascii.f52493VT, Ascii.SUB, 9, 8, Ascii.f52488RS, 9, 91, Ascii.f52488RS, 9, 9, Ascii.DC4, 9, 99, 67, 90, 91, 115, 82, 84, 88, 83, 82, 69, 117, 78, 65, 66, 76, 69, 0, 84, 79, 0, 68, 69, 67, 79, 68, 69, 0, 83, 79, 85, 82, 67, 69, Ascii.f52490SO, 53, 62, 35, 43, 62, 56, 47, 62, Utf8.REPLACEMENT_BYTE, 123, 62, 41, 41, 52, 41, 123, 44, 51, 62, 53, 123, 41, 62, 58, Utf8.REPLACEMENT_BYTE, 50, 53, 60, 123, 50, 53, 43, 46, 47, 117, 68, 107, 51, Ascii.NAK, 99, 99, Ascii.DLE, 123, 102, 114, Ascii.SYN, 97, 101, 98, 116, Ascii.DLE, 123, 102, 114, Ascii.SYN, 96, 98, 99, 59, 51, 55, 46, 38, 55, 110, 98, 111, 107, Ascii.f52484GS, 110, 5, Ascii.CAN, Ascii.f52482FF, 104, Ascii.f52488RS, Ascii.f52484GS, 10, Ascii.f52489SI, 105, Ascii.ESC, 110, 5, Ascii.CAN, Ascii.f52482FF, 104, Ascii.f52488RS, Ascii.f52483FS, 10, Ascii.f52483FS, Ascii.f52484GS, 93, 73, 88, 73, 70, 73, 88, 70, 73, 83, 73, 65, Ascii.f52483FS, 17, 45, 91, 40, 67, 94, 74, 46, 40, 67, 94, 74, 46, 88, 90, 73, 91, 40, 67, 94, 74, 46, 40, 67, 94, 74, 46, 90, 73, 91, 40, 67, 94, 74, 46, 40, 67, 94, 74, 46, 90, 91, 76, 73, 91, 47, 93, 40, 67, 94, 74, 46, 88, 90, Ascii.f52489SI, 73, 91, 40, 67, 94, 74, 46, 40, 67, 94, 74, 46, 90, 91, 76, 73, 47, 93, 91, 40, 67, 94, 74, 46, 88, 90, 90, 76, 90, 76, 87, 39, 81, 37, Ascii.f52484GS, 82, 80, 89, 81, 37, Ascii.f52484GS, 82, 80, 93, 40, 94, 42, Ascii.DC2, 93, 42, 88, 73, 42, Ascii.DC2, 92, 73, 95, 83, 86, 94, 42, Ascii.DC2, 93, 42, 88, 73, 42, Ascii.DC2, 92, 73, 95, 83, 82, 111, 104, 122, 107, 124, 72, 75, 73, 65, 77, 88, 69, 95, 68, 78, 105, 69, 
                        70, 69, 88, 70, 65, 67, 77, 74, Ascii.SUB, Ascii.ETB, Ascii.f52483FS, 1, 36, 41, 42, 34, 116, 100, 10, Ascii.f52482FF, 5, 5, 59, Ascii.f52482FF, Ascii.SUB, 6, 5, Ascii.f52483FS, Ascii.f52484GS, 0, 6, 7, 84, 82, 89, 67, 82, 69, 0, Ascii.f52482FF, Ascii.f52489SI, Ascii.f52482FF, 17, 37, 40, 50, 49, 45, 32, 56, 0, 45, 40, 38, 47, 98, 111, 112, 55, 38, 33, 121, 113, 107, 96, 106, 40, 53, 57, 40, 35, 57, 96, 74, 67, 66, 88, 106, 77, 65, 69, 64, 85, 80, 89, 88, 66, 101, 95, 76, 83, 0, 9, 8, Ascii.DC2, 53, Ascii.DC2, Ascii.f52492US, 10, 3, 118, Ascii.DEL, 126, 100, 71, 117, 121, 119, 120, 100, Ascii.NAK, 1, Ascii.DC2, Ascii.f52488RS, Ascii.SYN, 33, Ascii.DC2, 7, Ascii.SYN, 105, 125, 110, 98, 106, 93, 110, 123, 106, 66, 122, 99, 123, 102, Ascii.DEL, 99, 102, 106, 125, 58, 46, 61, 49, 57, Ascii.f52490SO, 61, 40, 57, 17, 41, 48, 40, 53, 44, 48, 53, 57, 46, 124, 56, 51, 57, 47, 50, 123, 40, 124, 52, 61, 42, 57, 124, 110, 124, 44, 61, 46, 40, 47, 64, 43, 38, 34, 39, 45, 49, 49, 53, Ascii.DEL, 106, 106, 50, 50, 50, 107, 50, 118, 107, 42, 55, 34, 106, 43, 54, 106, 49, 49, 40, 41, 102, 53, 36, 55, 36, 40, 32, 49, 32, 55, 91, 86, 75, 86, 67, 78, 75, 65, Ascii.f52493VT, 6, Ascii.f52488RS, 8, Ascii.DC2, 19, 118, Ascii.DEL, 124, 110, Ascii.f52480CR, 8, Ascii.f52489SI, 4, Ascii.NAK, 9, 19, Ascii.f52490SO, Ascii.DC4, 6, 9, Ascii.SUB, 52, 60, 45, 56, 61, 56, 45, 56, 122, 100, 17, Ascii.DLE, 19, Ascii.SYN, 17, Ascii.SUB, Ascii.f52493VT, Ascii.ETB, Ascii.f52480CR, Ascii.DLE, 10, Ascii.CAN, Ascii.ETB, 64, 65, 91, 64, 74, 75, 92, 66, 71, 64, 75, Ascii.f52481EM, 4, Ascii.f52492US, 17, Ascii.f52492US, Ascii.CAN, 45, 110, 102, Ascii.DC4, 3, 1, Ascii.f52489SI, 9, 8, 125, 102, 104, 103, 123, 124, 56, 38, 59, Utf8.REPLACEMENT_BYTE, 46, 113, 47, 42, Utf8.REPLACEMENT_BYTE, 42, Ascii.f52484GS, 3, Ascii.f52488RS, Ascii.SUB, Ascii.f52493VT, 84, 7, 3, Ascii.f52489SI, 9, Ascii.f52493VT, 49, 47, 50, 54, 39, 120, 43, 44, 36, 45, 48, 47, 35, 54, 43, 45, 44, 58, 57, 40, 39, 40, 47, 58, 41, 47, 82, 85, 88, 77, 68, Ascii.DEL, 120, 117, 96, 101, 98, 107, 51, 53, 34, 6, 50, 33, 45, 37, Ascii.DC2, 33, 52, 37, Ascii.f52482FF, 106, 123, 102, 106, 95, 114, 119, 121, 112, Ascii.SYN, 7, Ascii.SUB, Ascii.SYN, 38, 7, 1, Ascii.f52480CR, Ascii.DLE, 3, Ascii.SYN, Ascii.f52493VT, Ascii.f52480CR, Ascii.f52482FF, 52, 41, 35, 43, Ascii.DC2, 33, 52, 37, 70, 70, 76, 87, 93, 92, 75, 85, 80, 87, 92};
                        String[] strArr = A02;
                        if (strArr[6].charAt(31) != strArr[7].charAt(31)) {
                            throw new RuntimeException();
                        }
                        A02[3] = "o1LT8QyoUiXDPP";
                    }

                    static {
                        A0A();
                        A06 = Pattern.compile(A08(856, 85, 53));
                        A08 = Pattern.compile(A08(819, 37, BuildConfig.API_LEVEL));
                        A07 = Pattern.compile(A08(790, 29, 13));
                        A09 = Pattern.compile(A08(954, 29, 48));
                        A05 = Pattern.compile(A08(941, 13, 63));
                        A04 = new C8034GF(30.0f, 1, 1);
                        A03 = new C8033GE(32, 15);
                    }

                    {
                        A08(717, 11, 113);
                        try {
                            this.A00 = XmlPullParserFactory.newInstance();
                            this.A00.setNamespaceAware(true);
                        } catch (XmlPullParserException e3) {
                            throw new RuntimeException(A08(5, 45, 36), e3);
                        }
                    }

                    private C8033GE A01(XmlPullParser xmlPullParser, C8033GE c8033ge) throws C8013Fu {
                        String attributeValue = xmlPullParser.getAttributeValue(A08(1183, 35, 3), A08(1018, 14, 47));
                        if (attributeValue == null) {
                            return c8033ge;
                        }
                        Matcher matcher = A05.matcher(attributeValue);
                        boolean zMatches = matcher.matches();
                        String strA08 = A08(142, 36, 81);
                        String strA09 = A08(717, 11, 113);
                        if (!zMatches) {
                            String cellResolution = strA08 + attributeValue;
                            Log.w(strA09, cellResolution);
                            return c8033ge;
                        }
                        try {
                            String cellResolution2 = matcher.group(1);
                            int i3 = Integer.parseInt(cellResolution2);
                            String cellResolution3 = matcher.group(2);
                            int i4 = Integer.parseInt(cellResolution3);
                            if (i3 != 0 && i4 != 0) {
                                return new C8033GE(i3, i4);
                            }
                            StringBuilder sb = new StringBuilder();
                            String cellResolution4 = A08(430, 24, 108);
                            StringBuilder sbAppend = sb.append(cellResolution4).append(i3);
                            String cellResolution5 = A08(0, 1, 107);
                            throw new C8013Fu(sbAppend.append(cellResolution5).append(i4).toString());
                        } catch (NumberFormatException unused) {
                            String cellResolution6 = strA08 + attributeValue;
                            Log.w(strA09, cellResolution6);
                            return c8033ge;
                        }
                    }

                    private C8034GF A02(XmlPullParser xmlPullParser) throws C8013Fu {
                        int i3 = 30;
                        String strA08 = A08(IronSourceConstants.RV_API_IS_CAPPED_TRUE, 9, 53);
                        String strA09 = A08(1183, 35, 3);
                        String attributeValue = xmlPullParser.getAttributeValue(strA09, strA08);
                        if (attributeValue != null) {
                            i3 = Integer.parseInt(attributeValue);
                        }
                        float f3 = 1.0f;
                        String attributeValue2 = xmlPullParser.getAttributeValue(strA09, A08(1119, 19, 73));
                        if (attributeValue2 != null) {
                            String[] strArrA0l = AbstractC8161IK.A0l(attributeValue2, A08(0, 1, 107));
                            if (strArrA0l.length == 2) {
                                int frameRate = Integer.parseInt(strArrA0l[0]);
                                float f4 = frameRate;
                                int frameRate2 = Integer.parseInt(strArrA0l[1]);
                                f3 = f4 / frameRate2;
                            } else {
                                String frameRateString = A08(1138, 40, 26);
                                throw new C8013Fu(frameRateString);
                            }
                        }
                        int i4 = A04.A01;
                        String attributeValue3 = xmlPullParser.getAttributeValue(strA09, A08(1362, 12, 6));
                        if (attributeValue3 != null) {
                            i4 = Integer.parseInt(attributeValue3);
                        }
                        int i5 = A04.A02;
                        String attributeValue4 = xmlPullParser.getAttributeValue(strA09, A08(1398, 8, 6));
                        if (attributeValue4 != null) {
                            i5 = Integer.parseInt(attributeValue4);
                        }
                        return new C8034GF(i3 * f3, i4, i5);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:20:0x0096  */
                    private C8036GH A04(XmlPullParser xmlPullParser, C8033GE c8033ge) {
                        String strA00 = AbstractC8162IL.A00(xmlPullParser, A08(1218, 2, 116));
                        if (strA00 == null) {
                            return null;
                        }
                        String strA01 = AbstractC8162IL.A00(xmlPullParser, A08(1282, 6, 48));
                        String strA08 = A08(717, 11, 113);
                        if (strA01 != null) {
                            Matcher matcher = A09.matcher(strA01);
                            if (matcher.matches()) {
                                byte b4 = 1;
                                try {
                                    float f3 = Float.parseFloat(matcher.group(1)) / 100.0f;
                                    float f4 = Float.parseFloat(matcher.group(2)) / 100.0f;
                                    String strA02 = AbstractC8162IL.A00(xmlPullParser, A08(1066, 6, 11));
                                    if (strA02 != null) {
                                        Matcher matcher2 = A09.matcher(strA02);
                                        if (matcher2.matches()) {
                                            try {
                                                float width = Float.parseFloat(matcher2.group(1)) / 100.0f;
                                                float f5 = Float.parseFloat(matcher2.group(2)) / 100.0f;
                                                int i3 = 0;
                                                String strA03 = AbstractC8162IL.A00(xmlPullParser, A08(IronSourceError.ERROR_IS_ALL_SMASHES_SESSION_CAPPED, 12, 7));
                                                if (strA03 != null) {
                                                    String strA0M = AbstractC8161IK.A0M(strA03);
                                                    switch (strA0M.hashCode()) {
                                                        case -1364013995:
                                                            if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                                b4 = -1;
                                                            } else {
                                                                b4 = 0;
                                                            }
                                                            break;
                                                        case 92734940:
                                                            if (!strA0M.equals(A08(983, 5, 72))) {
                                                                b4 = -1;
                                                            }
                                                            break;
                                                        default:
                                                            b4 = -1;
                                                            break;
                                                    }
                                                    switch (b4) {
                                                        case 0:
                                                            i3 = 1;
                                                            f4 += f5 / 2.0f;
                                                            break;
                                                        case 1:
                                                            i3 = 2;
                                                            f4 += f5;
                                                            break;
                                                    }
                                                }
                                                int lineAnchor = c8033ge.A01;
                                                return new C8036GH(strA00, f3, f4, 0, i3, width, 1, 1.0f / lineAnchor);
                                            } catch (NumberFormatException unused) {
                                                Log.w(strA08, A08(178, 39, 79) + strA01);
                                                return null;
                                            }
                                        }
                                        Log.w(strA08, A08(256, 41, 48) + strA01);
                                        return null;
                                    }
                                    if (A02[5].charAt(13) == 'p') {
                                        String[] strArr = A02;
                                        strArr[6] = "dhqlpsLC5WagVEdGwRptFx7biaDz0NZi";
                                        strArr[7] = "azoOFIoYAKi5Ld8sxOStbAiEzPz3JTBi";
                                        Log.w(strA08, A08(338, 33, 91));
                                        return null;
                                    }
                                } catch (NumberFormatException unused2) {
                                    Log.w(strA08, A08(217, 39, 48) + strA01);
                                    return null;
                                }
                            } else {
                                Log.w(strA08, A08(297, 41, 22) + strA01);
                                return null;
                            }
                        } else {
                            String strA09 = A08(371, 33, 42);
                            if (A02[5].charAt(13) == 'p') {
                                A02[0] = "lDCdMRxypowSXCEQ3GYTTCytanBmrDPY";
                                Log.w(strA08, strA09);
                                return null;
                            }
                        }
                        throw new RuntimeException();
                    }

                    private C8041GM A05(C8041GM c8041gm) {
                        return c8041gm == null ? new C8041GM() : c8041gm;
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:109:0x020e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
                    /* JADX WARN: Code duplicated, block: B:112:0x0299 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:114:0x0028 A[DONT_GENERATE, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:131:0x0028 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:135:0x0028 A[DONT_GENERATE, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:136:0x0028 A[DONT_GENERATE, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:13:0x0046  */
                    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
                    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
                    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
                    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
                    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
                    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
                    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
                    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
                    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
                    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
                    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
                    /* JADX WARN: Code duplicated, block: B:33:0x00c1  */
                    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
                    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
                    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
                    /* JADX WARN: Code duplicated, block: B:40:0x00e6  */
                    /* JADX WARN: Code duplicated, block: B:42:0x00f5  */
                    /* JADX WARN: Code duplicated, block: B:43:0x00f7  */
                    /* JADX WARN: Code duplicated, block: B:45:0x0106  */
                    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:49:0x0119  */
                    /* JADX WARN: Code duplicated, block: B:51:0x0128  */
                    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
                    /* JADX WARN: Code duplicated, block: B:55:0x013a  */
                    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
                    /* JADX WARN: Code duplicated, block: B:57:0x0152  */
                    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
                    /* JADX WARN: Code duplicated, block: B:59:0x016a  */
                    /* JADX WARN: Code duplicated, block: B:60:0x0176  */
                    /* JADX WARN: Code duplicated, block: B:61:0x018d  */
                    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
                    /* JADX WARN: Code duplicated, block: B:65:0x01c4  */
                    /* JADX WARN: Code duplicated, block: B:68:0x01f1  */
                    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
                    /* JADX WARN: Code duplicated, block: B:70:0x0204  */
                    private C8041GM A06(XmlPullParser xmlPullParser, C8041GM c8041gm) {
                        byte b4;
                        String strA0M;
                        int attributeCount;
                        String strA0M2;
                        int attributeCount2;
                        C8041GM c8041gmA05;
                        String strA08;
                        int i3;
                        int attributeCount3 = xmlPullParser.getAttributeCount();
                        for (int i4 = 0; i4 < attributeCount3; i4++) {
                            String attributeValue = xmlPullParser.getAttributeValue(i4);
                            String attributeName = xmlPullParser.getAttributeName(i4);
                            int attributeCount4 = attributeName.hashCode();
                            byte b5 = 4;
                            byte b6 = 2;
                            switch (attributeCount4) {
                                case -1550943582:
                                    if (attributeName.equals(A08(1091, 9, 32))) {
                                        b4 = 6;
                                    } else {
                                        b4 = -1;
                                    }
                                    String strA09 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            try {
                                                int attributeCount5 = AbstractC8125Hk.A03(attributeValue);
                                                c8041gm.A0A(attributeCount5);
                                            } catch (IllegalArgumentException unused) {
                                                Log.w(strA09, A08(50, 33, 83) + attributeValue);
                                            }
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            try {
                                                int attributeCount6 = AbstractC8125Hk.A03(attributeValue);
                                                c8041gm.A0B(attributeCount6);
                                            } catch (IllegalArgumentException unused2) {
                                                Log.w(strA09, A08(83, 28, 28) + attributeValue);
                                            }
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            try {
                                                c8041gm = A05(c8041gm);
                                                A0B(attributeValue, c8041gm);
                                            } catch (C8013Fu unused3) {
                                                Log.w(strA09, A08(InterfaceC13347c3.d.b.f99518i, 31, 96) + attributeValue);
                                            }
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                                case -1224696685:
                                    if (attributeName.equals(A08(1073, 10, 106))) {
                                        b4 = 3;
                                    } else {
                                        b4 = -1;
                                    }
                                    String strA010 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount7 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0A(attributeCount7);
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount8 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0B(attributeCount8);
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            c8041gm = A05(c8041gm);
                                            A0B(attributeValue, c8041gm);
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                                case -1065511464:
                                    if (attributeName.equals(A08(1375, 9, 88))) {
                                        b4 = 7;
                                    } else {
                                        b4 = -1;
                                    }
                                    String strA011 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount9 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0A(attributeCount9);
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount10 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0B(attributeCount10);
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            c8041gm = A05(c8041gm);
                                            A0B(attributeValue, c8041gm);
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                                case -879295043:
                                    if (attributeName.equals(A08(1384, 14, 36))) {
                                        b4 = 8;
                                    } else {
                                        b4 = -1;
                                    }
                                    String strA012 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount11 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0A(attributeCount11);
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount12 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0B(attributeCount12);
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            c8041gm = A05(c8041gm);
                                            A0B(attributeValue, c8041gm);
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                                case -734428249:
                                    String[] strArr = A02;
                                    String str2 = strArr[6];
                                    String str3 = strArr[7];
                                    int i5 = str2.charAt(31);
                                    int attributeCount13 = str3.charAt(31);
                                    if (i5 == attributeCount13) {
                                        String[] strArr2 = A02;
                                        strArr2[1] = "r2BCbcpgAwE6PoxX7IVYlY";
                                        strArr2[2] = "VSzXWCem4uU9iZ8UK3byg9";
                                        if (attributeName.equals(A08(IronSourceConstants.RV_API_SHOW_CALLED, 10, 86))) {
                                            b4 = 5;
                                        } else {
                                            b4 = -1;
                                        }
                                        String strA013 = A08(717, 11, 113);
                                        switch (b4) {
                                            case 0:
                                                if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                    c8041gm = A05(c8041gm).A0G(attributeValue);
                                                }
                                                break;
                                            case 1:
                                                c8041gm = A05(c8041gm);
                                                int attributeCount14 = AbstractC8125Hk.A03(attributeValue);
                                                c8041gm.A0A(attributeCount14);
                                                break;
                                            case 2:
                                                c8041gm = A05(c8041gm);
                                                int attributeCount15 = AbstractC8125Hk.A03(attributeValue);
                                                c8041gm.A0B(attributeCount15);
                                                break;
                                            case 3:
                                                c8041gm = A05(c8041gm).A0F(attributeValue);
                                                break;
                                            case 4:
                                                c8041gm = A05(c8041gm);
                                                A0B(attributeValue, c8041gm);
                                                break;
                                            case 5:
                                                c8041gmA05 = A05(c8041gm);
                                                strA08 = A08(1012, 4, 0);
                                                i3 = A02[4].length();
                                                if (i3 == 17) {
                                                    A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                                    c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                                }
                                                break;
                                            case 6:
                                                c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                                break;
                                            case 7:
                                                strA0M = AbstractC8161IK.A0M(attributeValue);
                                                attributeCount = strA0M.hashCode();
                                                switch (attributeCount) {
                                                    case -1364013995:
                                                        if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                            b5 = -1;
                                                        }
                                                        break;
                                                    case 100571:
                                                        if (strA0M.equals(A08(1063, 3, 72))) {
                                                            b5 = 3;
                                                        } else {
                                                            b5 = -1;
                                                        }
                                                        break;
                                                    case 3317767:
                                                        if (strA0M.equals(A08(1232, 4, 92))) {
                                                            b5 = 0;
                                                        } else {
                                                            b5 = -1;
                                                        }
                                                        break;
                                                    case 108511772:
                                                        if (strA0M.equals(A08(1297, 5, 73))) {
                                                            b5 = 2;
                                                        } else {
                                                            b5 = -1;
                                                        }
                                                        break;
                                                    case 109757538:
                                                        if (strA0M.equals(A08(1345, 5, 29))) {
                                                            b5 = 1;
                                                        } else {
                                                            b5 = -1;
                                                        }
                                                        break;
                                                    default:
                                                        b5 = -1;
                                                        break;
                                                }
                                                switch (b5) {
                                                    case 0:
                                                        c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                        break;
                                                    case 1:
                                                        c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                        break;
                                                    case 2:
                                                        c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                        break;
                                                    case 3:
                                                        c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                        break;
                                                    case 4:
                                                        c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                        break;
                                                }
                                                break;
                                            case 8:
                                                strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                                attributeCount2 = strA0M2.hashCode();
                                                switch (attributeCount2) {
                                                    case -1461280213:
                                                        if (strA0M2.equals(A08(1271, 11, 104))) {
                                                            b6 = 3;
                                                        } else {
                                                            b6 = -1;
                                                        }
                                                        break;
                                                    case -1026963764:
                                                        if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                            b6 = -1;
                                                        }
                                                        break;
                                                    case 913457136:
                                                        if (strA0M2.equals(A08(1258, 13, 57))) {
                                                            b6 = 1;
                                                        } else {
                                                            b6 = -1;
                                                        }
                                                        break;
                                                    case 1679736913:
                                                        if (strA0M2.equals(A08(1236, 11, 39))) {
                                                            b6 = 0;
                                                        } else {
                                                            b6 = -1;
                                                        }
                                                        break;
                                                    default:
                                                        b6 = -1;
                                                        break;
                                                }
                                                switch (b6) {
                                                    case 0:
                                                        c8041gm = A05(c8041gm).A0J(true);
                                                        break;
                                                    case 1:
                                                        c8041gm = A05(c8041gm).A0J(false);
                                                        break;
                                                    case 2:
                                                        c8041gm = A05(c8041gm).A0K(true);
                                                        break;
                                                    case 3:
                                                        c8041gm = A05(c8041gm).A0K(false);
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                    }
                                    throw new RuntimeException();
                                case 3355:
                                    if (attributeName.equals(A08(1218, 2, 116))) {
                                        b4 = 0;
                                    } else {
                                        b4 = -1;
                                    }
                                    String strA014 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount16 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0A(attributeCount16);
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount17 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0B(attributeCount17);
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            c8041gm = A05(c8041gm);
                                            A0B(attributeValue, c8041gm);
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                                case 94842723:
                                    if (attributeName.equals(A08(IronSourceError.ERROR_RV_SHOW_EXCEPTION, 5, 37))) {
                                        b4 = 2;
                                    } else {
                                        b4 = -1;
                                    }
                                    String strA015 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount18 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0A(attributeCount18);
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount19 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0B(attributeCount19);
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            c8041gm = A05(c8041gm);
                                            A0B(attributeValue, c8041gm);
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                                case 365601008:
                                    if (attributeName.equals(A08(1083, 8, InterfaceC13347c3.d.b.f99519j))) {
                                        b4 = 4;
                                    } else {
                                        b4 = -1;
                                    }
                                    String strA016 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount110 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0A(attributeCount110);
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount111 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0B(attributeCount111);
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            c8041gm = A05(c8041gm);
                                            A0B(attributeValue, c8041gm);
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                                case 1287124693:
                                    if (attributeName.equals(A08(988, 15, 108))) {
                                        b4 = 1;
                                    } else {
                                        b4 = -1;
                                    }
                                    String strA017 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount112 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0A(attributeCount112);
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount113 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0B(attributeCount113);
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            c8041gm = A05(c8041gm);
                                            A0B(attributeValue, c8041gm);
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                                default:
                                    b4 = -1;
                                    String strA018 = A08(717, 11, 113);
                                    switch (b4) {
                                        case 0:
                                            if (A08(1350, 5, InterfaceC13347c3.d.b.f99513d).equals(xmlPullParser.getName())) {
                                                c8041gm = A05(c8041gm).A0G(attributeValue);
                                            }
                                            break;
                                        case 1:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount114 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0A(attributeCount114);
                                            break;
                                        case 2:
                                            c8041gm = A05(c8041gm);
                                            int attributeCount115 = AbstractC8125Hk.A03(attributeValue);
                                            c8041gm.A0B(attributeCount115);
                                            break;
                                        case 3:
                                            c8041gm = A05(c8041gm).A0F(attributeValue);
                                            break;
                                        case 4:
                                            c8041gm = A05(c8041gm);
                                            A0B(attributeValue, c8041gm);
                                            break;
                                        case 5:
                                            c8041gmA05 = A05(c8041gm);
                                            strA08 = A08(1012, 4, 0);
                                            i3 = A02[4].length();
                                            if (i3 == 17) {
                                                throw new RuntimeException();
                                            }
                                            A02[0] = "yrvVxtIDciql8HLlyPVX9f0c1nZtUr6R";
                                            c8041gm = c8041gmA05.A0H(strA08.equalsIgnoreCase(attributeValue));
                                            break;
                                            break;
                                        case 6:
                                            c8041gm = A05(c8041gm).A0I(A08(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, 6, 100).equalsIgnoreCase(attributeValue));
                                            break;
                                        case 7:
                                            strA0M = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount = strA0M.hashCode();
                                            switch (attributeCount) {
                                                case -1364013995:
                                                    if (!strA0M.equals(A08(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 6, 113))) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (strA0M.equals(A08(1063, 3, 72))) {
                                                        b5 = 3;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 3317767:
                                                    if (strA0M.equals(A08(1232, 4, 92))) {
                                                        b5 = 0;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 108511772:
                                                    if (strA0M.equals(A08(1297, 5, 73))) {
                                                        b5 = 2;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 109757538:
                                                    if (strA0M.equals(A08(1345, 5, 29))) {
                                                        b5 = 1;
                                                    } else {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_NORMAL);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_OPPOSITE);
                                                    break;
                                                case 4:
                                                    c8041gm = A05(c8041gm).A0D(Layout.Alignment.ALIGN_CENTER);
                                                    break;
                                            }
                                            break;
                                        case 8:
                                            strA0M2 = AbstractC8161IK.A0M(attributeValue);
                                            attributeCount2 = strA0M2.hashCode();
                                            switch (attributeCount2) {
                                                case -1461280213:
                                                    if (strA0M2.equals(A08(1271, 11, 104))) {
                                                        b6 = 3;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case -1026963764:
                                                    if (!strA0M2.equals(A08(1408, 9, 127))) {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 913457136:
                                                    if (strA0M2.equals(A08(1258, 13, 57))) {
                                                        b6 = 1;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                case 1679736913:
                                                    if (strA0M2.equals(A08(1236, 11, 39))) {
                                                        b6 = 0;
                                                    } else {
                                                        b6 = -1;
                                                    }
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            switch (b6) {
                                                case 0:
                                                    c8041gm = A05(c8041gm).A0J(true);
                                                    break;
                                                case 1:
                                                    c8041gm = A05(c8041gm).A0J(false);
                                                    break;
                                                case 2:
                                                    c8041gm = A05(c8041gm).A0K(true);
                                                    break;
                                                case 3:
                                                    c8041gm = A05(c8041gm).A0K(false);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        }
                        return c8041gm;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.facebook.ads.redexgen.core.AbstractC7879DP
                    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
                    public final C9080XI A0b(byte[] bArr, int i3, boolean z2) throws C8013Fu {
                        try {
                            XmlPullParser xmlPullParserNewPullParser = this.A00.newPullParser();
                            HashMap map = new HashMap();
                            Map<String, TtmlRegion> regionMap = new HashMap<>();
                            regionMap.put(A08(0, 0, 90), new C8036GH(null));
                            try {
                                xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i3), null);
                                C9080XI c9080xi = null;
                                ArrayDeque arrayDeque = new ArrayDeque();
                                int i4 = 0;
                                C8034GF c8034gfA02 = A04;
                                C8033GE c8033geA01 = A03;
                                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                                    C8035GG c8035gg = (C8035GG) arrayDeque.peek();
                                    if (i4 == 0) {
                                        String name = xmlPullParserNewPullParser.getName();
                                        String strA08 = A08(1406, 2, 116);
                                        if (eventType == 2) {
                                            if (strA08.equals(name)) {
                                                c8034gfA02 = A02(xmlPullParserNewPullParser);
                                                c8033geA01 = A01(xmlPullParserNewPullParser, A03);
                                            }
                                            boolean zA0C = A0C(name);
                                            String strA09 = A08(717, 11, 113);
                                            if (!zA0C) {
                                                Log.i(strA09, A08(404, 26, 127) + xmlPullParserNewPullParser.getName());
                                                i4++;
                                            } else if (A08(1179, 4, 5).equals(name)) {
                                                A09(xmlPullParserNewPullParser, map, regionMap, c8033geA01);
                                            } else {
                                                try {
                                                    C8035GG node = A03(xmlPullParserNewPullParser, c8035gg, regionMap, c8034gfA02);
                                                    arrayDeque.push(node);
                                                    if (c8035gg != null) {
                                                        c8035gg.A0E(node);
                                                    }
                                                } catch (C8013Fu e3) {
                                                    Log.w(strA09, A08(693, 24, 61), e3);
                                                    i4++;
                                                    if (A02[4].length() != 17) {
                                                        throw new RuntimeException();
                                                    }
                                                    A02[3] = "wLwBbwjFX";
                                                }
                                            }
                                        } else if (eventType != 4) {
                                            if (eventType == 3) {
                                                if (xmlPullParserNewPullParser.getName().equals(strA08)) {
                                                    c9080xi = new C9080XI((C8035GG) arrayDeque.peek(), map, regionMap);
                                                }
                                                arrayDeque.pop();
                                            }
                                        } else {
                                            c8035gg.A0E(C8035GG.A04(xmlPullParserNewPullParser.getText()));
                                        }
                                    } else if (eventType == 2) {
                                        i4++;
                                    } else if (eventType == 3) {
                                        i4--;
                                    }
                                    xmlPullParserNewPullParser.next();
                                }
                                return c9080xi;
                            } catch (IOException e4) {
                                e = e4;
                                throw new IllegalStateException(A08(751, 36, 29), e);
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                throw new C8013Fu(A08(728, 23, 102), e);
                            }
                        } catch (IOException e6) {
                            e = e6;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                        }
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
                    public static void A0B(String str2, C8041GM c8041gm) throws C8013Fu {
                        Matcher matcher;
                        byte b4;
                        String[] strArrA0l = AbstractC8161IK.A0l(str2, A08(787, 3, 94));
                        if (strArrA0l.length == 1) {
                            Pattern pattern = A07;
                            if (A02[4].length() != 17) {
                                throw new RuntimeException();
                            }
                            A02[3] = "DcJ2SXub95tq9AheLlcOmjYh8kVu";
                            matcher = pattern.matcher(str2);
                        } else if (strArrA0l.length == 2) {
                            matcher = A07.matcher(strArrA0l[1]);
                            Log.w(A08(717, 11, 113), A08(583, InterfaceC13347c3.d.b.f99517h, 66));
                        } else {
                            throw new C8013Fu(A08(488, 40, 47) + strArrA0l.length + A08(4, 1, 46));
                        }
                        boolean zMatches = matcher.matches();
                        String strA08 = A08(2, 2, 108);
                        if (zMatches) {
                            String strGroup = matcher.group(3);
                            switch (strGroup.hashCode()) {
                                case 37:
                                    if (!strGroup.equals(A08(1, 1, 95))) {
                                        b4 = -1;
                                    } else {
                                        b4 = 2;
                                    }
                                    break;
                                case 3240:
                                    if (!strGroup.equals(A08(IronSourceError.ERROR_DO_IS_LOAD_MISSING_ACTIVITY, 2, 90))) {
                                        b4 = -1;
                                    } else {
                                        b4 = 1;
                                    }
                                    break;
                                case 3592:
                                    if (!strGroup.equals(A08(1289, 2, 88))) {
                                        b4 = -1;
                                    } else {
                                        b4 = 0;
                                    }
                                    break;
                                default:
                                    b4 = -1;
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    c8041gm.A0C(1);
                                    break;
                                case 1:
                                    c8041gm.A0C(2);
                                    break;
                                case 2:
                                    c8041gm.A0C(3);
                                    break;
                                default:
                                    throw new C8013Fu(A08(528, 28, 22) + strGroup + strA08);
                            }
                            c8041gm.A09(Float.valueOf(matcher.group(1)).floatValue());
                            return;
                        }
                        throw new C8013Fu(A08(454, 34, 116) + str2 + strA08);
                    }

                    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
                    public static boolean A0C(String str2) {
                        if (!str2.equals(A08(1406, 2, 116)) && !str2.equals(A08(1179, 4, 5))) {
                            boolean zEquals = str2.equals(A08(1008, 4, 62));
                            if (A02[0].charAt(22) == 'S') {
                                throw new RuntimeException();
                            }
                            A02[3] = "E5HYNNOiriUFt8R2ATYR1tl";
                            if (!zEquals && !str2.equals(A08(1055, 3, 64)) && !str2.equals(A08(1288, 1, 27)) && !str2.equals(A08(1341, 4, 15)) && !str2.equals(A08(C14244x8.f104567l, 2, 80)) && !str2.equals(A08(1350, 5, InterfaceC13347c3.d.b.f99513d)) && !str2.equals(A08(1355, 7, 74))) {
                                if (A02[3].length() == 29) {
                                    throw new RuntimeException();
                                }
                                A02[0] = "op5mOD95onNurLD34PjoeHN8rErjnv6q";
                                if (!str2.equals(A08(1226, 6, 33)) && !str2.equals(A08(1291, 6, 32)) && !str2.equals(A08(1248, 8, 31))) {
                                    boolean zEquals2 = str2.equals(A08(1313, 11, 40));
                                    String[] strArr = A02;
                                    if (strArr[1].length() != strArr[2].length()) {
                                        String[] strArr2 = A02;
                                        strArr2[6] = "Evdruy3r944QMgrROg1CaBLGcGa0F8Li";
                                        strArr2[7] = "grtUNlyk4McEpbwOCeqe0Yf71vkfQFqi";
                                        if (!zEquals2) {
                                            if (str2.equals(A08(IronSourceConstants.RV_AD_UNIT_CAPPED, 10, 13)) && !str2.equals(A08(1324, 17, 4))) {
                                                return false;
                                            }
                                        }
                                    } else {
                                        A02[4] = "By9OHgbswqQHFQwxP";
                                        if (!zEquals2) {
                                            if (str2.equals(A08(IronSourceConstants.RV_AD_UNIT_CAPPED, 10, 13))) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }

                    private String[] A0D(String str2) {
                        String strTrim = str2.trim();
                        return strTrim.isEmpty() ? new String[0] : AbstractC8161IK.A0l(strTrim, A08(787, 3, 94));
                    }
                };
            case 4:
                return new AbstractC7879DP() { // from class: com.facebook.ads.redexgen.X.4Q
                    public static byte[] A01;
                    public static String[] A02 = {"OtT0LVQqk9RRHcQl9suaXVs0lQy2Xi2B", "6vOb", "M1GK", "Q3AOLP3m2yMSgayKU1WrD6hHOweB9S3H", "F1kiItxEw59xVPIC9WgcG0LVYvZuut6s", "hrS3LC0HlCWsxOkana5b4FKEJhzBz64C", "cblU074", "WiaS5fbm8COclwCTLJ"};
                    public static final Pattern A03;
                    public final StringBuilder A00;

                    public static String A02(int i3, int i4, int i5) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
                        int i6 = 0;
                        while (true) {
                            int length = bArrCopyOfRange.length;
                            String[] strArr = A02;
                            if (strArr[2].length() != strArr[1].length()) {
                                throw new RuntimeException();
                            }
                            A02[6] = "OHBI6AMzh";
                            if (i6 >= length) {
                                return new String(bArrCopyOfRange);
                            }
                            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 61);
                            i6++;
                        }
                    }

                    public static void A03() {
                        String[] strArr = A02;
                        if (strArr[3].charAt(27) != strArr[5].charAt(27)) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A02;
                        strArr2[0] = "Nx0nP4euuoKlaME2hNpQquavIXdn2ckR";
                        strArr2[4] = "3saTitcRJ2ReIxQT7kbEn3BtIwhGo3t4";
                        A01 = new byte[]{-12, Ascii.SUB, 42, -10, -14, 10, 8, Ascii.f52489SI, Ascii.f52489SI, 8, Ascii.f52480CR, 6, -65, 8, Ascii.f52480CR, Ascii.NAK, 0, Ascii.f52493VT, 8, 3, -65, 8, Ascii.f52480CR, 3, 4, Ascii.ETB, -39, -65, -83, -59, -61, -54, -54, -61, -56, -63, 122, -61, -56, -48, -69, -58, -61, -66, 122, -50, -61, -57, -61, -56, -63, -108, 122, -39, -5, -24, -8, -17, -10, -54, -21, -23, -11, -22, -21, -8, -83, -58, -67, -48, -56, -67, -69, -52, -67, -68, 120, -67, -58, -68, -27, -4, -77, -79, -79, -56, -61, -79, -27, -19, -76, -78, -61, -78, -56, -79, -27, -19, -76, -78, -61, -79, -27, -19, -76, -78, -75, -79, -27, -19, -76, -78, -78, -27, -4, -77, -74, -74, -57, -27, -4, -77, -79, -79, -56, -61, -79, -27, -19, -76, -78, -61, -78, -56, -79, -27, -19, -76, -78, -61, -79, -27, -19, -76, -78, -75, -79, -27, -19, -76, -78, -78, -56, -27, -4, -77};
                    }

                    static {
                        A03();
                        A03 = Pattern.compile(A02(80, 76, 76));
                    }

                    {
                        A02(53, 13, 73);
                        this.A00 = new StringBuilder();
                    }

                    public static long A00(Matcher matcher, int i3) {
                        long j3 = Long.parseLong(matcher.group(i3 + 1)) * 60 * 60 * 1000;
                        long timestampMs = Long.parseLong(matcher.group(i3 + 2));
                        long j4 = j3 + (timestampMs * 60 * 1000);
                        long timestampMs2 = Long.parseLong(matcher.group(i3 + 3));
                        long j5 = j4 + (timestampMs2 * 1000);
                        long timestampMs3 = Long.parseLong(matcher.group(i3 + 4));
                        return 1000 * (j5 + timestampMs3);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.facebook.ads.redexgen.core.AbstractC7879DP
                    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
                    public final C9081XJ A0b(byte[] bArr, int i3, boolean z2) {
                        String strA02 = A02(53, 13, 73);
                        ArrayList arrayList = new ArrayList();
                        C8135Hu c8135Hu = new C8135Hu();
                        C8145I4 subripData = new C8145I4(bArr, i3);
                        while (true) {
                            String strA0P = subripData.A0P();
                            if (strA0P == null) {
                                break;
                            }
                            if (strA0P.length() != 0) {
                                try {
                                    Integer.parseInt(strA0P);
                                    boolean z3 = false;
                                    String strA0P2 = subripData.A0P();
                                    if (strA0P2 == null) {
                                        Log.w(strA02, A02(66, 14, 27));
                                        break;
                                    }
                                    Matcher matcher = A03.matcher(strA0P2);
                                    if (A02[7].length() != 18) {
                                        throw new RuntimeException();
                                    }
                                    A02[7] = "1qm0qGLZ04MjzjLSxI";
                                    if (matcher.matches()) {
                                        c8135Hu.A04(A00(matcher, 1));
                                        if (!TextUtils.isEmpty(matcher.group(6))) {
                                            z3 = true;
                                            c8135Hu.A04(A00(matcher, 6));
                                        }
                                        this.A00.setLength(0);
                                        while (true) {
                                            String strA0P3 = subripData.A0P();
                                            if (TextUtils.isEmpty(strA0P3)) {
                                                break;
                                            }
                                            if (this.A00.length() > 0) {
                                                this.A00.append(A02(0, 4, 123));
                                            }
                                            this.A00.append(strA0P3.trim());
                                        }
                                        arrayList.add(new C8011Fs(Html.fromHtml(this.A00.toString())));
                                        if (z3) {
                                            arrayList.add(null);
                                        }
                                    } else {
                                        Log.w(strA02, A02(28, 25, 29) + strA0P2);
                                    }
                                } catch (NumberFormatException unused) {
                                    Log.w(strA02, A02(4, 24, 98) + strA0P);
                                }
                            }
                        }
                        C8011Fs[] c8011FsArr = new C8011Fs[arrayList.size()];
                        arrayList.toArray(c8011FsArr);
                        return new C9081XJ(c8011FsArr, c8135Hu.A05());
                    }
                };
            case 5:
                final List<byte[]> list = format.A0P;
                return new AbstractC7879DP(list) { // from class: com.facebook.ads.redexgen.X.46
                    public static byte[] A07;
                    public static String[] A08 = {"sj6Q1BeWjF6K1JUJsYy6pD", "UWU3GT", "YBjsjOcLll", "qdxWVIRB3qQm1B3o2sbKY5IbL9FH0hor", "FAZgRoMoQSemNfZfZZuAf", "nuzZ152GP4LbG", "bCqOeUg8Y6EuywmPRf", "YV0eqaSi"};
                    public static final int A09;
                    public static final int A0A;
                    public float A00;
                    public int A01;
                    public int A02;
                    public int A03;
                    public String A04;
                    public boolean A05;
                    public final C8145I4 A06;

                    public static String A00(int i3, int i4, int i5) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
                        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 52);
                        }
                        return new String(bArrCopyOfRange);
                    }

                    public static void A02() {
                        A07 = new byte[]{33, Ascii.ETB, 0, Ascii.ESC, Ascii.DC4, 8, 36, 111, 59, Ascii.CAN, 57, Utf8.REPLACEMENT_BYTE, 51, 56, 57, 46, 8, 9, Ascii.ESC, 112, 108, 107, Utf8.REPLACEMENT_BYTE, 62, 44, 71, 82, 59, 0, Ascii.f52493VT, Ascii.SYN, Ascii.f52488RS, Ascii.f52493VT, Ascii.f52480CR, Ascii.SUB, Ascii.f52493VT, 10, 78, Ascii.f52484GS, Ascii.ESC, Ascii.f52482FF, Ascii.SUB, 7, Ascii.SUB, 2, Ascii.f52493VT, 78, 8, 1, Ascii.f52483FS, 3, Ascii.f52489SI, Ascii.SUB, 64, Ascii.f52482FF, Ascii.f52488RS, 17, Ascii.f52482FF, 82, Ascii.f52482FF, Ascii.SUB, Ascii.f52480CR, Ascii.SYN, Ascii.f52481EM, 44, 58, 45, 54, 57, 78, 73, 68, 81, 47, 57, 52, 35};
                    }

                    static {
                        A02();
                        A09 = AbstractC8161IK.A08(A00(69, 4, 9));
                        A0A = AbstractC8161IK.A08(A00(73, 4, InterfaceC13347c3.d.b.f99518i));
                    }

                    {
                        super(A00(5, 11, 104));
                        this.A06 = new C8145I4();
                        A07(list);
                    }

                    public static String A01(C8145I4 c8145i4) throws C8013Fu {
                        char firstChar;
                        A08(c8145i4.A04() >= 2);
                        int iA0I = c8145i4.A0I();
                        if (iA0I == 0) {
                            return A00(0, 0, 88);
                        }
                        int iA04 = c8145i4.A04();
                        if (A08[2].length() != 10) {
                            throw new RuntimeException();
                        }
                        A08[2] = "HPbsPvSCkr";
                        if (iA04 >= 2 && ((firstChar = c8145i4.A02()) == 65279 || firstChar == 65534)) {
                            return c8145i4.A0T(iA0I, Charset.forName(A00(16, 6, 105)));
                        }
                        String strA00 = A00(22, 5, 94);
                        String[] strArr = A08;
                        String str2 = strArr[0];
                        String str3 = strArr[5];
                        int length = str2.length();
                        int textLength = str3.length();
                        if (length != textLength) {
                            A08[3] = "rvE6pRP6oc75068eKKdpjEgvFDLvSRuA";
                            return c8145i4.A0T(iA0I, Charset.forName(strA00));
                        }
                        A08[7] = "YAbwhueU";
                        return c8145i4.A0T(iA0I, Charset.forName(strA00));
                    }

                    public static void A03(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
                        if (i3 != i4) {
                            int colorArgb = i7 | 33;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(((i3 & 255) << 24) | (i3 >>> 8)), i5, i6, colorArgb);
                        }
                    }

                    public static void A04(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
                        if (i3 != i4) {
                            int i8 = i7 | 33;
                            int flags = i3 & 1;
                            boolean z2 = flags != 0;
                            int flags2 = i3 & 2;
                            boolean z3 = flags2 != 0;
                            if (z2) {
                                if (z3) {
                                    spannableStringBuilder.setSpan(new StyleSpan(3), i5, i6, i8);
                                } else {
                                    spannableStringBuilder.setSpan(new StyleSpan(1), i5, i6, i8);
                                }
                            } else if (z3) {
                                spannableStringBuilder.setSpan(new StyleSpan(2), i5, i6, i8);
                            }
                            int flags3 = i3 & 4;
                            boolean z4 = flags3 != 0;
                            if (z4) {
                                spannableStringBuilder.setSpan(new UnderlineSpan(), i5, i6, i8);
                            }
                            if (!z4 && !z2 && !z3) {
                                spannableStringBuilder.setSpan(new StyleSpan(0), i5, i6, i8);
                            }
                        }
                    }

                    public static void A05(SpannableStringBuilder spannableStringBuilder, String str2, String str3, int i3, int i4, int i5) {
                        if (str2 != str3) {
                            spannableStringBuilder.setSpan(new TypefaceSpan(str2), i3, i4, i5 | 33);
                        }
                    }

                    private void A06(C8145I4 c8145i4, SpannableStringBuilder spannableStringBuilder) throws C8013Fu {
                        A08(c8145i4.A04() >= 12);
                        int iA0I = c8145i4.A0I();
                        int iA0I2 = c8145i4.A0I();
                        c8145i4.A0Z(2);
                        int colorRgba = c8145i4.A0E();
                        c8145i4.A0Z(1);
                        int iA08 = c8145i4.A08();
                        A04(spannableStringBuilder, colorRgba, this.A03, iA0I, iA0I2, 0);
                        int fontFace = this.A02;
                        A03(spannableStringBuilder, iA08, fontFace, iA0I, iA0I2, 0);
                    }

                    private void A07(List<byte[]> list2) {
                        String strA00 = A00(54, 10, 75);
                        if (list2 != null && list2.size() == 1 && (list2.get(0).length == 48 || list2.get(0).length == 53)) {
                            byte[] initializationBytes = list2.get(0);
                            this.A03 = initializationBytes[24];
                            this.A02 = ((initializationBytes[26] & 255) << 24) | ((initializationBytes[27] & 255) << 16) | ((initializationBytes[28] & 255) << 8) | (initializationBytes[29] & 255);
                            if (A00(0, 5, 70).equals(AbstractC8161IK.A0R(initializationBytes, 43, initializationBytes.length - 43))) {
                                strA00 = A00(64, 5, 107);
                            }
                            this.A04 = strA00;
                            this.A01 = initializationBytes[25] * Ascii.DC4;
                            this.A05 = (initializationBytes[0] & 32) != 0;
                            if (this.A05) {
                                float f3 = ((initializationBytes[10] & 255) << 8) | (initializationBytes[11] & 255);
                                int requestedVerticalPlacement = this.A01;
                                this.A00 = f3 / requestedVerticalPlacement;
                                this.A00 = AbstractC8161IK.A00(this.A00, 0.0f, 0.95f);
                                return;
                            }
                            this.A00 = 0.85f;
                            return;
                        }
                        this.A03 = 0;
                        this.A02 = -1;
                        this.A04 = strA00;
                        this.A05 = false;
                        this.A00 = 0.85f;
                    }

                    public static void A08(boolean z2) throws C8013Fu {
                        if (z2) {
                        } else {
                            throw new C8013Fu(A00(27, 27, 90));
                        }
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7879DP
                    public final InterfaceC8012Ft A0b(byte[] bArr, int i3, boolean z2) throws C8013Fu {
                        this.A06.A0b(bArr, i3);
                        String cueTextString = A01(this.A06);
                        if (cueTextString.isEmpty()) {
                            C9079XH c9079xh = C9079XH.A01;
                            if (A08[2].length() == 10) {
                                A08[7] = "3cYR8cSPmC5bjkzTt";
                                return c9079xh;
                            }
                        } else {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cueTextString);
                            A04(spannableStringBuilder, this.A03, 0, 0, spannableStringBuilder.length(), 16711680);
                            A03(spannableStringBuilder, this.A02, -1, 0, spannableStringBuilder.length(), 16711680);
                            A05(spannableStringBuilder, this.A04, A00(54, 10, 75), 0, spannableStringBuilder.length(), 16711680);
                            float fA00 = this.A00;
                            while (this.A06.A04() >= 8) {
                                int iA06 = this.A06.A06();
                                int requestedVerticalPlacement = this.A06.A08();
                                int iA08 = this.A06.A08();
                                if (iA08 == A09) {
                                    A08(this.A06.A04() >= 2);
                                    int atomType = this.A06.A0I();
                                    for (int atomSize = 0; atomSize < atomType; atomSize++) {
                                        C8145I4 c8145i4 = this.A06;
                                        if (A08[1].length() == 6) {
                                            A08[7] = "K6DxG7jCQQet2xH5VdPl5OgFKzFbW";
                                            A06(c8145i4, spannableStringBuilder);
                                        }
                                    }
                                } else if (iA08 == A0A && this.A05) {
                                    int position = this.A06.A04();
                                    String[] strArr = A08;
                                    if (strArr[6].length() == strArr[4].length()) {
                                        throw new RuntimeException();
                                    }
                                    A08[7] = "iBd2tHQU60lGQ74NnW";
                                    A08(position >= 2);
                                    fA00 = AbstractC8161IK.A00(this.A06.A0I() / this.A01, 0.0f, 0.95f);
                                }
                                this.A06.A0Y(iA06 + requestedVerticalPlacement);
                            }
                            return new C9079XH(new C8011Fs(spannableStringBuilder, null, fA00, 0, 0, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
                        }
                        throw new RuntimeException();
                    }
                };
            case 6:
            case 7:
                return new C73865A(format.A0O, format.A03);
            case 8:
                final int i3 = format.A03;
                return new AbstractC7867DD(i3) { // from class: com.facebook.ads.redexgen.X.52
                    public static byte[] A09;
                    public static String[] A0A = {"EWwn6kg", "sEDXBDjrWp0Vneo976MhoJrsYcWIYN6Q", "S7VRRu9Yx770AGv7wX8aTsHMlPhnJMSA", "CWg8HfU", "qgbV75i4foMMAXtqLGhU3LERU50xbQB4", "VV27SlS", "2iyarXf7dWJxe7qXUXDD0TZONEHNOfMn", "7b0wVmZ"};
                    public int A00;
                    public C8019G0 A01;
                    public C8020G1 A02;
                    public List<C8011Fs> A03;
                    public List<C8011Fs> A04;
                    public final int A05;
                    public final C8019G0[] A08;
                    public final C8145I4 A07 = new C8145I4();
                    public final C8144I3 A06 = new C8144I3();

                    public static String A00(int i4, int i5, int i6) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i4, i4 + i5);
                        for (int i7 = 0; i7 < bArrCopyOfRange.length; i7++) {
                            bArrCopyOfRange[i7] = (byte) ((bArrCopyOfRange[i7] ^ i6) ^ 104);
                        }
                        return new String(bArrCopyOfRange);
                    }

                    /* JADX WARN: Failed to parse debug info
                    java.lang.ArrayIndexOutOfBoundsException
                     */
                    private void A03() {
                        this.A01.A0C(this.A06.A04(4), this.A06.A04(2), this.A06.A04(2), this.A06.A0F(), this.A06.A0F(), this.A06.A04(3), this.A06.A04(3));
                    }

                    /* JADX WARN: Failed to parse debug info
                    java.lang.ArrayIndexOutOfBoundsException
                     */
                    private void A04() {
                        int iA01 = C8019G0.A01(this.A06.A04(2), this.A06.A04(2), this.A06.A04(2), this.A06.A04(2));
                        int iA02 = C8019G0.A01(this.A06.A04(2), this.A06.A04(2), this.A06.A04(2), this.A06.A04(2));
                        this.A06.A08(2);
                        this.A01.A0B(iA01, iA02, C8019G0.A00(this.A06.A04(2), this.A06.A04(2), this.A06.A04(2)));
                    }

                    /* JADX WARN: Failed to parse debug info
                    java.lang.ArrayIndexOutOfBoundsException
                     */
                    private void A06() {
                        int iA01 = C8019G0.A01(this.A06.A04(2), this.A06.A04(2), this.A06.A04(2), this.A06.A04(2));
                        int iA04 = this.A06.A04(2);
                        int iA00 = C8019G0.A00(this.A06.A04(2), this.A06.A04(2), this.A06.A04(2));
                        if (this.A06.A0F()) {
                            iA04 |= 4;
                        }
                        boolean zA0F = this.A06.A0F();
                        int iA05 = this.A06.A04(2);
                        int iA06 = this.A06.A04(2);
                        int iA07 = this.A06.A04(2);
                        this.A06.A08(8);
                        this.A01.A0D(iA01, iA00, zA0F, iA04, iA05, iA06, iA07);
                    }

                    public static void A09() {
                        A09 = new byte[]{95, 87, Ascii.f52482FF, Ascii.SUB, Ascii.f52490SO, 10, Ascii.SUB, 17, Ascii.f52483FS, Ascii.SUB, 95, 17, 10, Ascii.DC2, Ascii.f52484GS, Ascii.SUB, Ascii.f52480CR, 95, Ascii.f52480CR, 4, 83, 76, 65, 74, 4, 70, 72, 75, 71, 79, 119, 77, 94, 65, 4, 77, 87, 4, Ascii.DC4, 80, 66, 89, Ascii.DLE, Ascii.f52488RS, Ascii.ETB, Ascii.SYN, Ascii.f52493VT, Ascii.DLE, Ascii.ETB, Ascii.f52488RS, 89, 9, Ascii.CAN, Ascii.SUB, Ascii.DC2, Ascii.f52483FS, Ascii.f52480CR, 50, 62, 124, 107, 106, 62, 125, 107, 108, 108, 123, 112, 106, 62, 119, 112, 122, 123, 102, 62, 119, 109, 62, 111, 73, 77, Ascii.ESC, Ascii.f52483FS, Ascii.DC4, 104, 73, 79, 67, 72, 73, 94, 100, 82, 85, 85, 66, 73, 83, 75, 94, 7, 82, 73, 84, 82, 87, 87, 72, 85, 83, 66, 67, 7, 100, 104, 106, 106, 102, 105, 99, 120, 98, Ascii.DEL, 115, Ascii.SYN, 7, 100, 72, 74, 74, 70, 73, 67, Ascii.f52484GS, 7, 10, 60, 59, 59, 44, 39, 61, 37, 48, 105, 60, 39, 58, 60, 57, 57, 38, 59, 61, 44, 45, 105, 10, 6, 4, 4, 8, 7, Ascii.f52480CR, Ascii.SYN, Ascii.f52481EM, 120, Ascii.DEL, 105, 10, 38, 36, 36, 40, 39, 45, 115, 105, Ascii.f52492US, 47, 45, Ascii.CAN, 56, Ascii.f52493VT, 58, 56, 48, 62, 47, 123, 62, 53, Utf8.REPLACEMENT_BYTE, 62, Utf8.REPLACEMENT_BYTE, 123, 43, 41, 62, 54, 58, 47, 46, 41, 62, 55, 34, 96, 123, 40, 50, 33, 62, 123, 50, 40, 123, Ascii.f52483FS, 55, 58, 54, 44, 55, 45, 60, 43, 60, 61, 121, Ascii.f52484GS, Ascii.f52480CR, Ascii.f52489SI, Ascii.SUB, Ascii.SUB, 6, 9, Ascii.CAN, Ascii.SUB, Ascii.DC2, Ascii.f52483FS, Ascii.f52480CR, 6, Ascii.f52484GS, Ascii.CAN, Ascii.f52480CR, Ascii.CAN, 121, 59, 60, Utf8.REPLACEMENT_BYTE, 54, 43, 60, 121, Ascii.f52484GS, Ascii.f52480CR, Ascii.f52489SI, Ascii.SUB, Ascii.SUB, 6, 9, Ascii.CAN, Ascii.SUB, Ascii.DC2, Ascii.f52483FS, Ascii.f52480CR, 6, 10, Ascii.f52480CR, Ascii.CAN, Ascii.f52493VT, Ascii.f52480CR, 114, 85, 77, 90, 87, 82, 95, Ascii.ESC, 120, Ascii.f52493VT, Ascii.ESC, 88, 84, 86, 86, 90, 85, 95, 1, Ascii.ESC, 88, Ascii.DEL, 103, 112, 125, 120, 117, 49, 82, 32, 49, 114, 126, 124, 124, 112, Ascii.DEL, 117, 43, 49, 62, Ascii.f52481EM, 1, Ascii.SYN, Ascii.ESC, Ascii.f52488RS, 19, 87, 48, 69, 87, Ascii.DC4, Ascii.f52492US, Ascii.SYN, 5, Ascii.SYN, Ascii.DC4, 3, Ascii.DC2, 5, 77, 87, 46, 9, 17, 6, Ascii.f52493VT, Ascii.f52490SO, 3, 71, 32, 84, 71, 4, Ascii.f52489SI, 6, Ascii.NAK, 6, 4, 19, 2, Ascii.NAK, 93, 71, 96, 71, 95, 72, 69, 64, 77, 9, 75, 72, 90, 76, 9, 74, 70, 68, 68, 72, 71, 77, 19, 9, 104, 79, 87, 64, 77, 72, 69, 1, 68, 89, 85, 68, 79, 69, 68, 69, 1, 66, 78, 76, 76, 64, 79, 69, Ascii.ESC, 1, 99, 117, 98, 102, 121, 115, 117, 94, 101, 125, 114, 117, 98, 48, 121, 99, 48, 126, Ascii.DEL, 126, 61, 106, 117, 98, Ascii.DEL, 48, 56};
                    }

                    /* JADX WARN: Failed to parse debug info
                    java.lang.ArrayIndexOutOfBoundsException
                     */
                    private void A0E(int i4) {
                        C8019G0 c8019g0 = this.A08[i4];
                        this.A06.A08(2);
                        boolean zA0F = this.A06.A0F();
                        boolean zA0F2 = this.A06.A0F();
                        boolean zA0F3 = this.A06.A0F();
                        int iA04 = this.A06.A04(3);
                        boolean zA0F4 = this.A06.A0F();
                        int iA05 = this.A06.A04(7);
                        int iA06 = this.A06.A04(8);
                        int iA07 = this.A06.A04(4);
                        int iA08 = this.A06.A04(4);
                        this.A06.A08(2);
                        int iA09 = this.A06.A04(6);
                        this.A06.A08(2);
                        c8019g0.A0F(zA0F, zA0F2, zA0F3, iA04, zA0F4, iA05, iA06, iA08, iA09, iA07, this.A06.A04(3), this.A06.A04(3));
                    }

                    static {
                        A09();
                    }

                    {
                        this.A05 = i3 == -1 ? 1 : i3;
                        this.A08 = new C8019G0[8];
                        for (int i4 = 0; i4 < 8; i4++) {
                            this.A08[i4] = new C8019G0();
                        }
                        this.A01 = this.A08[0];
                        A08();
                    }

                    private List<C8011Fs> A01() {
                        ArrayList arrayList = new ArrayList();
                        for (int i4 = 0; i4 < 8; i4++) {
                            if (!this.A08[i4].A0H() && this.A08[i4].A0I()) {
                                arrayList.add(this.A08[i4].A05());
                            }
                        }
                        Collections.sort(arrayList);
                        return Collections.unmodifiableList(arrayList);
                    }

                    private void A02() {
                        if (this.A02 == null) {
                            return;
                        }
                        A07();
                        this.A02 = null;
                    }

                    private void A05() {
                        this.A06.A08(4);
                        int iA04 = this.A06.A04(4);
                        this.A06.A08(2);
                        int column = this.A06.A04(6);
                        this.A01.A0A(iA04, column);
                    }

                    private void A07() {
                        int i4 = this.A02.A00;
                        int i5 = (this.A02.A01 * 2) - 1;
                        String strA00 = A00(80, 13, 68);
                        if (i4 != i5) {
                            Log.w(strA00, A00(180, 39, 51) + ((this.A02.A01 * 2) - 1) + A00(57, 23, 118) + this.A02.A00 + A00(0, 18, 23) + this.A02.A02 + A00(39, 18, 17));
                            return;
                        }
                        this.A06.A0C(this.A02.A03, this.A02.A00);
                        int iA04 = this.A06.A04(3);
                        int iA05 = this.A06.A04(5);
                        if (iA04 == 7) {
                            this.A06.A08(2);
                            int serviceNumber = this.A06.A04(6);
                            iA04 += serviceNumber;
                        }
                        if (iA05 == 0) {
                            if (iA04 != 0) {
                                Log.w(strA00, A00(406, 27, 120) + iA04 + A00(18, 21, 76));
                                return;
                            }
                            return;
                        }
                        int i6 = this.A05;
                        String[] strArr = A0A;
                        String str2 = strArr[0];
                        String str3 = strArr[3];
                        int blockSize = str2.length();
                        int serviceNumber2 = str3.length();
                        if (blockSize != serviceNumber2) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0A;
                        strArr2[0] = "uwh0e1P";
                        strArr2[3] = "5GXt8h9";
                        if (iA04 != i6) {
                            return;
                        }
                        boolean z2 = false;
                        while (serviceNumber > 0) {
                            int iA06 = this.A06.A04(8);
                            if (iA06 != 16) {
                                if (iA06 <= 31) {
                                    A0A(iA06);
                                } else if (iA06 <= 127) {
                                    A0F(iA06);
                                    z2 = true;
                                } else if (iA06 <= 159) {
                                    A0B(iA06);
                                    String[] strArr3 = A0A;
                                    String str4 = strArr3[1];
                                    String str5 = strArr3[4];
                                    int blockSize2 = str4.charAt(25);
                                    int serviceNumber3 = str5.charAt(25);
                                    if (blockSize2 == serviceNumber3) {
                                        throw new RuntimeException();
                                    }
                                    String[] strArr4 = A0A;
                                    strArr4[5] = "H4RHeeV";
                                    strArr4[7] = "urBgRDU";
                                    z2 = true;
                                } else if (iA06 <= 255) {
                                    A0G(iA06);
                                    z2 = true;
                                } else {
                                    Log.w(strA00, A00(358, 22, 65) + iA06);
                                }
                            } else {
                                int iA07 = this.A06.A04(8);
                                if (iA07 <= 31) {
                                    A0C(iA07);
                                } else if (iA07 <= 127) {
                                    A0H(iA07);
                                    z2 = true;
                                } else if (iA07 <= 159) {
                                    A0D(iA07);
                                } else if (iA07 <= 255) {
                                    A0I(iA07);
                                    z2 = true;
                                } else {
                                    Log.w(strA00, A00(380, 26, 73) + iA07);
                                }
                            }
                        }
                        if (z2) {
                            this.A03 = A01();
                        }
                    }

                    private void A08() {
                        for (int i4 = 0; i4 < 8; i4++) {
                            this.A08[i4].A08();
                        }
                    }

                    private void A0A(int i4) {
                        switch (i4) {
                            case 0:
                            case 14:
                                return;
                            case 3:
                                List<C8011Fs> listA01 = A01();
                                String[] strArr = A0A;
                                if (strArr[0].length() != strArr[3].length()) {
                                    throw new RuntimeException();
                                }
                                String[] strArr2 = A0A;
                                strArr2[0] = "cYQNrPy";
                                strArr2[3] = "NObDRxg";
                                this.A03 = listA01;
                                return;
                            case 8:
                                this.A01.A06();
                                return;
                            case 12:
                                A08();
                                return;
                            case 13:
                                this.A01.A09('\n');
                                return;
                            default:
                                String strA00 = A00(80, 13, 68);
                                if (i4 >= 17 && i4 <= 23) {
                                    Log.w(strA00, A00(93, 44, 79) + i4);
                                    this.A06.A08(8);
                                    return;
                                }
                                String[] strArr3 = A0A;
                                if (strArr3[5].length() != strArr3[7].length()) {
                                    throw new RuntimeException();
                                }
                                String[] strArr4 = A0A;
                                strArr4[6] = "9gEQCvPFdreLq8ucaHGbo1FFHbhoOPYc";
                                strArr4[2] = "adIHl6UCoaxd1uqvYvCbAbAxB8winlNV";
                                if (i4 >= 24 && i4 <= 31) {
                                    Log.w(strA00, A00(137, 43, 33) + i4);
                                    this.A06.A08(16);
                                    return;
                                } else {
                                    Log.w(strA00, A00(274, 20, 83) + i4);
                                    return;
                                }
                        }
                    }

                    private void A0B(int i4) {
                        switch (i4) {
                            case 128:
                            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                            case 131:
                            case 132:
                            case 133:
                            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                int i5 = i4 - 128;
                                int window = this.A00;
                                if (window == i5) {
                                    return;
                                }
                                this.A00 = i5;
                                this.A01 = this.A08[i5];
                                return;
                            case 136:
                                for (int i6 = 1; i6 <= 8; i6++) {
                                    boolean zA0F = this.A06.A0F();
                                    String[] strArr = A0A;
                                    String str2 = strArr[1];
                                    String str3 = strArr[4];
                                    int iCharAt = str2.charAt(25);
                                    int i7 = str3.charAt(25);
                                    if (iCharAt != i7) {
                                        String[] strArr2 = A0A;
                                        strArr2[6] = "VSRryxZmfi4amJJNw0pQQYma4vvNhg8X";
                                        strArr2[2] = "BL4DcjhEJuwqzgj4jkdydFuK8kSbCD4I";
                                        if (zA0F) {
                                            int i8 = 8 - i6;
                                            this.A08[i8].A07();
                                        }
                                    }
                                    break;
                                }
                                return;
                            case 137:
                                for (int i9 = 1; i9 <= 8; i9++) {
                                    if (this.A06.A0F()) {
                                        int i10 = 8 - i9;
                                        this.A08[i10].A0E(true);
                                    }
                                }
                                return;
                            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                for (int i11 = 1; i11 <= 8; i11++) {
                                    if (this.A06.A0F()) {
                                        int i12 = 8 - i11;
                                        this.A08[i12].A0E(false);
                                    }
                                }
                                return;
                            case 139:
                                for (int i13 = 1; i13 <= 8; i13++) {
                                    if (this.A06.A0F()) {
                                        int i14 = 8 - i13;
                                        C8019G0 c8019g0 = this.A08[i14];
                                        c8019g0.A0E(!c8019g0.A0I());
                                    }
                                }
                                return;
                            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                                for (int i15 = 1; i15 <= 8; i15++) {
                                    if (this.A06.A0F()) {
                                        int i16 = 8 - i15;
                                        this.A08[i16].A08();
                                    }
                                }
                                return;
                            case 141:
                                this.A06.A08(8);
                                return;
                            case 142:
                                return;
                            case 143:
                                A08();
                                return;
                            case 144:
                                if (!this.A01.A0G()) {
                                    this.A06.A08(16);
                                    return;
                                } else {
                                    A03();
                                    return;
                                }
                            case 145:
                                if (!this.A01.A0G()) {
                                    this.A06.A08(24);
                                    return;
                                } else {
                                    A04();
                                    return;
                                }
                            case 146:
                                if (!this.A01.A0G()) {
                                    this.A06.A08(16);
                                    return;
                                } else {
                                    A05();
                                    return;
                                }
                            case 147:
                            case 148:
                            case 149:
                            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
                            default:
                                Log.w(A00(80, 13, 68), A00(294, 20, 121) + i4);
                                return;
                            case 151:
                                if (!this.A01.A0G()) {
                                    this.A06.A08(32);
                                    return;
                                } else {
                                    A06();
                                    return;
                                }
                            case 152:
                            case 153:
                            case 154:
                            case 155:
                            case 156:
                            case 157:
                            case 158:
                            case 159:
                                int i17 = i4 - 152;
                                A0E(i17);
                                int window2 = this.A00;
                                if (window2 == i17) {
                                    return;
                                }
                                this.A00 = i17;
                                C8019G0[] c8019g0Arr = this.A08;
                                String[] strArr3 = A0A;
                                String str4 = strArr3[0];
                                String str5 = strArr3[3];
                                int length = str4.length();
                                int window3 = str5.length();
                                if (length == window3) {
                                    String[] strArr4 = A0A;
                                    strArr4[6] = "c4ioSCGe7KNKl4RmGo77tuqVZW7GRO5r";
                                    strArr4[2] = "kTXdjMmR3ZZloMRgG8kAyk2rxzgndvqM";
                                    this.A01 = c8019g0Arr[i17];
                                    return;
                                }
                                break;
                        }
                        throw new RuntimeException();
                    }

                    private void A0C(int i4) {
                        if (i4 <= 7) {
                            return;
                        }
                        if (i4 <= 15) {
                            this.A06.A08(8);
                            return;
                        }
                        if (i4 <= 23) {
                            C8144I3 c8144i3 = this.A06;
                            String[] strArr = A0A;
                            if (strArr[0].length() != strArr[3].length()) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A0A;
                            strArr2[6] = "PcALpDXfdKTOGVICfCKaZZ0xZ5oW4rSk";
                            strArr2[2] = "2XC1KBXrSpvLkiHBNbmrl8w830zrIApy";
                            c8144i3.A08(16);
                            return;
                        }
                        if (i4 > 31) {
                            return;
                        }
                        this.A06.A08(24);
                    }

                    private void A0D(int i4) {
                        if (i4 <= 135) {
                            this.A06.A08(32);
                            return;
                        }
                        if (i4 <= 143) {
                            this.A06.A08(40);
                        } else {
                            if (i4 > 159) {
                                return;
                            }
                            this.A06.A08(2);
                            int length = this.A06.A04(6);
                            this.A06.A08(length * 8);
                        }
                    }

                    private void A0F(int i4) {
                        if (i4 == 127) {
                            this.A01.A09((char) 9835);
                        } else {
                            this.A01.A09((char) (i4 & 255));
                        }
                    }

                    private void A0G(int i4) {
                        this.A01.A09((char) (i4 & 255));
                    }

                    private void A0H(int i4) {
                        switch (i4) {
                            case 32:
                                C8019G0 c8019g0 = this.A01;
                                String[] strArr = A0A;
                                if (strArr[5].length() == strArr[7].length()) {
                                    String[] strArr2 = A0A;
                                    strArr2[0] = "YILzIjH";
                                    strArr2[3] = "ddyJCuS";
                                    c8019g0.A09(' ');
                                    return;
                                }
                                break;
                            case 33:
                                this.A01.A09((char) 160);
                                return;
                            case 37:
                                this.A01.A09((char) 8230);
                                return;
                            case 42:
                                this.A01.A09((char) 352);
                                return;
                            case 44:
                                this.A01.A09((char) 338);
                                return;
                            case 48:
                                this.A01.A09((char) 9608);
                                return;
                            case 49:
                                this.A01.A09((char) 8216);
                                return;
                            case 50:
                                C8019G0 c8019g1 = this.A01;
                                String[] strArr3 = A0A;
                                if (strArr3[0].length() == strArr3[3].length()) {
                                    String[] strArr4 = A0A;
                                    strArr4[0] = "Xjh0Xhk";
                                    strArr4[3] = "lPudXCI";
                                    c8019g1.A09((char) 8217);
                                    return;
                                }
                                break;
                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                this.A01.A09((char) 8220);
                                return;
                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                this.A01.A09((char) 8221);
                                return;
                            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                this.A01.A09((char) 8226);
                                return;
                            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                this.A01.A09((char) 8482);
                                return;
                            case 58:
                                this.A01.A09((char) 353);
                                return;
                            case C13864o6.f102389f /* 60 */:
                                this.A01.A09((char) 339);
                                return;
                            case 61:
                                this.A01.A09((char) 8480);
                                return;
                            case 63:
                                this.A01.A09((char) 376);
                                return;
                            case 118:
                                this.A01.A09((char) 8539);
                                return;
                            case 119:
                                this.A01.A09((char) 8540);
                                return;
                            case 120:
                                this.A01.A09((char) 8541);
                                return;
                            case 121:
                                this.A01.A09((char) 8542);
                                return;
                            case 122:
                                this.A01.A09((char) 9474);
                                return;
                            case 123:
                                this.A01.A09((char) 9488);
                                return;
                            case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                                this.A01.A09((char) 9492);
                                return;
                            case 125:
                                this.A01.A09((char) 9472);
                                return;
                            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                this.A01.A09((char) 9496);
                                return;
                            case 127:
                                this.A01.A09((char) 9484);
                                return;
                            default:
                                Log.w(A00(80, 13, 68), A00(314, 22, 31) + i4);
                                return;
                        }
                        throw new RuntimeException();
                    }

                    private void A0I(int i4) {
                        if (i4 == 160) {
                            this.A01.A09((char) 13252);
                            return;
                        }
                        Log.w(A00(80, 13, 68), A00(336, 22, 15) + i4);
                        this.A01.A09('_');
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
                    /* JADX INFO: renamed from: A0L */
                    public final /* bridge */ /* synthetic */ C7878DO A5Q() throws C8013Fu {
                        return super.A5Q();
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
                    /* JADX INFO: renamed from: A0M */
                    public final /* bridge */ /* synthetic */ AbstractC7876DM A5R() throws C8013Fu {
                        return super.A5R();
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
                    public final C9085XN A0N() {
                        this.A04 = this.A03;
                        return new C9085XN(this.A03);
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
                    /* JADX INFO: renamed from: A0O */
                    public final /* bridge */ /* synthetic */ void AEj(C7878DO c7878do) throws C8013Fu {
                        super.AEj(c7878do);
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
                    public final void A0P(C7878DO c7878do) {
                        this.A07.A0b(c7878do.A01.array(), c7878do.A01.limit());
                        while (this.A07.A04() >= 3) {
                            int iA0E = this.A07.A0E() & 7;
                            int ccType = iA0E & 3;
                            int ccTypeAndValid = iA0E & 4;
                            int ccTypeAndValid2 = ccTypeAndValid == 4 ? 1 : 0;
                            byte bA0E = (byte) this.A07.A0E();
                            byte bA0E2 = (byte) this.A07.A0E();
                            if (ccType == 2 || ccType == 3) {
                                if (ccTypeAndValid2 != 0) {
                                    if (ccType == 3) {
                                        A02();
                                        int sequenceNumber = (bA0E & 192) >> 6;
                                        int ccTypeAndValid3 = bA0E & Utf8.REPLACEMENT_BYTE;
                                        if (ccTypeAndValid3 == 0) {
                                            ccTypeAndValid3 = 64;
                                        }
                                        this.A02 = new C8020G1(sequenceNumber, ccTypeAndValid3);
                                        byte[] bArr = this.A02.A03;
                                        C8020G1 c8020g1 = this.A02;
                                        int ccTypeAndValid4 = c8020g1.A00;
                                        c8020g1.A00 = ccTypeAndValid4 + 1;
                                        bArr[ccTypeAndValid4] = bA0E2;
                                    } else {
                                        AbstractC8120Hf.A03(ccType == 2);
                                        if (this.A02 == null) {
                                            Log.e(A00(80, 13, 68), A00(219, 55, 49));
                                        } else {
                                            byte[] bArr2 = this.A02.A03;
                                            C8020G1 c8020g2 = this.A02;
                                            int ccTypeAndValid5 = c8020g2.A00;
                                            c8020g2.A00 = ccTypeAndValid5 + 1;
                                            bArr2[ccTypeAndValid5] = bA0E;
                                            byte[] bArr3 = this.A02.A03;
                                            C8020G1 c8020g3 = this.A02;
                                            int ccTypeAndValid6 = c8020g3.A00;
                                            c8020g3.A00 = ccTypeAndValid6 + 1;
                                            bArr3[ccTypeAndValid6] = bA0E2;
                                        }
                                    }
                                    int ccTypeAndValid7 = this.A02.A00;
                                    if (ccTypeAndValid7 == (this.A02.A01 * 2) - 1) {
                                        A02();
                                    }
                                }
                            }
                        }
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
                    public final boolean A0R() {
                        return this.A03 != this.A04;
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD, com.facebook.ads.redexgen.core.InterfaceC7748BG
                    public final /* bridge */ /* synthetic */ void AEy() {
                        super.AEy();
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD, com.facebook.ads.redexgen.core.InterfaceC9088XQ
                    public final /* bridge */ /* synthetic */ void AGb(long j3) {
                        super.AGb(j3);
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD, com.facebook.ads.redexgen.core.InterfaceC7748BG
                    public final void flush() {
                        super.flush();
                        this.A03 = null;
                        this.A04 = null;
                        this.A00 = 0;
                        this.A01 = this.A08[this.A00];
                        A08();
                        this.A02 = null;
                    }
                };
            case 9:
                final List<byte[]> list2 = format.A0P;
                return new AbstractC7879DP(list2) { // from class: com.facebook.ads.redexgen.X.4l
                    public static byte[] A01;
                    public final C8031GC A00;

                    static {
                        A02();
                    }

                    /* JADX WARN: Failed to parse debug info
                    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
                    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
                    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
                    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
                    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
                    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
                     */
                    {
                        super(A01(0, 10, 34));
                        C8145I4 c8145i4 = new C8145I4(list2.get(0));
                        this.A00 = new C8031GC(c8145i4.A0I(), c8145i4.A0I());
                    }

                    public static String A01(int i4, int i5, int i6) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i4, i4 + i5);
                        for (int i7 = 0; i7 < bArrCopyOfRange.length; i7++) {
                            bArrCopyOfRange[i7] = (byte) ((bArrCopyOfRange[i7] ^ i6) ^ 15);
                        }
                        return new String(bArrCopyOfRange);
                    }

                    public static void A02() {
                        A01 = new byte[]{105, 91, 79, 105, 72, 78, 66, 73, 72, 95};
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.facebook.ads.redexgen.core.AbstractC7879DP
                    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
                    public final C9084XM A0b(byte[] bArr, int i4, boolean z2) {
                        if (z2) {
                            this.A00.A0J();
                        }
                        return new C9084XM(this.A00.A0I(bArr, i4));
                    }
                };
            case 10:
                return new AbstractC7879DP() { // from class: com.facebook.ads.redexgen.X.4h
                    public static byte[] A05;
                    public static String[] A06 = {"UvMYifKJN5XlDmqCGtoDO0VU32zAs0FL", "LFobEXKDhJRa7BUCwy1CSsuZBtPalNbY", "ro3O9ZnhusAXVRGM6YuStMwfegsJiS0G", "gsFfqdBKr6navDc5yRQhzfKcOOsGbQ", "SHwoitQ0ze1bIMgolnOCecLrl", "CWI1un3bs31rMxD1NtaCqa2ehlmyLiT7", "lv3cYkOFFWI0GOqNSEdNKMwlCNEEK2B6", "PQFtR4q9OWZxFn8N6coU55QUIwEDXAuT"};
                    public int A00;
                    public Inflater A01;
                    public byte[] A02;
                    public final C8032GD A03;
                    public final C8145I4 A04;

                    public static String A01(int i4, int i5, int i6) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i4, i4 + i5);
                        for (int i7 = 0; i7 < bArrCopyOfRange.length; i7++) {
                            bArrCopyOfRange[i7] = (byte) ((bArrCopyOfRange[i7] - i6) - 20);
                        }
                        return new String(bArrCopyOfRange);
                    }

                    public static void A02() {
                        A05 = new byte[]{-74, -51, -39, -86, -53, -55, -43, -54, -53, -40};
                    }

                    static {
                        A02();
                    }

                    {
                        A01(0, 10, 82);
                        this.A04 = new C8145I4();
                        this.A03 = new C8032GD();
                    }

                    public static C8011Fs A00(C8145I4 c8145i4, C8032GD c8032gd) {
                        int limit = c8145i4.A07();
                        int nextSectionPosition = c8145i4.A0E();
                        int sectionLength = c8145i4.A0I();
                        int sectionType = c8145i4.A06() + sectionLength;
                        if (sectionType > limit) {
                            c8145i4.A0Y(limit);
                            return null;
                        }
                        C8011Fs c8011FsA06 = null;
                        switch (nextSectionPosition) {
                            case 20:
                                c8032gd.A05(c8145i4, sectionLength);
                                break;
                            case 21:
                                c8032gd.A03(c8145i4, sectionLength);
                                break;
                            case 22:
                                c8032gd.A04(c8145i4, sectionLength);
                                break;
                            case 128:
                                c8011FsA06 = c8032gd.A06();
                                c8032gd.A07();
                                break;
                        }
                        c8145i4.A0Y(sectionType);
                        return c8011FsA06;
                    }

                    private boolean A03(byte[] bArr, int i4) {
                        if (i4 != 0) {
                            byte b4 = bArr[0];
                            if (A06[4].length() != 8) {
                                String[] strArr = A06;
                                strArr[5] = "6pK7fmhXCRN42blRkXgjJqqaTbJzjww9";
                                strArr[0] = "5cyMB82Qe4eQ9b0iXLvblRB56WWXPKQX";
                                if (b4 == 120) {
                                    if (this.A01 == null) {
                                        this.A01 = new Inflater();
                                        this.A02 = new byte[i4];
                                    }
                                    this.A00 = 0;
                                    if (A06[4].length() != 8) {
                                        String[] strArr2 = A06;
                                        strArr2[7] = "JfGFZwjGFYzvyVPtO8XWKYF6pfAF7Jfg";
                                        strArr2[1] = "RpDMGSzow5LfXP9Y2O2bh4szGjZC1AcN";
                                        this.A01.setInput(bArr, 0, i4);
                                        while (!this.A01.finished() && !this.A01.needsDictionary() && !this.A01.needsInput()) {
                                            try {
                                                if (this.A00 == this.A02.length) {
                                                    this.A02 = Arrays.copyOf(this.A02, this.A02.length * 2);
                                                }
                                                this.A00 += this.A01.inflate(this.A02, this.A00, this.A02.length - this.A00);
                                            } catch (DataFormatException unused) {
                                                Inflater inflater = this.A01;
                                                String[] strArr3 = A06;
                                                if (strArr3[2].charAt(2) != strArr3[6].charAt(2)) {
                                                    throw new RuntimeException();
                                                }
                                                String[] strArr4 = A06;
                                                strArr4[2] = "Dj3w457lu91y2nqDmk4H7qNB2BzBHZDv";
                                                strArr4[6] = "4Q3Gz3VI2xUNooldbcStPnBcvxw4W1CH";
                                                inflater.reset();
                                                return false;
                                            } catch (Throwable th) {
                                                this.A01.reset();
                                                throw th;
                                            }
                                        }
                                        boolean zFinished = this.A01.finished();
                                        this.A01.reset();
                                        return zFinished;
                                    }
                                }
                            }
                            throw new RuntimeException();
                        }
                        return false;
                    }

                    @Override // com.facebook.ads.redexgen.core.AbstractC7879DP
                    public final InterfaceC8012Ft A0b(byte[] bArr, int i4, boolean z2) throws C8013Fu {
                        if (A03(bArr, i4)) {
                            this.A04.A0b(this.A02, this.A00);
                        } else {
                            this.A04.A0b(bArr, i4);
                        }
                        this.A03.A07();
                        ArrayList arrayList = new ArrayList();
                        while (this.A04.A04() >= 3) {
                            C8011Fs c8011FsA00 = A00(this.A04, this.A03);
                            if (c8011FsA00 != null) {
                                arrayList.add(c8011FsA00);
                            }
                        }
                        return new C9083XL(Collections.unmodifiableList(arrayList));
                    }
                };
            default:
                throw new IllegalArgumentException(A00(0, 50, 71));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8014Fv
    public final boolean AH7(Format format) {
        String str = format.A0O;
        String mimeType = A00(236, 8, 6);
        if (!mimeType.equals(str)) {
            String mimeType2 = A00(244, 10, 90);
            if (!mimeType2.equals(str)) {
                String mimeType3 = A00(122, 20, 83);
                if (!mimeType3.equals(str)) {
                    String mimeType4 = A00(167, 21, 74);
                    if (!mimeType4.equals(str)) {
                        String mimeType5 = A00(216, 20, 32);
                        if (!mimeType5.equals(str)) {
                            String mimeType6 = A00(188, 28, 95);
                            if (!mimeType6.equals(str)) {
                                String mimeType7 = A00(50, 19, 95);
                                if (!mimeType7.equals(str)) {
                                    String mimeType8 = A00(142, 25, 58);
                                    if (!mimeType8.equals(str)) {
                                        String strA00 = A00(69, 19, 40);
                                        if (A01[0].charAt(25) != '7') {
                                            throw new RuntimeException();
                                        }
                                        A01[6] = "W6hkZ8M6OfBj1T0wHxtu1K3YRZUS86qO";
                                        if (!strA00.equals(str)) {
                                            String mimeType9 = A00(88, 19, 38);
                                            if (!mimeType9.equals(str)) {
                                                String mimeType10 = A00(107, 15, InterfaceC13347c3.d.b.f99518i);
                                                if (!mimeType10.equals(str)) {
                                                    return false;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
