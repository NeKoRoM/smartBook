package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.B6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7738B6 {
    public static byte[] A00;
    public static String[] A01 = {"Q5YmFWlnR5UwYdfdhbWnWDAFZJXmhRpv", "pbZNQfZIEs1SNcZO0zs6qP5OkaISQtwt", "4zG9yYWQyQveu", "FYvUEoMpOg3hka6RJqEpZvWO8PPoRHV2", "9FscUhrcId3cAgtAb5GJ6Xt6AS7cgtAq", "aj4E6w0PUq5nqaq6dNrKw553aukh9OQl", "389BeR8VkLVuOX9G1z", "f1lnET0"};
    public static final int[] A02;
    public static final int[] A03;
    public static final int[] A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A03(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        C8144I3 c8144i3A04 = A04(bArr);
        c8144i3A04.A08(60);
        int i3 = A02[c8144i3A04.A04(6)];
        int i4 = A03[c8144i3A04.A04(4)];
        int iA04 = c8144i3A04.A04(5);
        int i5 = iA04 >= A04.length ? -1 : (A04[iA04] * 1000) / 2;
        c8144i3A04.A08(10);
        int iA05 = c8144i3A04.A04(2);
        if (A01[3].charAt(5) == 'P') {
            throw new RuntimeException();
        }
        A01[4] = "MuH0kIyyozsoWddCoQuVDTZonM6AA1pg";
        return Format.A07(str, A05(0, 13, 75), null, i5, -1, i3 + (iA05 > 0 ? 1 : 0), i4, null, drmInitData, 0, str2);
    }

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{Ascii.f52484GS, 49, 32, 37, 43, -21, 50, 42, 32, -22, 32, 48, 47};
    }

    static {
        A06();
        A02 = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        A03 = new int[]{-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, 48000, -1, -1};
        A04 = new int[]{64, InterfaceC13347c3.d.b.f99519j, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, C13781a.f101803n, IronSourceConstants.IS_AD_UNIT_CAPPED, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    }

    public static int A00(ByteBuffer byteBuffer) {
        int nblks;
        int iPosition = byteBuffer.position();
        int position = byteBuffer.get(iPosition);
        switch (position) {
            case -2:
                int position2 = iPosition + 5;
                int i3 = (byteBuffer.get(position2) & 1) << 6;
                int position3 = iPosition + 4;
                nblks = i3 | ((byteBuffer.get(position3) & 252) >> 2);
                break;
            case -1:
                int position4 = iPosition + 4;
                int i4 = (byteBuffer.get(position4) & 7) << 4;
                int position5 = iPosition + 7;
                nblks = i4 | ((byteBuffer.get(position5) & 60) >> 2);
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                int position6 = iPosition + 5;
                int i5 = (byteBuffer.get(position6) & 7) << 4;
                int position7 = iPosition + 6;
                nblks = i5 | ((byteBuffer.get(position7) & 60) >> 2);
                break;
            default:
                int position8 = iPosition + 4;
                int i6 = (byteBuffer.get(position8) & 1) << 6;
                int position9 = iPosition + 5;
                nblks = i6 | ((byteBuffer.get(position9) & 252) >> 2);
                break;
        }
        int position10 = nblks + 1;
        return position10 * 32;
    }

    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003c  */
    public static int A01(byte[] bArr) {
        int i3;
        boolean z2 = false;
        switch (bArr[0]) {
            case -2:
                int i4 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
                byte b3 = bArr[6];
                if (A01[3].charAt(5) != 'P') {
                    A01[2] = "NpAlLABwFQFe5";
                    i3 = (i4 | ((b3 & 240) >> 4)) + 1;
                    if (z2) {
                        return (i3 * 16) / 14;
                    }
                    return i3;
                }
                throw new RuntimeException();
            case -1:
                i3 = (((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4) | ((bArr[9] & 60) >> 2)) + 1;
                z2 = true;
                if (z2) {
                    return (i3 * 16) / 14;
                }
                return i3;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                i3 = (((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4) | ((bArr[8] & 60) >> 2)) + 1;
                z2 = true;
                if (z2) {
                    return (i3 * 16) / 14;
                }
                return i3;
            default:
                int i5 = (bArr[5] & 3) << 12;
                int i6 = (bArr[6] & 255) << 4;
                if (A01[4].charAt(12) != 'K') {
                    String[] strArr = A01;
                    strArr[6] = "PlfY379TAwnazPRd5q";
                    strArr[7] = "VbrLe8k";
                    i3 = (i5 | i6 | ((bArr[7] & 240) >> 4)) + 1;
                    if (z2) {
                        return (i3 * 16) / 14;
                    }
                    return i3;
                }
                throw new RuntimeException();
        }
    }

    public static int A02(byte[] bArr) {
        int i3;
        switch (bArr[0]) {
            case -2:
                int nblks = bArr[5];
                i3 = ((nblks & 1) << 6) | ((bArr[4] & 252) >> 2);
                break;
            case -1:
                i3 = ((bArr[4] & 7) << 4) | ((bArr[7] & 60) >> 2);
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                i3 = ((bArr[5] & 7) << 4) | ((bArr[6] & 60) >> 2);
                break;
            default:
                i3 = ((bArr[4] & 1) << 6) | ((bArr[5] & 252) >> 2);
                break;
        }
        int nblks2 = i3 + 1;
        return nblks2 * 32;
    }

    public static C8144I3 A04(byte[] bArr) {
        if (bArr[0] == 127) {
            return new C8144I3(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (A08(bArrCopyOf)) {
            for (int i3 = 0; i3 < bArrCopyOf.length - 1; i3 += 2) {
                byte b3 = bArrCopyOf[i3];
                bArrCopyOf[i3] = bArrCopyOf[i3 + 1];
                bArrCopyOf[i3 + 1] = b3;
            }
        }
        C8144I3 c8144i3 = new C8144I3(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C8144I3 c8144i4 = new C8144I3(bArrCopyOf);
            while (c8144i4.A01() >= 16) {
                c8144i4.A08(2);
                c8144i3.A0A(c8144i4.A04(14), 14);
            }
        }
        c8144i3.A0B(bArrCopyOf);
        if (A01[3].charAt(5) == 'P') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[5] = "MmKi7b0sfZEENPZj4CT4hoOnJABUQCnv";
        strArr[1] = "HlEGlOBrKKriZ52mssjH9VMTQOaRBxBc";
        return c8144i3;
    }

    public static boolean A07(int i3) {
        return i3 == 2147385345 || i3 == -25230976 || i3 == 536864768 || i3 == -14745368;
    }

    public static boolean A08(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }
}
