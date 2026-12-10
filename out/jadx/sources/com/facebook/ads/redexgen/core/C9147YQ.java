package com.facebook.ads.redexgen.core;

import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9147YQ implements InterfaceC7789Bx, InterfaceC7798C6 {
    public static byte[] A0J;
    public static String[] A0K = {"wz4V52vnyaYzOzVosV2ggmqDE2de2aPD", "esit5oX7p0ewzuQ78yIb5IGBQ4Ll7QTy", "tMkVwszYh26uN0N48v", "KJWf5gllWosHtEG14Ww8x97Nig", "fJrikXC0LBawWnAwWRav5JxSrwLR9RG4", "RlENClTr9MFxo5IUenPz66cSFO", "MF3OfsQe3I", "XRSHK8nEMc6B"};
    public static final InterfaceC7792C0 A0L;
    public static final int A0M;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public InterfaceC7791Bz A09;
    public C8145I4 A0A;
    public boolean A0B;
    public C7831Cd[] A0C;
    public long[][] A0D;
    public final int A0E;
    public final C8145I4 A0F;
    public final C8145I4 A0G;
    public final C8145I4 A0H;
    public final ArrayDeque<C9155YY> A0I;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0J, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0J = new byte[]{-18, 33, Ascii.f52483FS, Ascii.SUB, -51, 32, Ascii.SYN, 39, Ascii.DC2, -51, Ascii.f52481EM, Ascii.DC2, 32, 32, -51, 33, Ascii.NAK, Ascii.f52490SO, Ascii.ESC, -51, Ascii.NAK, Ascii.DC2, Ascii.f52490SO, 17, Ascii.DC2, Ascii.f52492US, -51, Ascii.f52481EM, Ascii.DC2, Ascii.ESC, Ascii.DC4, 33, Ascii.NAK, -51, -43, 34, Ascii.ESC, 32, 34, Ascii.f52484GS, Ascii.f52484GS, Ascii.f52483FS, Ascii.f52492US, 33, Ascii.DC2, 17, -42, -37, -5, -2, -86, -86};
    }

    static {
        A07();
        A0L = new C9148YR();
        A0M = AbstractC8161IK.A08(A04(48, 4, 25));
    }

    public C9147YQ() {
        this(0);
    }

    public C9147YQ(int i3) {
        this.A0E = i3;
        this.A0F = new C8145I4(16);
        this.A0I = new ArrayDeque<>();
        this.A0H = new C8145I4(AbstractC8141I0.A03);
        this.A0G = new C8145I4(4);
        this.A06 = -1;
    }

    private int A00(long j3) {
        long sampleAccumulatedBytes = Long.MAX_VALUE;
        int i3 = 1;
        int i4 = -1;
        long j4 = Long.MAX_VALUE;
        long j5 = Long.MAX_VALUE;
        int trackIndex = 1;
        int minAccumulatedBytesTrackIndex = -1;
        for (int i5 = 0; i5 < this.A0C.length; i5++) {
            C7831Cd c7831Cd = this.A0C[i5];
            int i6 = c7831Cd.A00;
            if (i6 != c7831Cd.A03.A01) {
                long j6 = c7831Cd.A03.A06[i6];
                long j7 = this.A0D[i5][i6];
                long j8 = j6 - j3;
                int i7 = (j8 < 0 || j8 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) ? 1 : 0;
                if ((i7 == 0 && i3 != 0) || (i7 == i3 && j8 < sampleAccumulatedBytes)) {
                    i3 = i7;
                    sampleAccumulatedBytes = j8;
                    i4 = i5;
                    j4 = j7;
                }
                if (j7 < j5) {
                    j5 = j7;
                    trackIndex = i7;
                    minAccumulatedBytesTrackIndex = i5;
                }
            }
        }
        if (j5 == Long.MAX_VALUE || trackIndex == 0) {
            return i4;
        }
        if (A0K[0].charAt(24) != 'E') {
            throw new RuntimeException();
        }
        A0K[6] = "tZzV2qNllM";
        if (j4 < 10485760 + j5) {
            return i4;
        }
        return minAccumulatedBytesTrackIndex;
    }

    private int A01(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        int i3;
        long jA86 = interfaceC7790By.A86();
        if (this.A06 == -1) {
            this.A06 = A00(jA86);
            if (this.A06 == -1) {
                return -1;
            }
        }
        C7831Cd c7831Cd = this.A0C[this.A06];
        InterfaceC7801C9 trackOutput = c7831Cd.A01;
        int i4 = c7831Cd.A00;
        long j3 = c7831Cd.A03.A06[i4];
        int sampleSize = c7831Cd.A03.A05[i4];
        long j4 = (j3 - jA86) + ((long) this.A04);
        if (j4 < 0 || j4 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            c7796c4.A00 = j3;
            return 1;
        }
        if (c7831Cd.A02.A02 == 1) {
            j4 += 8;
            sampleSize -= 8;
        }
        interfaceC7790By.AGq((int) j4);
        if (c7831Cd.A02.A01 != 0) {
            byte[] bArr = this.A0G.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            String[] strArr = A0K;
            if (strArr[2].length() != strArr[7].length()) {
                A0K[0] = "vyve0RiE3dygV6rbXBv0klsLEJYuli0L";
                bArr[2] = 0;
                int i5 = c7831Cd.A02.A01;
                int i6 = 4 - c7831Cd.A02.A01;
                while (this.A04 < sampleSize) {
                    if (this.A05 == 0) {
                        interfaceC7790By.readFully(this.A0G.A00, i6, i5);
                        this.A0G.A0Y(0);
                        this.A05 = this.A0G.A0H();
                        this.A0H.A0Y(0);
                        trackOutput.AFv(this.A0H, 4);
                        this.A04 += 4;
                        sampleSize += i6;
                    } else {
                        int iAFu = trackOutput.AFu(interfaceC7790By, this.A05, false);
                        this.A04 += iAFu;
                        this.A05 -= iAFu;
                    }
                }
                i3 = 0;
            } else {
                throw new RuntimeException();
            }
        } else {
            while (true) {
                int i7 = this.A04;
                String[] strArr2 = A0K;
                if (strArr2[1].charAt(20) == strArr2[4].charAt(20)) {
                    A0K[6] = "5r7UGAoy7S";
                    if (i7 >= sampleSize) {
                        break;
                    }
                    int iAFu2 = trackOutput.AFu(interfaceC7790By, sampleSize - this.A04, false);
                    this.A04 += iAFu2;
                    this.A05 -= iAFu2;
                } else {
                    if (i7 >= sampleSize) {
                        break;
                    }
                    int iAFu3 = trackOutput.AFu(interfaceC7790By, sampleSize - this.A04, false);
                    this.A04 += iAFu3;
                    this.A05 -= iAFu3;
                }
            }
            i3 = 0;
        }
        trackOutput.AFw(c7831Cd.A03.A07[i4], c7831Cd.A03.A04[i4], sampleSize, 0, null);
        c7831Cd.A00++;
        this.A06 = -1;
        this.A04 = i3;
        this.A05 = i3;
        return i3;
    }

    public static int A02(C7840Cm c7840Cm, long j3) {
        int iA00 = c7840Cm.A00(j3);
        if (iA00 == -1) {
            return c7840Cm.A01(j3);
        }
        return iA00;
    }

    public static long A03(C7840Cm c7840Cm, long j3, long j4) {
        int iA02 = A02(c7840Cm, j3);
        if (iA02 == -1) {
            return j4;
        }
        return Math.min(c7840Cm.A06[iA02], j4);
    }

    private ArrayList<C7840Cm> A05(C9155YY c9155yy, C7793C1 c7793c1, boolean z2) throws C7670A0 {
        C7837Cj c7837CjA0C;
        ArrayList<C7840Cm> arrayList = new ArrayList<>();
        for (int i3 = 0; i3 < c9155yy.A01.size(); i3++) {
            C9155YY c9155yy2 = c9155yy.A01.get(i3);
            int i4 = ((AbstractC7816CO) c9155yy2).A00;
            if (i4 == AbstractC7816CO.A1L && (c7837CjA0C = AbstractC7821CT.A0C(c9155yy2, c9155yy.A07(AbstractC7816CO.A0n), C16907C.TIME_UNSET, null, z2, this.A0B)) != null) {
                C7840Cm c7840CmA0E = AbstractC7821CT.A0E(c7837CjA0C, c9155yy2.A06(AbstractC7816CO.A0d).A06(AbstractC7816CO.A0h).A06(AbstractC7816CO.A16), c7793c1);
                if (c7840CmA0E.A01 != 0) {
                    arrayList.add(c7840CmA0E);
                }
            }
        }
        return arrayList;
    }

    private void A06() {
        this.A03 = 0;
        this.A00 = 0;
    }

    private void A08(long j3) throws C7670A0 {
        while (true) {
            ArrayDeque<C9155YY> arrayDeque = this.A0I;
            String[] strArr = A0K;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[3] = "94GrU73F5EyrcbNA6j51EfMGM9";
            strArr2[5] = "F9uNEWGJqPBROLdqhW4wSeNvu2";
            if (!arrayDeque.isEmpty() && this.A0I.peek().A00 == j3) {
                C9155YY c9155yyPop = this.A0I.pop();
                if (((AbstractC7816CO) c9155yyPop).A00 == AbstractC7816CO.A0j) {
                    A0A(c9155yyPop);
                    this.A0I.clear();
                    this.A03 = 2;
                } else if (!this.A0I.isEmpty()) {
                    C9155YY containerAtom = this.A0I.peek();
                    containerAtom.A08(c9155yyPop);
                }
            } else {
                if (this.A03 != 2) {
                    A06();
                    return;
                }
                return;
            }
        }
    }

    private void A09(long j3) {
        for (C7831Cd track : this.A0C) {
            C7840Cm c7840Cm = track.A03;
            int iA00 = c7840Cm.A00(j3);
            if (iA00 == -1) {
                iA00 = c7840Cm.A01(j3);
            }
            track.A00 = iA00;
        }
    }

    private void A0A(C9155YY c9155yy) throws C7670A0 {
        ArrayList<C7840Cm> arrayListA05;
        int trackCount = -1;
        long jMax = C16907C.TIME_UNSET;
        ArrayList arrayList = new ArrayList();
        Metadata metadataA0F = null;
        C7793C1 c7793c1 = new C7793C1();
        C9154YX c9154yxA07 = c9155yy.A07(AbstractC7816CO.A1P);
        if (c9154yxA07 != null && (metadataA0F = AbstractC7821CT.A0F(c9154yxA07, this.A0B)) != null) {
            c7793c1.A05(metadataA0F);
        }
        try {
            arrayListA05 = A05(c9155yy, c7793c1, (this.A0E & 1) != 0);
        } catch (C9151YU unused) {
            c7793c1 = new C7793C1();
            arrayListA05 = A05(c9155yy, c7793c1, true);
        }
        int size = arrayListA05.size();
        for (int i3 = 0; i3 < size; i3++) {
            C7840Cm c7840Cm = arrayListA05.get(i3);
            C7837Cj c7837Cj = c7840Cm.A03;
            C7831Cd c7831Cd = new C7831Cd(c7837Cj, c7840Cm, this.A09.AHA(i3, c7837Cj.A03));
            Format formatA0F = c7837Cj.A07.A0F(c7840Cm.A00 + 30);
            if (c7837Cj.A03 == 1) {
                if (c7793c1.A03()) {
                    formatA0F = formatA0F.A0G(c7793c1.A00, c7793c1.A01);
                }
                if (metadataA0F != null) {
                    formatA0F = formatA0F.A0J(metadataA0F);
                }
            }
            c7831Cd.A01.A69(formatA0F);
            jMax = Math.max(jMax, c7837Cj.A04 != C16907C.TIME_UNSET ? c7837Cj.A04 : c7840Cm.A02);
            if (c7837Cj.A03 == 2 && trackCount == -1) {
                trackCount = arrayList.size();
            }
            arrayList.add(c7831Cd);
        }
        this.A02 = trackCount;
        this.A08 = jMax;
        this.A0C = (C7831Cd[]) arrayList.toArray(new C7831Cd[arrayList.size()]);
        this.A0D = A0G(this.A0C);
        this.A09.A5u();
        this.A09.AG8(this);
    }

    public static boolean A0B(int i3) {
        return i3 == AbstractC7816CO.A0j || i3 == AbstractC7816CO.A1L || i3 == AbstractC7816CO.A0d || i3 == AbstractC7816CO.A0h || i3 == AbstractC7816CO.A16 || i3 == AbstractC7816CO.A0N;
    }

    public static boolean A0C(int i3) {
        if (i3 != AbstractC7816CO.A0c && i3 != AbstractC7816CO.A0n && i3 != AbstractC7816CO.A0V && i3 != AbstractC7816CO.A1A && i3 != AbstractC7816CO.A1D && i3 != AbstractC7816CO.A1B && i3 != AbstractC7816CO.A0C && i3 != AbstractC7816CO.A0O && i3 != AbstractC7816CO.A19 && i3 != AbstractC7816CO.A1C && i3 != AbstractC7816CO.A1E && i3 != AbstractC7816CO.A17 && i3 != AbstractC7816CO.A0B) {
            int i4 = AbstractC7816CO.A1J;
            String[] strArr = A0K;
            if (strArr[1].charAt(20) != strArr[4].charAt(20)) {
                throw new RuntimeException();
            }
            A0K[0] = "U3OZ2jnvkswrjx8Ur9vHK1X6EFaJhYJ7";
            if (i3 != i4 && i3 != AbstractC7816CO.A0U && i3 != AbstractC7816CO.A1P) {
                return false;
            }
        }
        return true;
    }

    private boolean A0D(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            if (!interfaceC7790By.AEp(this.A0F.A00, 0, 8, true)) {
                return false;
            }
            this.A00 = 8;
            this.A0F.A0Y(0);
            this.A07 = this.A0F.A0M();
            this.A01 = this.A0F.A08();
        }
        if (this.A07 == 1) {
            interfaceC7790By.readFully(this.A0F.A00, 8, 8);
            int headerBytesRemaining = this.A00;
            this.A00 = headerBytesRemaining + 8;
            this.A07 = this.A0F.A0N();
        } else {
            long endPosition = this.A07;
            if (endPosition == 0) {
                long jA7g = interfaceC7790By.A7g();
                if (jA7g == -1 && !this.A0I.isEmpty()) {
                    jA7g = this.A0I.peek().A00;
                }
                if (jA7g != -1) {
                    long endPosition2 = interfaceC7790By.A86();
                    long j3 = jA7g - endPosition2;
                    int i3 = this.A00;
                    String[] strArr = A0K;
                    if (strArr[1].charAt(20) != strArr[4].charAt(20)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0K;
                    strArr2[1] = "dzRUDibdLgOz76mBe3Hd5q70FZ39yex3";
                    strArr2[4] = "PQflqNZiVauK8bXoCB0g54EgUoVKXKVc";
                    long endPosition3 = i3;
                    this.A07 = j3 + endPosition3;
                }
            }
        }
        if (this.A07 >= this.A00) {
            if (A0B(this.A01)) {
                long jA86 = (interfaceC7790By.A86() + this.A07) - ((long) this.A00);
                this.A0I.push(new C9155YY(this.A01, jA86));
                if (this.A07 == this.A00) {
                    A08(jA86);
                } else {
                    A06();
                }
            } else if (A0C(this.A01)) {
                AbstractC8120Hf.A04(this.A00 == 8);
                AbstractC8120Hf.A04(this.A07 <= 2147483647L);
                this.A0A = new C8145I4((int) this.A07);
                System.arraycopy(this.A0F.A00, 0, this.A0A.A00, 0, 8);
                this.A03 = 1;
            } else {
                this.A0A = null;
                this.A03 = 1;
            }
            return true;
        }
        throw new C7670A0(A04(0, 48, 60));
    }

    private boolean A0E(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        long j3 = this.A07 - ((long) this.A00);
        long jA86 = interfaceC7790By.A86() + j3;
        boolean z2 = false;
        if (this.A0A != null) {
            interfaceC7790By.readFully(this.A0A.A00, this.A00, (int) j3);
            if (this.A01 == AbstractC7816CO.A0U) {
                this.A0B = A0F(this.A0A);
            } else {
                boolean zIsEmpty = this.A0I.isEmpty();
                String[] strArr = A0K;
                if (strArr[1].charAt(20) != strArr[4].charAt(20)) {
                    throw new RuntimeException();
                }
                A0K[6] = "JSMKdVw6fi";
                if (!zIsEmpty) {
                    this.A0I.peek().A09(new C9154YX(this.A01, this.A0A));
                }
            }
        } else if (j3 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            interfaceC7790By.AGq((int) j3);
        } else {
            c7796c4.A00 = interfaceC7790By.A86() + j3;
            z2 = true;
        }
        A08(jA86);
        return z2 && this.A03 != 2;
    }

    public static boolean A0F(C8145I4 c8145i4) {
        int iA08;
        int majorBrand;
        c8145i4.A0Y(8);
        int iA09 = c8145i4.A08();
        int majorBrand2 = A0M;
        if (iA09 == majorBrand2) {
            return true;
        }
        c8145i4.A0Z(4);
        do {
            int iA04 = c8145i4.A04();
            String[] strArr = A0K;
            String str = strArr[3];
            String str2 = strArr[5];
            int length = str.length();
            int majorBrand3 = str2.length();
            if (length != majorBrand3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[2] = "ak31gwjiZ7lchhs8qU";
            strArr2[7] = "SN9Txq6J8sCX";
            if (iA04 > 0) {
                iA08 = c8145i4.A08();
                majorBrand = A0M;
            } else {
                return false;
            }
        } while (iA08 != majorBrand);
        return true;
    }

    public static long[][] A0G(C7831Cd[] c7831CdArr) {
        long[][] jArr = new long[c7831CdArr.length][];
        int[] iArr = new int[c7831CdArr.length];
        long[] jArr2 = new long[c7831CdArr.length];
        boolean[] tracksFinished = new boolean[c7831CdArr.length];
        for (int i3 = 0; i3 < c7831CdArr.length; i3++) {
            jArr[i3] = new long[c7831CdArr[i3].A03.A01];
            jArr2[i3] = c7831CdArr[i3].A03.A07[0];
        }
        long j3 = 0;
        int i4 = 0;
        while (i4 < c7831CdArr.length) {
            long j4 = Long.MAX_VALUE;
            int minTimeTrackIndex = -1;
            for (int i5 = 0; i5 < c7831CdArr.length; i5++) {
                if (!tracksFinished[i5]) {
                    long minTimeUs = jArr2[i5];
                    if (minTimeUs <= j4) {
                        minTimeTrackIndex = i5;
                        j4 = jArr2[i5];
                    }
                }
            }
            int i6 = iArr[minTimeTrackIndex];
            jArr[minTimeTrackIndex][i6] = j3;
            j3 += (long) c7831CdArr[minTimeTrackIndex].A03.A05[i6];
            int i7 = i6 + 1;
            iArr[minTimeTrackIndex] = i7;
            if (i7 < jArr[minTimeTrackIndex].length) {
                jArr2[minTimeTrackIndex] = c7831CdArr[minTimeTrackIndex].A03.A07[i7];
            } else {
                tracksFinished[minTimeTrackIndex] = true;
                i4++;
            }
        }
        return jArr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final long A7F() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final C7797C5 A8H(long j3) {
        long secondTimeUs;
        long jA03;
        int sampleIndex;
        if (this.A0C.length == 0) {
            return new C7797C5(C7799C7.A04);
        }
        long j4 = C16907C.TIME_UNSET;
        long secondOffset = -1;
        int i3 = this.A02;
        if (A0K[6].length() == 10) {
            String[] strArr = A0K;
            strArr[1] = "zNPStOwPeWMWlu6U4cps5UEx93ZdGJzU";
            strArr[4] = "1Oiw5RRZUeL0D5PfWcAG5DXe0fbn2IOb";
            if (i3 != -1) {
                C7840Cm c7840Cm = this.A0C[this.A02].A03;
                int iA02 = A02(c7840Cm, j3);
                if (iA02 == -1) {
                    return new C7797C5(C7799C7.A04);
                }
                secondTimeUs = c7840Cm.A07[iA02];
                jA03 = c7840Cm.A06[iA02];
                if (secondTimeUs < j3 && iA02 < c7840Cm.A01 - 1 && (sampleIndex = c7840Cm.A01(j3)) != -1 && sampleIndex != iA02) {
                    j4 = c7840Cm.A07[sampleIndex];
                    secondOffset = c7840Cm.A06[sampleIndex];
                }
            } else {
                secondTimeUs = j3;
                jA03 = Long.MAX_VALUE;
            }
            for (int i4 = 0; i4 < this.A0C.length; i4++) {
                int i5 = this.A02;
                if (A0K[6].length() == 10) {
                    A0K[0] = "CBUdIpY9GLFYfu7LhTfnmGuFEDhohH6D";
                    if (i4 != i5) {
                        C7840Cm c7840Cm2 = this.A0C[i4].A03;
                        jA03 = A03(c7840Cm2, secondTimeUs, jA03);
                        if (j4 != C16907C.TIME_UNSET) {
                            secondOffset = A03(c7840Cm2, j4, secondOffset);
                        }
                    }
                }
            }
            C7799C7 c7799c7 = new C7799C7(secondTimeUs, jA03);
            if (j4 == C16907C.TIME_UNSET) {
                return new C7797C5(c7799c7);
            }
            return new C7797C5(c7799c7, new C7799C7(j4, secondOffset));
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A09 = interfaceC7791Bz;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final boolean A9h() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        while (true) {
            switch (this.A03) {
                case 0:
                    if (!A0D(interfaceC7790By)) {
                        return -1;
                    }
                    break;
                    break;
                case 1:
                    if (A0E(interfaceC7790By, c7796c4)) {
                        String[] strArr = A0K;
                        if (strArr[2].length() == strArr[7].length()) {
                            throw new RuntimeException();
                        }
                        A0K[6] = "Qacs7AJWJq";
                        return 1;
                    }
                    break;
                case 2:
                    return A01(interfaceC7790By, c7796c4);
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        this.A0I.clear();
        this.A00 = 0;
        this.A06 = -1;
        this.A04 = 0;
        this.A05 = 0;
        if (j3 == 0) {
            A06();
        } else {
            if (this.A0C == null) {
                return;
            }
            A09(j4);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        return AbstractC7835Ch.A04(interfaceC7790By);
    }
}
