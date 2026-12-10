package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5A */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C73865A extends AbstractC7867DD {
    public static byte[] A0C;
    public static String[] A0D = {"uPRtooN1mrpPWtcIlb5668ZKfYVdzjkj", "9X5O0mohLhXJ7t6NoPERFE8nyauk6CB9", "qU5XOqtgL8wvA16vKF1DqOjKAu5DqneE", "7EXG0IPVOCl5nW4ISobsZsOVcrd8XJic", "1cIPLbJRIWAOgz82BPbrtaaCtdud6uIX", "LoaGbC7dgNNPM6H7LjLEtBOJkffBiTAV", "ATKN7VvE5cyZJ8kViDaz3Q8PQ8A", "az4oatOqZKbyVNpIoLDpKLWjQ80V1Ke9"};
    public static final int[] A0E;
    public static final int[] A0F;
    public static final int[] A0G;
    public static final int[] A0H;
    public static final int[] A0I;
    public static final int[] A0J;
    public static final int[] A0K;
    public byte A00;
    public byte A01;
    public int A02;
    public int A03;
    public List<C8011Fs> A05;
    public List<C8011Fs> A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final C8145I4 A0A = new C8145I4();
    public final ArrayList<C8018Fz> A0B = new ArrayList<>();
    public C8018Fz A04 = new C8018Fz(0, 4);

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 16);
            String[] strArr = A0D;
            if (strArr[1].charAt(18) == strArr[7].charAt(18)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[1] = "0WoUWtBUrhBdvujHrk0pBh1b44b9fFkR";
            strArr2[7] = "LpwXMND3FqjgYESdE0TPh3qwS83waWDS";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0C = new byte[]{-47, -32, -32, -36, -39, -45, -47, -28, -39, -33, -34, -97, -24, -99, -35, -32, -92, -99, -45, -43, -47, -99, -90, -96, -88};
    }

    static {
        A07();
        A0G = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
        A0F = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
        A0K = new int[]{-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
        A0E = new int[]{32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 97, 98, 99, 100, 101, 102, InterfaceC13347c3.d.b.f99513d, 104, 105, 106, 107, 108, InterfaceC13347c3.d.b.f99516g, InterfaceC13347c3.d.b.f99517h, InterfaceC13347c3.d.b.f99518i, InterfaceC13347c3.d.b.f99519j, 113, IronSourceConstants.FIRST_INSTANCE_RESULT, BuildConfig.API_LEVEL, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
        A0H = new int[]{174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
        A0I = new int[]{193, InterfaceC13347c3.c.b.f99503b, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, 199, 200, InterfaceC13347c3.c.b.f99504c, InterfaceC13347c3.c.b.f99505d, 235, InterfaceC13347c3.c.b.f99508g, 207, 239, 212, 217, 249, 219, 171, 187};
        A0J = new int[]{195, 227, InterfaceC13347c3.c.b.f99507f, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    }

    public C73865A(String str, int i3) {
        this.A08 = A04(0, 25, 96).equals(str) ? 2 : 3;
        switch (i3) {
            case 3:
            case 4:
                this.A09 = 2;
                break;
            default:
                this.A09 = 1;
                break;
        }
        A0B(0);
        A06();
    }

    public static char A00(byte b3) {
        int index = A0E[(b3 & Ascii.DEL) - 32];
        return (char) index;
    }

    public static char A01(byte b3) {
        int index = A0I[b3 & Ascii.f52492US];
        return (char) index;
    }

    public static char A02(byte b3) {
        int index = A0J[b3 & Ascii.f52492US];
        return (char) index;
    }

    public static char A03(byte b3) {
        int index = A0H[b3 & Ascii.f52489SI];
        return (char) index;
    }

    private List<C8011Fs> A05() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < this.A0B.size(); i3++) {
            C8011Fs c8011FsA05 = this.A0B.get(i3).A05();
            if (c8011FsA05 != null) {
                arrayList.add(c8011FsA05);
            }
        }
        return arrayList;
    }

    private void A06() {
        this.A04.A09(this.A02);
        this.A0B.clear();
        this.A0B.add(this.A04);
    }

    private void A08(byte b3) {
        this.A04.A08(' ');
        int style = (b3 >> 1) & 7;
        this.A04.A0E(style, (b3 & 1) == 1);
    }

    private void A09(byte b3) {
        switch (b3) {
            case 32:
                A0B(2);
                return;
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 40:
            default:
                if (this.A02 == 0) {
                    return;
                }
                switch (b3) {
                    case 33:
                        this.A04.A06();
                        return;
                    case 36:
                    default:
                        return;
                    case 44:
                        this.A05 = null;
                        int i3 = this.A02;
                        String[] strArr = A0D;
                        if (strArr[3].charAt(22) != strArr[5].charAt(22)) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0D;
                        strArr2[1] = "IxV2WZghQ5T6kwEibQ02uWW7iDs4uQOS";
                        strArr2[7] = "gVEIHyW2z7iU6qQnAfFVCGXDV5ZJtx1l";
                        if (i3 != 1 && this.A02 != 3) {
                            return;
                        }
                        A06();
                        return;
                    case 45:
                        if (this.A02 != 1 || this.A04.A0F()) {
                            return;
                        }
                        this.A04.A07();
                        return;
                    case 46:
                        A06();
                        return;
                    case 47:
                        this.A05 = A05();
                        A06();
                        return;
                }
            case 37:
                A0B(1);
                A0C(2);
                return;
            case C24020c9.f164484K /* 38 */:
                A0B(1);
                A0C(3);
                return;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                A0B(1);
                A0C(4);
                return;
            case 41:
                A0B(3);
                return;
        }
    }

    private void A0A(byte b3, byte b4) {
        int i3 = A0G[b3 & 7];
        int row = b4 & 32;
        int row2 = row != 0 ? 1 : 0;
        if (row2 != 0) {
            i3++;
        }
        int iA04 = this.A04.A04();
        String[] strArr = A0D;
        String str = strArr[0];
        String str2 = strArr[4];
        int iCharAt = str.charAt(27);
        int row3 = str2.charAt(27);
        if (iCharAt == row3) {
            String[] strArr2 = A0D;
            strArr2[3] = "H7JbpxrghbTwVbej4vMcLROuhZC8DeWr";
            strArr2[5] = "f6rT0LLTXL2YnQKUw42rJTOPcer4RkWK";
            if (i3 != iA04) {
                int i4 = this.A02;
                String[] strArr3 = A0D;
                String str3 = strArr3[3];
                String str4 = strArr3[5];
                int iCharAt2 = str3.charAt(22);
                int row4 = str4.charAt(22);
                if (iCharAt2 == row4) {
                    A0D[2] = "rCP7fK2t8T6BPFgVAgjNGO2T1MmN1wLB";
                    if (i4 != 1 && !this.A04.A0F()) {
                        this.A04 = new C8018Fz(this.A02, this.A03);
                        this.A0B.add(this.A04);
                    }
                    this.A04.A0C(i3);
                }
            }
            boolean isCursor = (b4 & Ascii.DLE) == 16;
            int row5 = b4 & 1;
            boolean z2 = row5 == 1;
            int row6 = b4 >> 1;
            int i5 = row6 & 7;
            C8018Fz c8018Fz = this.A04;
            int row7 = isCursor ? 8 : i5;
            c8018Fz.A0E(row7, z2);
            if (isCursor) {
                C8018Fz c8018Fz2 = this.A04;
                int row8 = A0F[i5];
                c8018Fz2.A0B(row8);
                return;
            }
            return;
        }
        throw new RuntimeException();
    }

    private void A0B(int i3) {
        if (this.A02 == i3) {
            return;
        }
        int i4 = this.A02;
        this.A02 = i3;
        A06();
        if (i4 == 3 || i3 == 1 || i3 == 0) {
            this.A05 = null;
        }
    }

    private void A0C(int i3) {
        this.A03 = i3;
        this.A04.A0A(i3);
    }

    public static boolean A0D(byte b3) {
        return (b3 & 240) == 16;
    }

    private boolean A0E(byte b3, byte b4) {
        boolean zA0D = A0D(b3);
        if (zA0D) {
            boolean isRepeatableControl = this.A07;
            if (isRepeatableControl && this.A00 == b3 && this.A01 == b4) {
                this.A07 = false;
                return true;
            }
            this.A07 = true;
            this.A00 = b3;
            this.A01 = b4;
        }
        boolean isRepeatableControl2 = A0F(b3, b4);
        if (isRepeatableControl2) {
            A08(b4);
        } else {
            boolean isRepeatableControl3 = A0H(b3, b4);
            if (isRepeatableControl3) {
                A0A(b3, b4);
            } else {
                boolean isRepeatableControl4 = A0I(b3, b4);
                if (isRepeatableControl4) {
                    this.A04.A0D(b4 - 32);
                } else {
                    boolean isRepeatableControl5 = A0G(b3, b4);
                    if (isRepeatableControl5) {
                        A09(b4);
                    }
                }
            }
        }
        return zA0D;
    }

    public static boolean A0F(byte b3, byte b4) {
        return (b3 & 247) == 17 && (b4 & 240) == 32;
    }

    public static boolean A0G(byte b3, byte b4) {
        return (b3 & 247) == 20 && (b4 & 240) == 32;
    }

    public static boolean A0H(byte b3, byte b4) {
        return (b3 & 240) == 16 && (b4 & 192) == 64;
    }

    public static boolean A0I(byte b3, byte b4) {
        return (b3 & 247) == 23 && b4 >= 33 && b4 <= 35;
    }

    public static /* synthetic */ int[] A0J() {
        int[] iArr = A0K;
        String[] strArr = A0D;
        if (strArr[0].charAt(27) != strArr[4].charAt(27)) {
            throw new RuntimeException();
        }
        A0D[2] = "hjViamzirxEPLHidOwU1TOUc6K9qymfc";
        return iArr;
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
        this.A06 = this.A05;
        return new C9085XN(this.A05);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
    /* JADX INFO: renamed from: A0O */
    public final /* bridge */ /* synthetic */ void AEj(C7878DO c7878do) throws C8013Fu {
        super.AEj(c7878do);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
    public final void A0P(C7878DO c7878do) {
        this.A0A.A0b(c7878do.A01.array(), c7878do.A01.limit());
        boolean z2 = false;
        boolean zA0E = false;
        while (this.A0A.A04() >= this.A08) {
            byte ccData2 = this.A08 == 2 ? (byte) -4 : (byte) this.A0A.A0E();
            byte ccData1 = (byte) (this.A0A.A0E() & 127);
            byte bA0E = (byte) (this.A0A.A0E() & 127);
            if ((ccData2 & 6) == 4 && (this.A09 != 1 || (ccData2 & 1) == 0)) {
                if (this.A09 != 2 || (ccData2 & 1) == 1) {
                    if (ccData1 != 0 || bA0E != 0) {
                        z2 = true;
                        if ((ccData1 & 247) == 17 && (bA0E & 240) == 48) {
                            this.A04.A08(A03(bA0E));
                        } else if ((ccData1 & 246) == 18 && (bA0E & 224) == 32) {
                            this.A04.A06();
                            if ((ccData1 & 1) == 0) {
                                this.A04.A08(A01(bA0E));
                            } else {
                                this.A04.A08(A02(bA0E));
                            }
                        } else {
                            int i3 = ccData1 & 224;
                            if (A0D[2].charAt(21) != 'O') {
                                throw new RuntimeException();
                            }
                            A0D[6] = "aD9kIE7wrPx5oNR2SvDx5IuQrQK";
                            if (i3 == 0) {
                                zA0E = A0E(ccData1, bA0E);
                            } else {
                                this.A04.A08(A00(ccData1));
                                if ((bA0E & 224) != 0) {
                                    this.A04.A08(A00(bA0E));
                                }
                            }
                        }
                    }
                }
            }
        }
        if (z2) {
            if (!zA0E) {
                this.A07 = false;
            }
            if (this.A02 == 1 || this.A02 == 3) {
                this.A05 = A05();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD
    public final boolean A0R() {
        return this.A05 != this.A06;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD, com.facebook.ads.redexgen.core.InterfaceC7748BG
    public final void AEy() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD, com.facebook.ads.redexgen.core.InterfaceC9088XQ
    public final /* bridge */ /* synthetic */ void AGb(long j3) {
        super.AGb(j3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7867DD, com.facebook.ads.redexgen.core.InterfaceC7748BG
    public final void flush() {
        super.flush();
        this.A05 = null;
        this.A06 = null;
        A0B(0);
        A0C(4);
        A06();
        this.A07 = false;
        this.A00 = (byte) 0;
        this.A01 = (byte) 0;
    }
}
