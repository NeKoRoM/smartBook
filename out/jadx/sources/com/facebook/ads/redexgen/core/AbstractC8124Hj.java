package com.facebook.ads.redexgen.core;

import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8124Hj {
    public static byte[] A00;
    public static String[] A01 = {"hgkv3K5D7LUdfYtfghp3vny7W6PJ75x1", "5OxuqdKIp2nP9LR2zHzFDLENZioxECvO", "CAnbNdwyZNAIqQCRG3atCxjTS11tGtep", "nI9Q0c0eZRrT7faNpsYhcG", "wvdDgPhEetLkfVyUXU5OqcDmpJOXplEG", "lkGhosMNtvxo3OcAc0XPmTZNlf43dohM", "7WCwK6uLOSx7G5D82H1RtAFjcLrdRlkB", "N3LI1K8U1EAyrNNyoXaRNfYZq4euqJJf"};
    public static final byte[] A02;
    public static final int[] A03;
    public static final int[] A04;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[3].length() == 9) {
                throw new RuntimeException();
            }
            A01[0] = "te1WrCSgggsWDMNxGrks3ULWi6FlwITL";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 52);
            i6++;
        }
    }

    public static void A05() {
        A00 = new byte[]{53, Ascii.f52490SO, 19, Ascii.NAK, Ascii.DLE, Ascii.DLE, Ascii.f52489SI, Ascii.DC2, Ascii.DC4, 5, 4, 64, 1, Ascii.NAK, 4, 9, Ascii.f52489SI, 64, Ascii.f52489SI, 2, 10, 5, 3, Ascii.DC4, 64, Ascii.DC4, Ascii.f52481EM, Ascii.DLE, 5, 90, 64, 113, 74, 87, 81, 84, 84, 75, 86, 80, 65, 64, 4, 65, 84, 103, 75, 74, 66, 77, 67, Ascii.f52488RS, 4};
    }

    static {
        A05();
        A02 = new byte[]{0, 0, 0, 1};
        A04 = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 11025, 8000, 7350};
        A03 = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static int A00(C8144I3 c8144i3) {
        int iA04 = c8144i3.A04(5);
        if (iA04 == 31) {
            int audioObjectType = c8144i3.A04(6);
            return audioObjectType + 32;
        }
        return iA04;
    }

    public static int A01(C8144I3 c8144i3) {
        int iA04 = c8144i3.A04(4);
        if (iA04 == 15) {
            int frequencyIndex = c8144i3.A04(24);
            return frequencyIndex;
        }
        AbstractC8120Hf.A03(iA04 < 13);
        int frequencyIndex2 = A04[iA04];
        return frequencyIndex2;
    }

    public static Pair<Integer, Integer> A02(C8144I3 c8144i3, boolean z2) throws C7670A0 {
        int iA00 = A00(c8144i3);
        int channelConfiguration = A01(c8144i3);
        int sampleRate = c8144i3.A04(4);
        if (iA00 == 5 || iA00 == 29) {
            channelConfiguration = A01(c8144i3);
            iA00 = A00(c8144i3);
            if (iA00 == 22) {
                sampleRate = c8144i3.A04(4);
            }
        }
        if (z2) {
            switch (iA00) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                case 7:
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    A06(c8144i3, iA00, sampleRate);
                    switch (iA00) {
                        case 17:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                            int epConfig = c8144i3.A04(2);
                            if (epConfig == 2 || epConfig == 3) {
                                throw new C7670A0(A04(31, 22, 16) + epConfig);
                            }
                            break;
                    }
                    break;
                case 5:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 18:
                default:
                    throw new C7670A0(A04(0, 31, 84) + iA00);
            }
        }
        int channelCount = A03[sampleRate];
        AbstractC8120Hf.A03(channelCount != -1);
        return Pair.create(Integer.valueOf(channelConfiguration), Integer.valueOf(channelCount));
    }

    public static Pair<Integer, Integer> A03(byte[] bArr) throws C7670A0 {
        return A02(new C8144I3(bArr), false);
    }

    public static void A06(C8144I3 c8144i3, int i3, int i4) {
        c8144i3.A08(1);
        if (c8144i3.A0F()) {
            c8144i3.A08(14);
        }
        boolean dependsOnCoreDecoder = c8144i3.A0F();
        if (i4 != 0) {
            if (i3 == 6 || i3 == 20) {
                c8144i3.A08(3);
            }
            if (dependsOnCoreDecoder) {
                if (i3 == 22) {
                    c8144i3.A08(16);
                }
                if (A01[1].charAt(24) != 'Z') {
                    throw new RuntimeException();
                }
                A01[3] = "4px";
                if (i3 == 17 || i3 == 19 || i3 == 20 || i3 == 23) {
                    c8144i3.A08(3);
                }
                c8144i3.A08(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static byte[] A07(int i3, int i4, int i5) {
        return new byte[]{(byte) (((i3 << 3) & 248) | ((i4 >> 1) & 7)), (byte) (((i4 << 7) & 128) | ((i5 << 3) & 120))};
    }

    public static byte[] A08(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = new byte[A02.length + i4];
        byte[] bArr3 = A02;
        byte[] nalUnit = A02;
        System.arraycopy(bArr3, 0, bArr2, 0, nalUnit.length);
        byte[] nalUnit2 = A02;
        System.arraycopy(bArr, i3, bArr2, nalUnit2.length, i4);
        return bArr2;
    }
}
