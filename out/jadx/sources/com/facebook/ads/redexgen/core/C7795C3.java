package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.C3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7795C3 {
    public static byte[] A07;
    public static String[] A08 = {"6kStEXL0N53GFq3V1gqexDowqRHYGeCf", "GvacQN", "vwcu66U", "A1GXyDBA", "87T5d6sd1ik", "wZXLMf", "Pesi6L7S5NgS5H9VNXNfznCxhERgloSD", "i5d"};
    public static final int[] A09;
    public static final int[] A0A;
    public static final int[] A0B;
    public static final int[] A0C;
    public static final int[] A0D;
    public static final int[] A0E;
    public static final String[] A0F;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public String A06;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 6);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A07 = new byte[]{87, 67, 82, 95, 89, Ascii.f52481EM, 91, 70, 83, 81, Ascii.CAN, Ascii.f52482FF, Ascii.f52484GS, Ascii.DLE, Ascii.SYN, 86, Ascii.DC4, 9, Ascii.f52483FS, Ascii.f52488RS, 84, 53, 72, 66, 86, 71, 74, 76, Ascii.f52482FF, 78, 83, 70, 68, Ascii.f52490SO, 111, 17};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A04(int i3, C7795C3 c7795c3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if ((i3 & (-2097152)) != -2097152) {
            return false;
        }
        int i9 = (i3 >>> 19) & 3;
        if (A08[4].length() == 11) {
            String[] strArr = A08;
            strArr[0] = "RiUw1eqoDvBahj8V6TDcRS8iwH7eOScG";
            strArr[6] = "kmp5wJKEvw6YmujV2HYKRga0mutSjdRV";
            if (i9 == 1) {
                return false;
            }
            int i10 = (i3 >>> 17) & 3;
            String[] strArr2 = A08;
            if (strArr2[2].length() == strArr2[3].length()) {
                throw new RuntimeException();
            }
            A08[7] = "sO7yywxLPUYvKcLMkDALEGxaOlT";
            if (i10 == 0 || (i4 = (i3 >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i3 >>> 10) & 3) == 3) {
                return false;
            }
            int i11 = A0E[i5];
            if (i9 == 2) {
                i11 /= 2;
            } else if (i9 == 0) {
                i11 /= 4;
            }
            int i12 = i3 >>> 9;
            if (A08[4].length() == 11) {
                String[] strArr3 = A08;
                strArr3[0] = "VOyNOfFo7BnWiNbVlgRj6mnxWRwbIkpB";
                strArr3[6] = "81RrLaAoVLspvvFVdtLQ2olTPTjFw09L";
                int i13 = i12 & 1;
                if (i10 == 3) {
                    i6 = i9 == 3 ? A09[i4 - 1] : A0D[i4 - 1];
                    i8 = (((i6 * SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES) / i11) + i13) * 4;
                    i7 = 384;
                    String[] strArr4 = A08;
                    if (strArr4[2].length() == strArr4[3].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr5 = A08;
                    strArr5[2] = "h6mf2Ke";
                    strArr5[3] = "gfVBXOvo";
                } else {
                    if (i9 == 3) {
                        i6 = i10 == 2 ? A0A[i4 - 1] : A0B[i4 - 1];
                        i7 = 1152;
                        i8 = ((144000 * i6) / i11) + i13;
                    } else {
                        i6 = A0C[i4 - 1];
                        i7 = i10 == 1 ? 576 : 1152;
                        i8 = (((i10 == 1 ? DefaultOggSeeker.MATCH_RANGE : 144000) * i6) / i11) + i13;
                    }
                }
                c7795c3.A03(i9, A0F[3 - i10], i8, i11, ((i3 >> 6) & 3) == 3 ? 1 : 2, i6 * 1000, i7);
                return true;
            }
        }
        throw new RuntimeException();
    }

    static {
        A02();
        A0F = new String[]{A01(10, 13, 127), A01(23, 13, 37), A01(0, 10, 48)};
        A0E = new int[]{44100, 48000, 32000};
        A09 = new int[]{32, 64, 96, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 288, 320, 352, 384, TTAdConstant.PACKAGE_NAME_CODE, 448};
        A0D = new int[]{32, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 144, 160, 176, PsExtractor.AUDIO_STREAM, 224, 256};
        A0A = new int[]{32, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384};
        A0B = new int[]{32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320};
        A0C = new int[]{8, 16, 24, 32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 144, 160};
    }

    public static int A00(int i3) {
        int padding;
        int bitrateIndex;
        int layer;
        int i4;
        int i5;
        int version;
        if ((i3 & (-2097152)) != -2097152 || (padding = (i3 >>> 19) & 3) == 1 || (bitrateIndex = (i3 >>> 17) & 3) == 0 || (layer = (i3 >>> 12) & 15) == 0 || layer == 15 || (i4 = (i3 >>> 10) & 3) == 3) {
            return -1;
        }
        int i6 = A0E[i4];
        if (A08[4].length() == 11) {
            String[] strArr = A08;
            strArr[0] = "SACavNzUqDihaCCVBwhZqH9dgMV7CCgo";
            strArr[6] = "NGXmQ6vSzJX8uyjVaek6YMFly75gW1GO";
            if (padding == 2) {
                i6 /= 2;
            } else if (padding == 0) {
                i6 /= 4;
            }
            int i7 = (i3 >>> 9) & 1;
            if (bitrateIndex == 3) {
                if (padding == 3) {
                    int[] iArr = A09;
                    String[] strArr2 = A08;
                    String str = strArr2[2];
                    String str2 = strArr2[3];
                    int length = str.length();
                    int version2 = str2.length();
                    if (length != version2) {
                        String[] strArr3 = A08;
                        strArr3[1] = "i4D7hx";
                        strArr3[5] = "J2Oys6";
                        int version3 = layer - 1;
                        version = iArr[version3];
                    } else {
                        int version4 = layer - 1;
                        version = iArr[version4];
                    }
                } else {
                    int[] iArr2 = A0D;
                    int layer2 = layer - 1;
                    String[] strArr4 = A08;
                    String str3 = strArr4[1];
                    String str4 = strArr4[5];
                    int bitrate = str3.length();
                    int version5 = str4.length();
                    if (bitrate == version5) {
                        String[] strArr5 = A08;
                        strArr5[0] = "C0vPmVzFtdLa424VF7oLSPXdFv7JPKYl";
                        strArr5[6] = "qJ70LKr8xHxcQctVJa4tIMefqwiAYJOB";
                        version = iArr2[layer2];
                    }
                }
                return (((version * SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES) / i6) + i7) * 4;
            }
            if (padding == 3) {
                if (bitrateIndex == 2) {
                    int version6 = layer - 1;
                    i5 = A0A[version6];
                } else {
                    int version7 = layer - 1;
                    i5 = A0B[version7];
                }
            } else {
                int[] iArr3 = A0C;
                String[] strArr6 = A08;
                String str5 = strArr6[2];
                String str6 = strArr6[3];
                int length2 = str5.length();
                int version8 = str6.length();
                if (length2 != version8) {
                    A08[4] = "atDS8UAgb8L";
                    int version9 = layer - 1;
                    i5 = iArr3[version9];
                }
            }
            if (padding == 3) {
                int version10 = 144000 * i5;
                return (version10 / i6) + i7;
            }
            int version11 = bitrateIndex == 1 ? DefaultOggSeeker.MATCH_RANGE : 144000;
            return ((version11 * i5) / i6) + i7;
        }
        throw new RuntimeException();
    }

    private void A03(int i3, String str, int i4, int i5, int i6, int i7, int i8) {
        this.A05 = i3;
        this.A06 = str;
        this.A02 = i4;
        this.A03 = i5;
        this.A01 = i6;
        this.A00 = i7;
        this.A04 = i8;
    }
}
