package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9156YZ implements InterfaceC7789Bx {
    public static byte[] A0E;
    public static String[] A0F = {"gDm2H1R3m6yZ3T7V59CZPndmLoiqHRQj", "YSWu78fDKIpmvI0F4t4nR2Q3czKooreS", "12WKKiTRAgVXDyndmQKPSMB1OWZuMVMS", "RRcKBVagkGMLXlkVdQcqgvrWfP2Vnh6L", "1", "PIbxLRQ24m9lmu6H9QUm2hoYxLQCtqJ9", "Ogtu3pi4aRA4nU43PccgmX4SJllkopYZ", "F8bPDucd7xmw9lysYZ4"};
    public static final InterfaceC7792C0 A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public InterfaceC7791Bz A04;
    public InterfaceC7801C9 A05;
    public InterfaceC9157Ya A06;
    public Metadata A07;
    public final int A08;
    public final long A09;
    public final C7793C1 A0A;
    public final C7794C2 A0B;
    public final C7795C3 A0C;
    public final C8145I4 A0D;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        if (A0F[4].length() != 1) {
            throw new RuntimeException();
        }
        A0F[4] = "A";
        A0E = new byte[]{71, 96, 104, 97, 96, 86, 82, 65, 80, 91, 86, 87, 19, 71, 92, 92, 19, 94, 82, 93, 74, 19, 81, 74, 71, 86, 64, Ascii.f52484GS, 90, 78, 94, 69, Ascii.f52483FS, 45, 42, 35};
    }

    static {
        A05();
        A0G = new C9158Yb();
        A0J = AbstractC8161IK.A08(A04(32, 4, 48));
        A0H = AbstractC8161IK.A08(A04(0, 4, 122));
        A0I = AbstractC8161IK.A08(A04(28, 4, 120));
    }

    public C9156YZ() {
        this(0);
    }

    public C9156YZ(int i3) {
        this(i3, C16907C.TIME_UNSET);
    }

    public C9156YZ(int i3, long j3) {
        this.A08 = i3;
        this.A09 = j3;
        this.A0D = new C8145I4(10);
        this.A0C = new C7795C3();
        this.A0A = new C7793C1();
        this.A02 = C16907C.TIME_UNSET;
        this.A0B = new C7794C2();
    }

    private int A00(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            interfaceC7790By.AFq();
            if (!interfaceC7790By.AEP(this.A0D.A00, 0, 4, true)) {
                return -1;
            }
            this.A0D.A0Y(0);
            int iA08 = this.A0D.A08();
            int sampleHeaderData = this.A01;
            if (A06(iA08, sampleHeaderData)) {
                int sampleHeaderData2 = C7795C3.A00(iA08);
                if (sampleHeaderData2 != -1) {
                    C7795C3.A04(iA08, this.A0C);
                    if (this.A02 == C16907C.TIME_UNSET) {
                        this.A02 = this.A06.A8W(interfaceC7790By.A86());
                        if (this.A09 != C16907C.TIME_UNSET) {
                            this.A02 += this.A09 - this.A06.A8W(0L);
                        }
                    }
                    int sampleHeaderData3 = this.A0C.A02;
                    this.A00 = sampleHeaderData3;
                }
            }
            interfaceC7790By.AGq(1);
            this.A01 = 0;
            return 0;
        }
        int iAFu = this.A05.AFu(interfaceC7790By, this.A00, true);
        if (iAFu == -1) {
            return -1;
        }
        int bytesAppended = this.A00;
        this.A00 = bytesAppended - iAFu;
        int bytesAppended2 = this.A00;
        if (bytesAppended2 > 0) {
            return 0;
        }
        long j3 = this.A02;
        long j4 = this.A03 * 1000000;
        int bytesAppended3 = this.A0C.A03;
        this.A05.AFw(j3 + (j4 / ((long) bytesAppended3)), 1, this.A0C.A02, 0, null);
        long j5 = this.A03;
        int bytesAppended4 = this.A0C.A04;
        this.A03 = j5 + ((long) bytesAppended4);
        this.A00 = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r4 == r3) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(C8145I4 c8145i4, int i3) {
        if (c8145i4.A07() >= i3 + 4) {
            c8145i4.A0Y(i3);
            int iA08 = c8145i4.A08();
            int headerData = A0J;
            if (iA08 != headerData) {
                int i4 = A0H;
                if (A0F[4].length() != 1) {
                    throw new RuntimeException();
                }
                String[] strArr = A0F;
                strArr[0] = "4CmTESmhzVSPcPiVjQG1aJL4QuOhOvuP";
                strArr[3] = "QBRZbVrwma52PJOV3OuwYxyYzHl6wY0l";
            }
            return iA08;
        }
        if (c8145i4.A07() >= 40) {
            c8145i4.A0Y(36);
            if (c8145i4.A08() == A0I) {
                return A0I;
            }
            return 0;
        }
        return 0;
    }

    private C7933Ea A02(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        interfaceC7790By.AEO(this.A0D.A00, 0, 4);
        this.A0D.A0Y(0);
        C7795C3.A04(this.A0D.A08(), this.A0C);
        return new C7933Ea(interfaceC7790By.A7g(), interfaceC7790By.A86(), this.A0C);
    }

    private InterfaceC9157Ya A03(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        C8145I4 c8145i4 = new C8145I4(this.A0C.A02);
        interfaceC7790By.AEO(c8145i4.A00, 0, this.A0C.A02);
        int i3 = 21;
        if ((this.A0C.A05 & 1) != 0) {
            if (this.A0C.A01 != 1) {
                i3 = 36;
            }
        } else if (this.A0C.A01 == 1) {
            i3 = 13;
        }
        int xingBase = A01(c8145i4, i3);
        if (xingBase == A0J || xingBase == A0H) {
            C7931EY c7931eyA01 = C7931EY.A01(interfaceC7790By.A7g(), interfaceC7790By.A86(), this.A0C, c8145i4);
            if (c7931eyA01 != null && !this.A0A.A03()) {
                interfaceC7790By.AFq();
                interfaceC7790By.A3s(i3 + 141);
                C8145I4 frame = this.A0D;
                interfaceC7790By.AEO(frame.A00, 0, 3);
                C8145I4 frame2 = this.A0D;
                frame2.A0Y(0);
                C7793C1 c7793c1 = this.A0A;
                C8145I4 frame3 = this.A0D;
                c7793c1.A04(frame3.A0G());
            }
            interfaceC7790By.AGq(this.A0C.A02);
            if (c7931eyA01 != null && !c7931eyA01.A9h() && xingBase == A0H) {
                return A02(interfaceC7790By);
            }
            return c7931eyA01;
        }
        if (xingBase == A0I) {
            C7932EZ c7932ezA00 = C7932EZ.A00(interfaceC7790By.A7g(), interfaceC7790By.A86(), this.A0C, c8145i4);
            interfaceC7790By.AGq(this.A0C.A02);
            return c7932ezA00;
        }
        interfaceC7790By.AFq();
        return null;
    }

    public static boolean A06(int i3, long j3) {
        return ((long) ((-128000) & i3)) == ((-128000) & j3);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0083 A[EDGE_INSN: B:69:0x0083->B:32:0x0083 BREAK  A[LOOP:0: B:25:0x0061->B:70:0x0061], SYNTHETIC] */
    private boolean A07(InterfaceC7790By interfaceC7790By, boolean z2) throws InterruptedException, IOException {
        int iA08;
        int candidateSynchronizedHeaderData;
        int frameSize = 0;
        int i3 = 0;
        int searchedBytes = 0;
        int headerData = 0;
        int searchLimitBytes = z2 ? Http2.INITIAL_MAX_FRAME_SIZE : 131072;
        interfaceC7790By.AFq();
        if (interfaceC7790By.A86() == 0) {
            int validFrameCount = this.A08;
            int validFrameCount2 = (validFrameCount & 2) != 0 ? 1 : 0;
            this.A07 = this.A0B.A00(interfaceC7790By, validFrameCount2 != 0 ? C7793C1.A04 : null);
            Metadata metadata = this.A07;
            if (A0F[5].charAt(2) != 98) {
                throw new RuntimeException();
            }
            A0F[5] = "PEb5SRCKki47SruBSb47nBh27Jlp7yXw";
            if (metadata != null) {
                this.A0A.A05(this.A07);
            }
            searchedBytes = (int) interfaceC7790By.A81();
            if (!z2) {
                interfaceC7790By.AGq(searchedBytes);
            }
        }
        while (true) {
            boolean zAEP = interfaceC7790By.AEP(this.A0D.A00, 0, 4, frameSize > 0);
            if (A0F[7].length() != 10) {
                A0F[4] = "3";
                if (!zAEP) {
                    break;
                }
                this.A0D.A0Y(0);
                iA08 = this.A0D.A08();
                if ((i3 == 0 && !A06(iA08, i3)) || (candidateSynchronizedHeaderData = C7795C3.A00(iA08)) == -1) {
                    int candidateSynchronizedHeaderData2 = headerData + 1;
                    if (headerData == searchLimitBytes) {
                        if (z2) {
                            return false;
                        }
                        throw new C7670A0(A04(4, 24, 71));
                    }
                    frameSize = 0;
                    i3 = 0;
                    if (z2) {
                        interfaceC7790By.AFq();
                        int validFrameCount3 = searchedBytes + candidateSynchronizedHeaderData2;
                        interfaceC7790By.A3s(validFrameCount3);
                    } else {
                        interfaceC7790By.AGq(1);
                    }
                    headerData = candidateSynchronizedHeaderData2;
                } else {
                    frameSize++;
                    if (frameSize == 1) {
                        C7795C3.A04(iA08, this.A0C);
                        i3 = iA08;
                    } else if (frameSize == 4) {
                        break;
                    }
                    int validFrameCount4 = candidateSynchronizedHeaderData - 4;
                    interfaceC7790By.A3s(validFrameCount4);
                }
            } else {
                if (!zAEP) {
                    break;
                }
                this.A0D.A0Y(0);
                iA08 = this.A0D.A08();
                if (i3 == 0) {
                    frameSize++;
                    if (frameSize == 1) {
                        C7795C3.A04(iA08, this.A0C);
                        i3 = iA08;
                    } else if (frameSize == 4) {
                        break;
                        break;
                    }
                    int validFrameCount5 = candidateSynchronizedHeaderData - 4;
                    interfaceC7790By.A3s(validFrameCount5);
                } else {
                    frameSize++;
                    if (frameSize == 1) {
                        C7795C3.A04(iA08, this.A0C);
                        i3 = iA08;
                    } else if (frameSize == 4) {
                        break;
                        break;
                    }
                    int validFrameCount6 = candidateSynchronizedHeaderData - 4;
                    interfaceC7790By.A3s(validFrameCount6);
                }
            }
        }
        if (z2) {
            interfaceC7790By.AGq(searchedBytes + headerData);
        } else {
            interfaceC7790By.AFq();
        }
        this.A01 = i3;
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A04 = interfaceC7791Bz;
        this.A05 = this.A04.AHA(0, 1);
        this.A04.A5u();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        if (this.A01 == 0) {
            try {
                A07(interfaceC7790By, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.A06 == null) {
            this.A06 = A03(interfaceC7790By);
            if (this.A06 == null || (!this.A06.A9h() && (this.A08 & 1) != 0)) {
                this.A06 = A02(interfaceC7790By);
            }
            this.A04.AG8(this.A06);
            this.A05.A69(Format.A05(null, this.A0C.A06, null, -1, 4096, this.A0C.A01, this.A0C.A03, -1, this.A0A.A00, this.A0A.A01, null, null, 0, null, (this.A08 & 2) != 0 ? null : this.A07));
        }
        return A00(interfaceC7790By);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        this.A01 = 0;
        this.A02 = C16907C.TIME_UNSET;
        this.A03 = 0L;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        return A07(interfaceC7790By, true);
    }
}
