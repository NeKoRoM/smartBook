package com.facebook.ads.redexgen.core;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.AV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7701AV {
    public static byte[] A00;
    public static String[] A01 = {"feKkTIGaKBzYly9JWp1UGSpJz", "JpaSPsw5bhSGcni6SunY9qE9XqqxOTB4", "FdOEv1spqmDR0S1eel7tXx2JiMt3s7CT", "r67N7OmmUfE7C5kYOwS37DJ2khtydzMF", "kr3JWI8OgoIha1qlRfFHcWBfXWb0v", "RBj3wIWlApOb1m0jvRLNALJUkjzpgsHR", "X8Xzq1UvYCBYzPt3qtZ0CSa2Q2yi8g5o", "c5elHHscTrd0Xh0UaNxMEpwYBzse3bvH"};
    public static final int[] A02;
    public static final int[] A03;
    public static final int[] A04;
    public static final int[] A05;
    public static final int[] A06;
    public static final int[] A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A07(C8145I4 c8145i4, String str, String str2, DrmInitData drmInitData) {
        int i3 = A05[(c8145i4.A0E() & PsExtractor.AUDIO_STREAM) >> 6];
        int iA0E = c8145i4.A0E();
        int i4 = A04[(iA0E & 56) >> 3];
        if ((iA0E & 4) != 0) {
            i4++;
        }
        return Format.A07(str, A0A(0, 9, 27), null, -1, -1, i4, i3, null, drmInitData, 0, str2);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A08(C8145I4 c8145i4, String str, String str2, DrmInitData drmInitData) {
        c8145i4.A0Z(2);
        int i3 = A05[(c8145i4.A0E() & PsExtractor.AUDIO_STREAM) >> 6];
        int iA0E = c8145i4.A0E();
        int i4 = A04[(iA0E & 14) >> 1];
        if ((iA0E & 1) != 0) {
            i4++;
        }
        if (((c8145i4.A0E() & 30) >> 1) > 0 && (c8145i4.A0E() & 2) != 0) {
            i4 += 2;
        }
        String strA0A = A0A(9, 10, 9);
        if (c8145i4.A04() > 0 && (c8145i4.A0E() & 1) != 0) {
            strA0A = A0A(19, 14, 6);
        }
        if (A01[4].length() != 29) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[5] = "hD3DRaYZXSMOR9zyDUbj39jX2JJ2nHPn";
        strArr[1] = "v3z9M6fGZsIfOS8Dc7RRmNft5mWEgAHm";
        return Format.A07(str, strA0A, null, -1, -1, i4, i3, null, drmInitData, 0, str2);
    }

    public static String A0A(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A00 = new byte[]{-84, -64, -81, -76, -70, 122, -84, -82, 126, -102, -82, -99, -94, -88, 104, -98, -102, -100, 108, -105, -85, -102, -97, -91, 101, -101, -105, -103, 105, 99, -96, -91, -103};
    }

    static {
        A0B();
        A03 = new int[]{1, 2, 3, 6};
        A05 = new int[]{48000, 44100, 32000};
        A06 = new int[]{24000, 22050, 16000};
        A04 = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        A02 = new int[]{32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};
        A07 = new int[]{69, 87, 104, 121, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    }

    public static int A00() {
        return 1536;
    }

    public static int A01(int i3, int i4) {
        int i5 = i4 / 2;
        if (i3 < 0) {
            return -1;
        }
        int halfFrmsizecod = A05.length;
        if (i3 >= halfFrmsizecod || i4 < 0) {
            return -1;
        }
        int halfFrmsizecod2 = A07.length;
        if (i5 >= halfFrmsizecod2) {
            return -1;
        }
        int i6 = A05[i3];
        if (i6 == 44100) {
            int halfFrmsizecod3 = i4 % 2;
            return (A07[i5] + halfFrmsizecod3) * 2;
        }
        int[] iArr = A02;
        if (A01[0].length() == 25) {
            String[] strArr = A01;
            strArr[5] = "z2kqD8LOBdJ7Jqq56i3U3gKvsmG5ydnN";
            strArr[1] = "YMMRFpU7Ahc9T1mVgCBm1YbjvN5yyMtc";
            int sampleRate = iArr[i5];
            if (i6 == 32000) {
                int halfFrmsizecod4 = sampleRate * 6;
                return halfFrmsizecod4;
            }
            int i7 = sampleRate * 4;
            if (A01[2].charAt(5) != 89) {
                A01[3] = "t1FH6FzkE8u1jEcLtoSWphmlT7OPpQP7";
                return i7;
            }
        }
        throw new RuntimeException();
    }

    public static int A02(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int startIndex = byteBuffer.limit();
        int i3 = startIndex - 10;
        for (int i4 = iPosition; i4 <= i3; i4++) {
            int startIndex2 = i4 + 4;
            int endIndex = byteBuffer.getInt(startIndex2);
            if ((endIndex & (-16777217)) == -1167101192) {
                return i4 - iPosition;
            }
        }
        String[] strArr = A01;
        String str = strArr[5];
        String str2 = strArr[1];
        int endIndex2 = str.charAt(24);
        int startIndex3 = str2.charAt(24);
        if (endIndex2 == startIndex3) {
            throw new RuntimeException();
        }
        A01[7] = "r38b7CGA0ZL34koDTyhy3Bv0CTT7Kabk";
        return -1;
    }

    public static int A03(ByteBuffer byteBuffer) {
        int i3 = 6;
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            int[] iArr = A03;
            int fscod = byteBuffer.position();
            i3 = iArr[(byteBuffer.get(fscod + 4) & 48) >> 4];
        }
        int fscod2 = i3 * 256;
        return fscod2;
    }

    public static int A04(ByteBuffer byteBuffer, int i3) {
        boolean isMlp = (byteBuffer.get((byteBuffer.position() + i3) + 7) & 255) == 187;
        return 40 << ((byteBuffer.get((byteBuffer.position() + i3) + (isMlp ? 9 : 8)) >> 4) & 7);
    }

    public static int A05(byte[] bArr) {
        if (bArr.length < 5) {
            return -1;
        }
        int fscod = (bArr[4] & 192) >> 6;
        int frmsizecod = bArr[4] & Utf8.REPLACEMENT_BYTE;
        return A01(fscod, frmsizecod);
    }

    public static int A06(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            return 40 << ((bArr[(bArr[7] & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:182:0x0310  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    public static C7700AU A09(C8144I3 c8144i3) {
        String strA0A;
        int iA01;
        int i3;
        int i4;
        int i5;
        int i6;
        int iA04;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iA03 = c8144i3.A03();
        c8144i3.A08(40);
        boolean z2 = c8144i3.A04(5) == 16;
        c8144i3.A07(iA03);
        int i13 = -1;
        if (z2) {
            c8144i3.A08(16);
            switch (c8144i3.A04(2)) {
                case 0:
                    i13 = 0;
                    break;
                case 1:
                    i13 = 1;
                    break;
                case 2:
                    i13 = 2;
                    break;
                default:
                    i13 = -1;
                    break;
            }
            c8144i3.A08(3);
            if (A01[6].charAt(24) == 'Q') {
                A01[2] = "H92hVrKPaEjUNLTJBgAcKPd4R808LQZz";
                iA01 = (c8144i3.A04(11) + 1) * 2;
                int iA05 = c8144i3.A04(2);
                if (iA05 == 3) {
                    iA04 = 3;
                    i4 = A06[c8144i3.A04(2)];
                    i7 = 6;
                } else {
                    iA04 = c8144i3.A04(2);
                    i7 = A03[iA04];
                    i4 = A05[iA05];
                }
                i5 = i7 * 256;
                int iA06 = c8144i3.A04(3);
                boolean zA0F = c8144i3.A0F();
                i6 = A04[iA06] + (zA0F ? 1 : 0);
                c8144i3.A08(10);
                if (c8144i3.A0F()) {
                    c8144i3.A08(8);
                }
                if (iA06 == 0) {
                    c8144i3.A08(5);
                    if (c8144i3.A0F()) {
                        c8144i3.A08(8);
                    }
                }
                if (i13 == 1 && c8144i3.A0F()) {
                    c8144i3.A08(16);
                }
                boolean zA0F2 = c8144i3.A0F();
                if (A01[7].charAt(12) == 'f') {
                    throw new RuntimeException();
                }
                A01[2] = "joAAaPxzzunkFeiQ3w0b8cIFMGIfW89Y";
                if (zA0F2) {
                    if (iA06 > 2) {
                        c8144i3.A08(2);
                    }
                    if ((iA06 & 1) != 0 && iA06 > 2) {
                        i11 = 6;
                        c8144i3.A08(6);
                    } else {
                        i11 = 6;
                    }
                    if ((iA06 & 4) != 0) {
                        c8144i3.A08(i11);
                    }
                    if (zA0F && c8144i3.A0F()) {
                        c8144i3.A08(5);
                    }
                    if (i13 == 0) {
                        if (c8144i3.A0F()) {
                            i12 = 6;
                            c8144i3.A08(6);
                        } else {
                            i12 = 6;
                        }
                        if (iA06 == 0) {
                            boolean zA0F3 = c8144i3.A0F();
                            if (A01[0].length() != 25) {
                                A01[0] = "MWh6cbnsoFviGnXK6MWJxOfzN";
                                if (zA0F3) {
                                    c8144i3.A08(i12);
                                }
                            } else {
                                A01[3] = "thl324NZWZuM1iGjaQShdtXKs5Io0TjV";
                                if (zA0F3) {
                                    c8144i3.A08(i12);
                                }
                            }
                        }
                        boolean zA0F4 = c8144i3.A0F();
                        if (A01[3].charAt(19) != 'o') {
                            A01[3] = "35aod5kiSrgFtJTXEOO3drbNa21FqFlR";
                            if (zA0F4) {
                                c8144i3.A08(i12);
                            }
                            int iA07 = c8144i3.A04(2);
                            if (iA07 == 1) {
                                c8144i3.A08(5);
                            } else if (iA07 == 2) {
                                c8144i3.A08(12);
                            } else if (iA07 == 3) {
                                int iA08 = c8144i3.A04(5);
                                if (A01[2].charAt(5) != 'Y') {
                                    A01[4] = "aa1RJ7BCBlwM7vwazXvLRdZdGuMfd";
                                    if (c8144i3.A0F()) {
                                        c8144i3.A08(5);
                                        if (c8144i3.A0F()) {
                                            c8144i3.A08(4);
                                        }
                                        boolean zA0F5 = c8144i3.A0F();
                                        if (A01[7].charAt(12) != 'f') {
                                            A01[3] = "siunT5tH9lmRRUsefytL8Z8WBvkSDqJv";
                                            if (zA0F5) {
                                                c8144i3.A08(4);
                                            }
                                        } else if (zA0F5) {
                                            c8144i3.A08(4);
                                        }
                                        if (c8144i3.A0F()) {
                                            c8144i3.A08(4);
                                        }
                                        if (c8144i3.A0F()) {
                                            c8144i3.A08(4);
                                        }
                                        if (c8144i3.A0F()) {
                                            c8144i3.A08(4);
                                        }
                                        if (c8144i3.A0F()) {
                                            c8144i3.A08(4);
                                        }
                                        if (c8144i3.A0F()) {
                                            c8144i3.A08(4);
                                        }
                                        if (c8144i3.A0F()) {
                                            if (c8144i3.A0F()) {
                                                c8144i3.A08(4);
                                            }
                                            boolean zA0F6 = c8144i3.A0F();
                                            if (A01[0].length() != 25) {
                                                A01[3] = "qJzivxaQKyIBuYFA9MtvwwNWCqeYoXjr";
                                                if (zA0F6) {
                                                    c8144i3.A08(4);
                                                }
                                            } else {
                                                A01[4] = "1LYtBwQIYeIEBcVIN3d1egxpsMHGR";
                                                if (zA0F6) {
                                                    c8144i3.A08(4);
                                                }
                                            }
                                        }
                                    }
                                    if (c8144i3.A0F()) {
                                        c8144i3.A08(5);
                                        if (c8144i3.A0F()) {
                                            c8144i3.A08(7);
                                            if (c8144i3.A0F()) {
                                                c8144i3.A08(8);
                                            }
                                        }
                                    }
                                    c8144i3.A08((iA08 + 2) * 8);
                                    c8144i3.A05();
                                }
                            }
                            if (iA06 < 2) {
                                if (c8144i3.A0F()) {
                                    c8144i3.A08(14);
                                }
                                if (iA06 == 0) {
                                    boolean zA0F7 = c8144i3.A0F();
                                    if (A01[3].charAt(19) == 'o') {
                                        throw new RuntimeException();
                                    }
                                    A01[7] = "QhdrNZH86wiyPRhOg3115VM5H2ye2eOo";
                                    if (zA0F7) {
                                        c8144i3.A08(14);
                                    }
                                }
                            }
                            if (c8144i3.A0F()) {
                                if (iA04 == 0) {
                                    c8144i3.A08(5);
                                } else {
                                    for (int i14 = 0; i14 < i7; i14++) {
                                        if (c8144i3.A0F()) {
                                            c8144i3.A08(5);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (c8144i3.A0F()) {
                    c8144i3.A08(5);
                    if (iA06 == 2) {
                        c8144i3.A08(4);
                    }
                    if (iA06 >= 6) {
                        c8144i3.A08(2);
                    }
                    if (c8144i3.A0F()) {
                        i10 = 8;
                        c8144i3.A08(8);
                    } else {
                        i10 = 8;
                    }
                    if (iA06 == 0 && c8144i3.A0F()) {
                        c8144i3.A08(i10);
                    }
                    i8 = 3;
                    if (iA05 < 3) {
                        c8144i3.A06();
                    }
                } else {
                    i8 = 3;
                }
                if (i13 == 0 && iA04 != i8) {
                    c8144i3.A06();
                }
                if (i13 == 2) {
                    if (iA04 == i8 || c8144i3.A0F()) {
                        i9 = 6;
                        c8144i3.A08(6);
                    } else {
                        i9 = 6;
                    }
                } else {
                    i9 = 6;
                }
                strA0A = A0A(9, 10, 9);
                if (c8144i3.A0F() && c8144i3.A04(i9) == 1) {
                    int iA09 = c8144i3.A04(8);
                    if (A01[7].charAt(12) != 'f') {
                        A01[3] = "mwUU62KT2JwJH8xWNEdUxXNFBfz6EuUo";
                        if (iA09 == 1) {
                            strA0A = A0A(19, 14, 6);
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        strA0A = A0A(0, 9, 27);
        c8144i3.A08(32);
        int iA010 = c8144i3.A04(2);
        iA01 = A01(iA010, c8144i3.A04(6));
        c8144i3.A08(8);
        int iA011 = c8144i3.A04(3);
        if ((iA011 & 1) != 0 && iA011 != 1) {
            i3 = 2;
            c8144i3.A08(2);
        } else {
            i3 = 2;
        }
        if ((iA011 & 4) != 0) {
            c8144i3.A08(i3);
        }
        if (iA011 == i3) {
            c8144i3.A08(i3);
        }
        i4 = A05[iA010];
        i5 = 1536;
        i6 = A04[iA011] + (c8144i3.A0F() ? 1 : 0);
        return new C7700AU(strA0A, i13, i6, i4, iA01, i5);
    }
}
