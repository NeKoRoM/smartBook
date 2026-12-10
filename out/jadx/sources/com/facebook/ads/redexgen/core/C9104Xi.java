package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ApicFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.BinaryFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterTocFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.CommentFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.GeobFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.PrivFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.TextInformationFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.UrlLinkFrame;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xi */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9104Xi implements InterfaceC7889Db {
    public static byte[] A01;
    public static String[] A02 = {"oDcarx9FEV95l", "ZTtmoYFQI4gqa1qx5G8sf9d7DJClXSOg", "4BWiiQEHzTJJ", "sM9tLFh19BbK8", "f3pvpmQKnWva5xh3Eex5w2xyNPMIbB03", "EKLMFNQM5OgFXY3Ny", "aUxYV7Tn322", "5RuBVxa5hmFU3oUcV3HVFMdvL2Njpkaf"};
    public static final int A03;
    public static final InterfaceC7901Dn A04;
    public final InterfaceC7901Dn A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static ChapterFrame A06(C8145I4 c8145i4, int i3, int i4, boolean z2, int i5, InterfaceC7901Dn interfaceC7901Dn) throws UnsupportedEncodingException {
        int iA06 = c8145i4.A06();
        int iA02 = A02(c8145i4.A00, iA06);
        String str = new String(c8145i4.A00, iA06, iA02 - iA06, A0I(169, 10, 107));
        c8145i4.A0Y(iA02 + 1);
        int iA08 = c8145i4.A08();
        int iA09 = c8145i4.A08();
        long jA0M = c8145i4.A0M();
        if (jA0M == 4294967295L) {
            jA0M = -1;
        }
        long jA0M2 = c8145i4.A0M();
        if (jA0M2 == 4294967295L) {
            jA0M2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        int i6 = iA06 + i3;
        while (c8145i4.A06() < i6) {
            Id3Frame id3FrameA0B = A0B(i4, c8145i4, z2, i5, interfaceC7901Dn);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, iA08, iA09, jA0M, jA0M2, id3FrameArr);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static GeobFrame A09(C8145I4 c8145i4, int i3) throws UnsupportedEncodingException {
        int iA0E = c8145i4.A0E();
        String strA0H = A0H(iA0E);
        byte[] bArr = new byte[i3 - 1];
        c8145i4.A0c(bArr, 0, i3 - 1);
        int iA02 = A02(bArr, 0);
        String str = new String(bArr, 0, iA02, A0I(169, 10, 107));
        int i4 = iA02 + 1;
        int iA03 = A03(bArr, i4, iA0E);
        String strA0K = A0K(bArr, i4, iA03, strA0H);
        int iA00 = A00(iA0E) + iA03;
        int iA04 = A03(bArr, iA00, iA0E);
        return new GeobFrame(str, strA0K, A0K(bArr, iA00, iA04, strA0H), A0N(bArr, A00(iA0E) + iA04, bArr.length));
    }

    public static String A0I(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0L() {
        A01 = new byte[]{Ascii.f52483FS, 90, Ascii.f52483FS, 90, Ascii.f52483FS, 90, 66, 4, 66, 4, 66, 4, 66, 4, 70, 74, Ascii.f52482FF, Ascii.CAN, Ascii.f52493VT, 7, Ascii.f52489SI, 57, 3, Ascii.DLE, Ascii.f52489SI, 87, 4, 33, 52, 33, 96, 52, 47, 47, 96, 51, 40, 47, 50, 52, 96, 52, 47, 96, 34, 37, 96, 33, 46, 96, 9, 4, 115, 96, 52, 33, 39, 37, 2, 10, Ascii.f52489SI, 6, 7, 67, Ascii.ETB, Ascii.f52482FF, 67, 7, 6, 0, Ascii.f52482FF, 7, 6, 67, 5, 17, 2, Ascii.f52490SO, 6, 89, 67, 10, 7, 94, 64, 103, 111, 106, 99, 98, 38, 114, 105, 38, 112, 103, 106, 111, 98, 103, 114, 99, 38, 79, 66, 53, 38, 114, 103, 97, 38, 113, 111, 114, 110, 38, 107, 103, 108, 105, 116, 80, 99, 116, 117, 111, 105, 104, 59, 91, 111, 124, 112, 120, 61, 110, 116, 103, 120, 61, 120, 101, 126, 120, 120, 121, 110, 61, 111, 120, 112, 124, 116, 115, 116, 115, 122, 61, 105, 124, 122, 61, 121, 124, 105, 124, Ascii.f52481EM, Ascii.DC4, 99, Utf8.REPLACEMENT_BYTE, 37, 57, 91, 78, 78, 67, 79, 91, 71, 19, 62, 105, Ascii.f52488RS, Utf8.REPLACEMENT_BYTE, 57, 53, 62, Utf8.REPLACEMENT_BYTE, 40, 106, 82, 80, 73, 73, 92, 93, Ascii.f52481EM, 112, 125, 10, Ascii.f52481EM, 77, 88, 94, Ascii.f52481EM, 78, 80, 77, 81, Ascii.f52481EM, 84, 88, 83, 86, 75, 111, 92, 75, 74, 80, 86, 87, 4, Ascii.f52493VT, Ascii.f52481EM, 88, 87, 93, Ascii.f52481EM, 76, 87, 93, 92, 95, 80, 87, 92, 93, Ascii.f52481EM, 90, 86, 84, 73, 75, 92, 74, 74, 80, 86, 87, Ascii.f52481EM, 74, 90, 81, 92, 84, 92, 105, 81, 83, 74, 74, 95, 94, Ascii.SUB, 115, 126, 9, Ascii.SUB, 78, 91, 93, Ascii.SUB, 77, 83, 78, 82, Ascii.SUB, 79, 84, 73, 79, 74, 74, 85, 72, 78, 95, 94, Ascii.SUB, 87, 91, 80, 85, 72, 108, 95, 72, 73, 83, 85, 84, 7, 75, 115, 113, 104, 104, 113, 118, Ascii.DEL, 56, 109, 118, 107, 109, 104, 104, 119, 106, 108, 125, 124, 56, 123, 119, 117, 104, 106, 125, 107, 107, 125, 124, 56, 119, 106, 56, 125, 118, 123, 106, 97, 104, 108, 125, 124, 56, 126, 106, 121, 117, 125, Ascii.CAN, Ascii.DC4, Ascii.DC4, Ascii.DC4, 67, 66, 80, 59, 39, 32, 2, 3, 17, 122, 102, 97, Ascii.NAK, Ascii.DC2, 72, 73, 91, 48, 37, 4, Utf8.REPLACEMENT_BYTE, 52, 41, 33, 52, 50, 37, 52, 53, 113, 55, 56, 35, 34, 37, 113, 37, 57, 35, 52, 52, 113, 51, 40, 37, 52, 34, 113, 62, 55, 113, Ascii.CAN, Ascii.NAK, 98, 113, 37, 48, 54, 113, 57, 52, 48, 53, 52, 35, 107, 113, Ascii.f52492US, 36, 57, Utf8.REPLACEMENT_BYTE, 58, 58, 37, 56, 62, 47, 46, 106, 41, 34, 43, 56, 43, 41, 62, 47, 56, 106, 47, 36, 41, 37, 46, 35, 36, 45, 117, 122, 122, 122, 41, 45, 33, 39, 37, 111, 70, 66, 78, 72, 74, 0, 69, 95, 74, 72, 121, 125, 113, 119, 117, Utf8.REPLACEMENT_BYTE, 122, 96, 119};
    }

    static {
        A0L();
        A04 = new C9105Xj();
        A03 = AbstractC8161IK.A08(A0I(166, 3, 77));
    }

    public C9104Xi() {
        this(null);
    }

    public C9104Xi(InterfaceC7901Dn interfaceC7901Dn) {
        this.A00 = interfaceC7901Dn;
    }

    public static int A00(int i3) {
        if (i3 == 0 || i3 == 3) {
            return 1;
        }
        return 2;
    }

    public static int A01(C8145I4 c8145i4, int i3) {
        byte[] bArr = c8145i4.A00;
        for (int iA06 = c8145i4.A06(); iA06 + 1 < i3; iA06++) {
            int i4 = bArr[iA06];
            if ((i4 & 255) == 255) {
                int i5 = iA06 + 1;
                int i6 = A02[2].length();
                if (i6 != 12) {
                    throw new RuntimeException();
                }
                String[] strArr = A02;
                strArr[5] = "fMvheGAz69fX12AY3";
                strArr[6] = "xzSVXT6CIC9";
                if (bArr[i5] == 0) {
                    int i7 = iA06 + 1;
                    System.arraycopy(bArr, iA06 + 2, bArr, i7, (i3 - iA06) - 2);
                    i3--;
                }
            }
        }
        return i3;
    }

    public static int A02(byte[] bArr, int i3) {
        while (i3 < i) {
            int i4 = bArr[i3];
            if (i4 == 0) {
                return i3;
            }
            i3++;
        }
        int i5 = bArr.length;
        return i5;
    }

    public static int A03(byte[] bArr, int i3, int i4) {
        int iA02 = A02(bArr, i3);
        if (i4 == 0 || i4 == 3) {
            return iA02;
        }
        while (iA02 < terminationPos - 1) {
            int terminationPos = iA02 % 2;
            if (terminationPos == 0) {
                int terminationPos2 = iA02 + 1;
                if (bArr[terminationPos2] == 0) {
                    return iA02;
                }
            }
            int i5 = iA02 + 1;
            String[] strArr = A02;
            String str = strArr[0];
            String str2 = strArr[3];
            int length = str.length();
            int terminationPos3 = str2.length();
            if (length != terminationPos3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "c1mKOA0yx6PM3ayoz9Rx2ZFyjjZjHwoF";
            strArr2[7] = "pETkHlW31R8gYQsHDxP1siPj2h04g4up";
            iA02 = A02(bArr, i5);
        }
        int terminationPos4 = bArr.length;
        return terminationPos4;
    }

    public static ApicFrame A04(C8145I4 c8145i4, int i3, int i4) throws UnsupportedEncodingException {
        int iA02;
        String strA0M;
        int descriptionStartIndex = c8145i4.A0E();
        String strA0H = A0H(descriptionStartIndex);
        int encoding = i3 - 1;
        byte[] bArr = new byte[encoding];
        int encoding2 = i3 - 1;
        c8145i4.A0c(bArr, 0, encoding2);
        String strA0I = A0I(458, 6, 93);
        String strA0I2 = A0I(169, 10, 107);
        if (i4 == 2) {
            iA02 = 2;
            strA0M = strA0I + AbstractC8161IK.A0M(new String(bArr, 0, 3, strA0I2));
            if (A0I(474, 9, 13).equals(strA0M)) {
                strA0M = A0I(464, 10, 50);
            }
        } else {
            iA02 = A02(bArr, 0);
            strA0M = AbstractC8161IK.A0M(new String(bArr, 0, iA02, strA0I2));
            if (strA0M.indexOf(47) == -1) {
                strA0M = strA0I + strA0M;
            }
        }
        int encoding3 = iA02 + 1;
        int i5 = bArr[encoding3] & 255;
        int i6 = iA02 + 2;
        int mimeTypeEndIndex = A03(bArr, i6, descriptionStartIndex);
        int encoding4 = mimeTypeEndIndex - i6;
        String str = new String(bArr, i6, encoding4, strA0H);
        int iA00 = A00(descriptionStartIndex) + mimeTypeEndIndex;
        int encoding5 = bArr.length;
        return new ApicFrame(strA0M, str, i5, A0N(bArr, iA00, encoding5));
    }

    public static BinaryFrame A05(C8145I4 c8145i4, int i3, String str) {
        byte[] bArr = new byte[i3];
        c8145i4.A0c(bArr, 0, i3);
        return new BinaryFrame(str, bArr);
    }

    public static ChapterTocFrame A07(C8145I4 c8145i4, int i3, int i4, boolean z2, int elementIdEndIndex, InterfaceC7901Dn interfaceC7901Dn) throws UnsupportedEncodingException {
        int iA06 = c8145i4.A06();
        int iA02 = A02(c8145i4.A00, iA06);
        String strA0I = A0I(169, 10, 107);
        String str = new String(c8145i4.A00, iA06, iA02 - iA06, strA0I);
        c8145i4.A0Y(iA02 + 1);
        int framePosition = c8145i4.A0E();
        boolean z3 = (framePosition & 2) != 0;
        boolean z4 = (framePosition & 1) != 0;
        int iA0E = c8145i4.A0E();
        String[] strArr = new String[iA0E];
        for (int i5 = 0; i5 < iA0E; i5++) {
            int startIndex = c8145i4.A06();
            int i6 = A02(c8145i4.A00, startIndex);
            strArr[i5] = new String(c8145i4.A00, startIndex, i6 - startIndex, strA0I);
            c8145i4.A0Y(i6 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = iA06 + i3;
        while (c8145i4.A06() < i7) {
            Id3Frame id3FrameA0B = A0B(i4, c8145i4, z2, elementIdEndIndex, interfaceC7901Dn);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z3, z4, strArr, id3FrameArr);
    }

    public static CommentFrame A08(C8145I4 c8145i4, int i3) throws UnsupportedEncodingException {
        if (i3 < 4) {
            return null;
        }
        int textStartIndex = c8145i4.A0E();
        String strA0H = A0H(textStartIndex);
        byte[] bArr = new byte[3];
        c8145i4.A0c(bArr, 0, 3);
        String description = new String(bArr, 0, 3);
        int encoding = i3 - 4;
        byte[] data = new byte[encoding];
        int encoding2 = i3 - 4;
        c8145i4.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, textStartIndex);
        String language = new String(data, 0, encoding3, strA0H);
        int iA00 = A00(textStartIndex) + encoding3;
        int encoding4 = A03(data, iA00, textStartIndex);
        String charset = A0K(data, iA00, encoding4, strA0H);
        return new CommentFrame(description, language, charset);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x010f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0142  */
    /* JADX WARN: Code duplicated, block: B:61:0x014b  */
    public static C7902Do A0A(C8145I4 c8145i4) {
        int id;
        int id2;
        int iA04 = c8145i4.A04();
        String strA0I = A0I(179, 10, 71);
        if (iA04 < 10) {
            Log.w(strA0I, A0I(26, 31, 93));
            return null;
        }
        int iA0G = c8145i4.A0G();
        int i3 = A03;
        if (A02[4].charAt(31) != 'T') {
            String[] strArr = A02;
            strArr[5] = "3bh22znwtKLXIEc5b";
            strArr[6] = "U0H8GjgN3sI";
            if (iA0G != i3) {
                Log.w(strA0I, A0I(376, 48, 76) + iA0G);
                return null;
            }
            int flags = c8145i4.A0E();
            boolean z2 = true;
            c8145i4.A0Z(1);
            int iA0E = c8145i4.A0E();
            int extendedHeaderSize = c8145i4.A0D();
            if (flags == 2) {
                int i4 = iA0E & 64;
                int majorVersion = A02[4].charAt(31);
                if (majorVersion != 84) {
                    A02[2] = "pvKXBXNv1Wgv";
                    int id3 = i4 != 0 ? 1 : 0;
                    if (id3 != 0) {
                        Log.w(strA0I, A0I(PsExtractor.PRIVATE_STREAM_1, 68, 36));
                        return null;
                    }
                }
            } else if (flags == 3) {
                int i5 = iA0E & 64;
                String[] strArr2 = A02;
                String str = strArr2[0];
                String str2 = strArr2[3];
                int majorVersion2 = str.length();
                int id4 = str2.length();
                if (majorVersion2 == id4) {
                    String[] strArr3 = A02;
                    strArr3[5] = "X6KSpSJfIAoYqs6Su";
                    strArr3[6] = "DnOPfpbBcog";
                    if (i5 != 0) {
                        id2 = 1;
                    } else {
                        id2 = 0;
                    }
                } else if (i5 != 0) {
                    id2 = 1;
                } else {
                    id2 = 0;
                }
                if (id2 != 0) {
                    int id5 = c8145i4.A08();
                    c8145i4.A0Z(id5);
                    extendedHeaderSize -= id5 + 4;
                }
            } else if (flags == 4) {
                int id6 = iA0E & 64;
                int id7 = id6 != 0 ? 1 : 0;
                if (id7 != 0) {
                    int majorVersion3 = c8145i4.A0D();
                    int id8 = majorVersion3 - 4;
                    c8145i4.A0Z(id8);
                    extendedHeaderSize -= majorVersion3;
                }
                int i6 = iA0E & 16;
                String[] strArr4 = A02;
                String str3 = strArr4[1];
                String str4 = strArr4[7];
                int majorVersion4 = str3.charAt(4);
                int id9 = str4.charAt(4);
                if (majorVersion4 != id9) {
                    A02[2] = "Is58gNz9aihp";
                    if (i6 != 0) {
                        id = 1;
                    } else {
                        id = 0;
                    }
                } else if (i6 != 0) {
                    id = 1;
                } else {
                    id = 0;
                }
                if (id != 0) {
                    extendedHeaderSize -= 10;
                }
            } else {
                Log.w(strA0I, A0I(257, 46, 39) + flags);
                return null;
            }
            if (flags < 4) {
                int framesSize = iA0E & 128;
                int majorVersion5 = A02[2].length();
                if (majorVersion5 != 12) {
                    String[] strArr5 = A02;
                    strArr5[0] = "tuvdstMwTCZGP";
                    strArr5[3] = "3DrBnozHMrlNT";
                    if (framesSize == 0) {
                        z2 = false;
                    }
                } else {
                    String[] strArr6 = A02;
                    strArr6[5] = "MmiJwUUasORzBfR26";
                    strArr6[6] = "dsnghQQpSXU";
                    if (framesSize == 0) {
                        z2 = false;
                    }
                }
            } else {
                z2 = false;
            }
            return new C7902Do(flags, z2, extendedHeaderSize);
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code duplicated, block: B:137:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:151:0x0206 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x0208 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x021b A[Catch: UnsupportedEncodingException -> 0x025d, all -> 0x026e, Merged into TryCatch #0 {all -> 0x026e, UnsupportedEncodingException -> 0x025d, blocks: (B:92:0x0143, B:158:0x0225, B:161:0x025d, B:94:0x014b, B:106:0x0184, B:108:0x018c, B:116:0x01a6, B:125:0x01bd, B:136:0x01d7, B:143:0x01e8, B:150:0x01f9, B:155:0x020e, B:156:0x021b), top: B:169:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0178  */
    public static Id3Frame A0B(int frameId3, C8145I4 c8145i4, boolean z2, int i3, InterfaceC7901Dn interfaceC7901Dn) {
        int iA0E;
        int iA0G;
        int frameSize;
        Id3Frame id3FrameA05;
        int frameId2 = c8145i4.A0E();
        int frameId1 = c8145i4.A0E();
        int frameId0 = c8145i4.A0E();
        if (frameId3 >= 3) {
            iA0E = c8145i4.A0E();
        } else {
            iA0E = 0;
        }
        if (frameId3 == 4) {
            int iA0H = c8145i4.A0H();
            if (!z2) {
                int frameSize2 = iA0H >> 8;
                int i4 = (iA0H & 255) | ((frameSize2 & 255) << 7);
                int frameSize3 = iA0H >> 16;
                int i5 = i4 | ((frameSize3 & 255) << 14);
                int frameSize4 = iA0H >> 24;
                iA0G = i5 | ((frameSize4 & 255) << 21);
            } else {
                iA0G = iA0H;
            }
        } else if (frameId3 == 3) {
            iA0G = c8145i4.A0H();
        } else {
            iA0G = c8145i4.A0G();
        }
        if (frameId3 >= 3) {
            frameSize = c8145i4.A0I();
        } else {
            frameSize = 0;
        }
        if (frameId2 == 0 && frameId1 == 0 && frameId0 == 0 && iA0E == 0 && iA0G == 0 && frameSize == 0) {
            c8145i4.A0Y(c8145i4.A07());
            return null;
        }
        int flags = c8145i4.A06() + iA0G;
        int iA07 = c8145i4.A07();
        String strA0I = A0I(179, 10, 71);
        if (flags > iA07) {
            Log.w(strA0I, A0I(TsExtractor.TS_STREAM_TYPE_AC3, 37, 0));
            c8145i4.A0Y(c8145i4.A07());
            return null;
        }
        if (interfaceC7901Dn != null && !interfaceC7901Dn.A5w(frameId3, frameId2, frameId1, frameId0, iA0E)) {
            c8145i4.A0Y(flags);
            return null;
        }
        int frameSize5 = 0;
        boolean isEncrypted = false;
        int nextFramePosition = 0;
        int i6 = 0;
        boolean z3 = false;
        if (frameId3 == 3) {
            i6 = (frameSize & 128) != 0 ? 1 : 0;
            isEncrypted = (frameSize & 64) != 0;
            z3 = (frameSize & 32) != 0;
            frameSize5 = i6;
        } else if (frameId3 == 4) {
            z3 = (frameSize & 64) != 0;
            frameSize5 = (frameSize & 8) != 0 ? 1 : 0;
            isEncrypted = (frameSize & 4) != 0;
            nextFramePosition = (frameSize & 2) != 0 ? 1 : 0;
            i6 = (frameSize & 1) != 0 ? 1 : 0;
        }
        if (frameSize5 != 0 || isEncrypted) {
            Log.w(strA0I, A0I(303, 50, 5));
            c8145i4.A0Y(flags);
            return null;
        }
        if (z3) {
            iA0G--;
            String[] strArr = A02;
            if (strArr[5].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            A02[4] = "zESHbWOfVddGi2EEtSYEjeiqsEt2KVkh";
            c8145i4.A0Z(1);
        }
        if (i6 != 0) {
            iA0G -= 4;
            c8145i4.A0Z(4);
        }
        if (nextFramePosition != 0) {
            iA0G = A01(c8145i4, iA0G);
        }
        try {
            if (frameId2 == 84 && frameId1 == 88 && frameId0 == 88 && (frameId3 == 2 || iA0E == 88)) {
                id3FrameA05 = A0D(c8145i4, iA0G);
            } else if (frameId2 == 84) {
                String id = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                id3FrameA05 = A0E(c8145i4, iA0G, id);
            } else {
                String[] strArr2 = A02;
                if (strArr2[1].charAt(4) != strArr2[7].charAt(4)) {
                    String[] strArr3 = A02;
                    strArr3[5] = "bQX4L1ovrnUAFd0js";
                    strArr3[6] = "gSSXKYJef4t";
                    if (frameId2 == 87) {
                        if (frameId1 != 88 && frameId0 == 88 && (frameId3 == 2 || iA0E == 88)) {
                            id3FrameA05 = A0F(c8145i4, iA0G);
                        }
                    }
                } else if (frameId2 == 87) {
                    if (frameId1 != 88) {
                    }
                }
                if (frameId2 == 87) {
                    String id2 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A0G(c8145i4, iA0G, id2);
                } else if (frameId2 == 80 && frameId1 == 82 && frameId0 == 73 && iA0E == 86) {
                    id3FrameA05 = A0C(c8145i4, iA0G);
                } else if (frameId2 == 71 && frameId1 == 69 && frameId0 == 79 && (iA0E == 66 || frameId3 == 2)) {
                    id3FrameA05 = A09(c8145i4, iA0G);
                } else if (frameId3 == 2) {
                    if (frameId2 == 80 && frameId1 == 73 && frameId0 == 67) {
                        id3FrameA05 = A04(c8145i4, iA0G, frameId3);
                    } else if (frameId2 == 67 || frameId1 != 79 || frameId0 != 77 || (iA0E != 77 && frameId3 != 2)) {
                        if (frameId2 != 67 && frameId1 == 72 && frameId0 == 65 && iA0E == 80) {
                            id3FrameA05 = A06(c8145i4, iA0G, frameId3, z2, i3, interfaceC7901Dn);
                        } else if (frameId2 != 67 && frameId1 == 84 && frameId0 == 79 && iA0E == 67) {
                            id3FrameA05 = A07(c8145i4, iA0G, frameId3, z2, i3, interfaceC7901Dn);
                        } else {
                            String id3 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c8145i4, iA0G, id3);
                        }
                    } else {
                        id3FrameA05 = A08(c8145i4, iA0G);
                    }
                } else if (frameId2 == 65 && frameId1 == 80 && frameId0 == 73 && iA0E == 67) {
                    id3FrameA05 = A04(c8145i4, iA0G, frameId3);
                } else if (frameId2 == 67) {
                    if (frameId2 != 67) {
                        if (frameId2 != 67) {
                            String id4 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c8145i4, iA0G, id4);
                        } else {
                            String id5 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                            id3FrameA05 = A05(c8145i4, iA0G, id5);
                        }
                    } else if (frameId2 != 67) {
                        String id6 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c8145i4, iA0G, id6);
                    } else {
                        String id7 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c8145i4, iA0G, id7);
                    }
                } else if (frameId2 != 67) {
                    if (frameId2 != 67) {
                        String id8 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c8145i4, iA0G, id8);
                    } else {
                        String id9 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                        id3FrameA05 = A05(c8145i4, iA0G, id9);
                    }
                } else if (frameId2 != 67) {
                    String id10 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A05(c8145i4, iA0G, id10);
                } else {
                    String id11 = A0J(frameId3, frameId2, frameId1, frameId0, iA0E);
                    id3FrameA05 = A05(c8145i4, iA0G, id11);
                }
            }
            if (id3FrameA05 == null) {
                Log.w(strA0I, A0I(57, 27, WebSocketProtocol.PAYLOAD_SHORT) + A0J(frameId3, frameId2, frameId1, frameId0, iA0E) + A0I(14, 12, 119) + iA0G);
            }
            c8145i4.A0Y(flags);
            return id3FrameA05;
        } catch (UnsupportedEncodingException unused) {
            Log.w(strA0I, A0I(424, 30, 87));
            return null;
        } finally {
            c8145i4.A0Y(flags);
        }
    }

    public static PrivFrame A0C(C8145I4 c8145i4, int i3) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i3];
        c8145i4.A0c(bArr, 0, i3);
        int iA02 = A02(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iA02, A0I(169, 10, 107)), A0N(bArr, iA02 + 1, bArr.length));
    }

    public static TextInformationFrame A0D(C8145I4 c8145i4, int i3) throws UnsupportedEncodingException {
        if (i3 < 1) {
            return null;
        }
        int valueStartIndex = c8145i4.A0E();
        String strA0H = A0H(valueStartIndex);
        int encoding = i3 - 1;
        byte[] data = new byte[encoding];
        int encoding2 = i3 - 1;
        c8145i4.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, valueStartIndex);
        String description = new String(data, 0, encoding3, strA0H);
        int iA00 = A00(valueStartIndex) + encoding3;
        int encoding4 = A03(data, iA00, valueStartIndex);
        String strA0K = A0K(data, iA00, encoding4, strA0H);
        String charset = A0I(353, 4, 81);
        return new TextInformationFrame(charset, description, strA0K);
    }

    public static TextInformationFrame A0E(C8145I4 c8145i4, int i3, String str) throws UnsupportedEncodingException {
        if (i3 < 1) {
            return null;
        }
        int iA0E = c8145i4.A0E();
        String strA0H = A0H(iA0E);
        int encoding = i3 - 1;
        byte[] data = new byte[encoding];
        int encoding2 = i3 - 1;
        c8145i4.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, iA0E);
        return new TextInformationFrame(str, null, new String(data, 0, encoding3, strA0H));
    }

    public static UrlLinkFrame A0F(C8145I4 c8145i4, int i3) throws UnsupportedEncodingException {
        if (i3 < 1) {
            return null;
        }
        int descriptionEndIndex = c8145i4.A0E();
        String strA0H = A0H(descriptionEndIndex);
        int encoding = i3 - 1;
        byte[] bArr = new byte[encoding];
        int encoding2 = i3 - 1;
        c8145i4.A0c(bArr, 0, encoding2);
        int encoding3 = A03(bArr, 0, descriptionEndIndex);
        String str = new String(bArr, 0, encoding3, strA0H);
        int iA00 = A00(descriptionEndIndex) + encoding3;
        String strA0K = A0K(bArr, iA00, A02(bArr, iA00), A0I(169, 10, 107));
        String charset = A0I(454, 4, 63);
        return new UrlLinkFrame(charset, str, strA0K);
    }

    public static UrlLinkFrame A0G(C8145I4 c8145i4, int i3, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i3];
        c8145i4.A0c(bArr, 0, i3);
        return new UrlLinkFrame(str, null, new String(bArr, 0, A02(bArr, 0), A0I(169, 10, 107)));
    }

    public static String A0H(int i3) {
        String strA0I = A0I(169, 10, 107);
        switch (i3) {
            case 0:
                return strA0I;
            case 1:
                return A0I(357, 6, 11);
            case 2:
                return A0I(363, 8, 74);
            case 3:
                return A0I(371, 5, 0);
            default:
                return strA0I;
        }
    }

    public static String A0J(int i3, int i4, int i5, int i6, int i7) {
        return i3 == 2 ? String.format(Locale.US, A0I(0, 6, 36), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)) : String.format(Locale.US, A0I(6, 8, 122), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
    }

    public static String A0K(byte[] bArr, int i3, int i4, String str) throws UnsupportedEncodingException {
        if (i4 > i3) {
            int length = bArr.length;
            String[] strArr = A02;
            if (strArr[5].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "2w8qNsEXNbi1RtaKY";
            strArr2[6] = "xIsAvF4aqsL";
            if (i4 <= length) {
                return new String(bArr, i3, i4 - i3, str);
            }
        }
        return A0I(0, 0, 89);
    }

    public static boolean A0M(C8145I4 c8145i4, int i3, int i4, boolean z2) throws Throwable {
        int iA08;
        long jA0M;
        int iA0I;
        int iA06 = c8145i4.A06();
        while (true) {
            try {
                if (c8145i4.A04() < i4) {
                    c8145i4.A0Y(iA06);
                    return true;
                }
                if (i3 >= 3) {
                    try {
                        iA08 = c8145i4.A08();
                        jA0M = c8145i4.A0M();
                        iA0I = c8145i4.A0I();
                    } catch (Throwable th) {
                        th = th;
                        c8145i4.A0Y(iA06);
                        throw th;
                    }
                } else {
                    iA08 = c8145i4.A0G();
                    jA0M = c8145i4.A0G();
                    iA0I = 0;
                }
                if (iA08 == 0 && jA0M == 0 && iA0I == 0) {
                    c8145i4.A0Y(iA06);
                    return true;
                }
                if (i3 == 4 && !z2) {
                    if ((8421504 & jA0M) != 0) {
                        c8145i4.A0Y(iA06);
                        return false;
                    }
                    jA0M = (((jA0M >> 24) & 255) << 21) | (jA0M & 255) | (((jA0M >> 8) & 255) << 7) | (((jA0M >> 16) & 255) << 14);
                }
                boolean z3 = false;
                boolean z4 = false;
                if (i3 == 4) {
                    z3 = (iA0I & 64) != 0;
                    z4 = (iA0I & 1) != 0;
                } else if (i3 == 3) {
                    int minimumFrameSize = iA0I & 32;
                    z3 = minimumFrameSize != 0;
                    int minimumFrameSize2 = iA0I & 128;
                    z4 = minimumFrameSize2 != 0;
                }
                int minimumFrameSize3 = 0;
                if (z3) {
                    minimumFrameSize3 = 0 + 1;
                }
                if (z4) {
                    minimumFrameSize3 += 4;
                }
                if (jA0M < minimumFrameSize3) {
                    c8145i4.A0Y(iA06);
                    return false;
                }
                int minimumFrameSize4 = c8145i4.A04();
                if (minimumFrameSize4 >= jA0M) {
                    int minimumFrameSize5 = (int) jA0M;
                    c8145i4.A0Z(minimumFrameSize5);
                } else {
                    c8145i4.A0Y(iA06);
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static byte[] A0N(byte[] bArr, int i3, int i4) {
        if (i4 <= i3) {
            return new byte[0];
        }
        return Arrays.copyOfRange(bArr, i3, i4);
    }

    public final Metadata A0O(byte[] bArr, int i3) {
        ArrayList arrayList = new ArrayList();
        C8145I4 c8145i4 = new C8145I4(bArr, i3);
        C7902Do c7902DoA0A = A0A(c8145i4);
        if (c7902DoA0A == null) {
            return null;
        }
        int iA06 = c8145i4.A06();
        int frameHeaderSize = c7902DoA0A.A01 == 2 ? 6 : 10;
        int iA01 = c7902DoA0A.A00;
        if (c7902DoA0A.A02) {
            iA01 = A01(c8145i4, c7902DoA0A.A00);
        }
        c8145i4.A0X(iA06 + iA01);
        boolean z2 = false;
        if (!A0M(c8145i4, c7902DoA0A.A01, frameHeaderSize, false)) {
            int i4 = c7902DoA0A.A01;
            String[] strArr = A02;
            if (strArr[0].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "2HRW23rQNZUN4UoGi";
            strArr2[6] = "wx9wVCYymkj";
            if (i4 != 4 || !A0M(c8145i4, 4, frameHeaderSize, true)) {
                Log.w(A0I(179, 10, 71), A0I(84, 45, 27) + c7902DoA0A.A01);
                return null;
            }
            z2 = true;
        }
        while (c8145i4.A04() >= frameHeaderSize) {
            Id3Frame id3FrameA0B = A0B(c7902DoA0A.A01, c8145i4, z2, frameHeaderSize, this.A00);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        return new Metadata(arrayList);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7889Db
    public final Metadata A5N(C7930EX c7930ex) {
        ByteBuffer buffer = c7930ex.A01;
        return A0O(buffer.array(), buffer.limit());
    }
}
