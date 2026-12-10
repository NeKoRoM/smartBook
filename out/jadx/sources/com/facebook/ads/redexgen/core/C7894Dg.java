package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Handler;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dg */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7894Dg implements InterfaceC9092XU, InterfaceC7791Bz, InterfaceC8090HB<C9096XY>, InterfaceC8093HE, InterfaceC7974FF {
    public static byte[] A0c;
    public static String[] A0d = {"peLU6GbomQp3KTDTEO6fFbGDd5YKfbx5", "7mT0mr2NYOE5sZhPJJhz2OZpyXxRGG9d", "UXLPIbz1b38T7IFge1hDzhsuoxMK7yBR", "gCShhPyLIj5hpfUfS", "XuIiTKqZqLFDSY9gTXO0Gx3LpXWUQlMf", "5IJgqt6", "EtcMKAz9SJVscvNDduv2RLMG0vWKtUvv", "0mgYyHLWy1r45Lytf"};
    public int A00;
    public int A01;
    public int A02;
    public long A04;
    public InterfaceC7798C6 A07;
    public InterfaceC9093XV A08;
    public TrackGroupArray A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean[] A0L;
    public boolean[] A0M;
    public boolean[] A0N;
    public final int A0O;
    public final long A0P;
    public final Uri A0Q;
    public final C7948Ep A0S;
    public final InterfaceC7949Eq A0T;
    public final C7965F6 A0U;
    public final InterfaceC8070Gr A0V;
    public final InterfaceC8078Gz A0W;
    public final String A0b;
    public final C9057Wv A0X = new C9057Wv(A07(0, 27, 38));
    public final C8126Hl A0Y = new C8126Hl();
    public final Runnable A0Z = new RunnableC7946En(this);
    public final Runnable A0a = new RunnableC7947Eo(this);
    public final Handler A0R = new Handler();
    public int[] A0J = new int[0];
    public C9091XT[] A0K = new C9091XT[0];
    public long A06 = C16907C.TIME_UNSET;
    public long A05 = -1;
    public long A03 = C16907C.TIME_UNSET;

    public static String A07(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0c, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A0c = new byte[]{Ascii.f52488RS, 61, 51, 54, 55, 32, 104, Ascii.ETB, 42, 38, 32, 51, 49, 38, 61, 32, Ascii.f52492US, 55, 54, 59, 51, 2, 55, 32, 59, 61, 54};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long AGC(InterfaceC8064Gl[] interfaceC8064GlArr, boolean[] zArr, InterfaceC7975FG[] interfaceC7975FGArr, boolean[] zArr2, long j3) {
        int i3;
        AbstractC8120Hf.A04(this.A0F);
        int i4 = this.A01;
        int i5 = 0;
        while (true) {
            i3 = 0;
            if (i5 >= interfaceC8064GlArr.length) {
                break;
            }
            if (interfaceC7975FGArr[i5] != null && (interfaceC8064GlArr[i5] == null || !zArr[i5])) {
                int i6 = ((C9095XX) interfaceC7975FGArr[i5]).A00;
                AbstractC8120Hf.A04(this.A0L[i6]);
                this.A01--;
                this.A0L[i6] = false;
                interfaceC7975FGArr[i5] = null;
            }
            i5++;
        }
        boolean z2 = !this.A0I ? j3 == 0 : i4 != 0;
        for (int i7 = 0; i7 < interfaceC8064GlArr.length; i7++) {
            if (interfaceC7975FGArr[i7] == null && interfaceC8064GlArr[i7] != null) {
                InterfaceC8064Gl interfaceC8064Gl = interfaceC8064GlArr[i7];
                AbstractC8120Hf.A04(interfaceC8064Gl.length() == 1);
                AbstractC8120Hf.A04(interfaceC8064Gl.A7a(0) == 0);
                int iA00 = this.A09.A00(interfaceC8064Gl.A8Y());
                AbstractC8120Hf.A04(!this.A0L[iA00]);
                this.A01++;
                this.A0L[iA00] = true;
                interfaceC7975FGArr[i7] = new C9095XX(this, iA00);
                zArr2[i7] = true;
                if (!z2) {
                    C9091XT c9091xt = this.A0K[iA00];
                    c9091xt.A0J();
                    z2 = c9091xt.A0D(j3, true, true) == -1 && c9091xt.A0B() != 0;
                }
            }
        }
        if (this.A01 == 0) {
            this.A0E = false;
            this.A0D = false;
            if (this.A0X.A08()) {
                C9091XT[] c9091xtArr = this.A0K;
                int length = c9091xtArr.length;
                while (i3 < length) {
                    c9091xtArr[i3].A0H();
                    i3++;
                }
                this.A0X.A05();
            } else {
                C9091XT[] c9091xtArr2 = this.A0K;
                int length2 = c9091xtArr2.length;
                while (i3 < length2) {
                    c9091xtArr2[i3].A0I();
                    i3++;
                }
            }
        } else if (z2) {
            j3 = AGB(j3);
            for (int i8 = 0; i8 < interfaceC7975FGArr.length; i8++) {
                if (interfaceC7975FGArr[i8] != null) {
                    zArr2[i8] = true;
                }
            }
        }
        this.A0I = true;
        return j3;
    }

    static {
        A0B();
    }

    public C7894Dg(Uri uri, InterfaceC8078Gz interfaceC8078Gz, InterfaceC7789Bx[] interfaceC7789BxArr, int i3, C7965F6 c7965f6, InterfaceC7949Eq interfaceC7949Eq, InterfaceC8070Gr interfaceC8070Gr, String str, int i4) {
        this.A0Q = uri;
        this.A0W = interfaceC8078Gz;
        this.A0O = i3;
        this.A0U = c7965f6;
        this.A0T = interfaceC7949Eq;
        this.A0V = interfaceC8070Gr;
        this.A0b = str;
        this.A0P = i4;
        this.A0S = new C7948Ep(interfaceC7789BxArr, this);
        this.A00 = i3 == -1 ? 3 : i3;
        c7965f6.A03();
    }

    private int A00() {
        int i3 = 0;
        for (C9091XT c9091xt : this.A0K) {
            int extractedSamplesCount = c9091xt.A0C();
            i3 += extractedSamplesCount;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8090HB
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final int ACT(C9096XY c9096xy, long j3, long j4, IOException iOException) {
        boolean isErrorFatal = A0N(iOException);
        this.A0U.A0H(c9096xy.A03, 1, -1, null, 0, null, c9096xy.A02, this.A03, j3, j4, c9096xy.A00, iOException, isErrorFatal);
        A0E(c9096xy);
        if (isErrorFatal) {
            return 3;
        }
        int iA00 = A00();
        boolean madeProgress = iA00 > this.A02;
        if (A0L(c9096xy, iA00)) {
            return madeProgress ? 1 : 0;
        }
        return 2;
    }

    private long A02() {
        long jMax = Long.MIN_VALUE;
        for (C9091XT c9091xt : this.A0K) {
            long largestQueuedTimestampUs = c9091xt.A0F();
            jMax = Math.max(jMax, largestQueuedTimestampUs);
        }
        return jMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        if (this.A0G) {
            return;
        }
        boolean z2 = this.A0F;
        if (A0d[5].length() != 14) {
            A0d[1] = "ZlqthdC5a5V1gMLl5Bq31xGEZ23V1gO9";
            if (z2 || this.A07 == null || !this.A0H) {
                return;
            }
            for (C9091XT c9091xt : this.A0K) {
                if (c9091xt.A0G() == null) {
                    return;
                }
            }
            this.A0Y.A01();
            int length = this.A0K.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            this.A0N = new boolean[length];
            this.A0L = new boolean[length];
            this.A0M = new boolean[length];
            this.A03 = this.A07.A7F();
            int i3 = 0;
            while (true) {
                boolean z3 = true;
                if (i3 < length) {
                    Format formatA0G = this.A0K[i3].A0G();
                    trackGroupArr[i3] = new TrackGroup(formatA0G);
                    String str = formatA0G.A0O;
                    if (!AbstractC8138Hx.A0B(str)) {
                        boolean zA09 = AbstractC8138Hx.A09(str);
                        String[] strArr = A0d;
                        String str2 = strArr[2];
                        String str3 = strArr[0];
                        int iCharAt = str2.charAt(13);
                        int trackCount = str3.charAt(13);
                        if (iCharAt != trackCount) {
                            A0d[5] = "wjlt";
                            if (!zA09) {
                                z3 = false;
                            }
                        }
                    }
                    this.A0N[i3] = z3;
                    this.A0A |= z3;
                    i3++;
                } else {
                    this.A09 = new TrackGroupArray(trackGroupArr);
                    if (this.A0O == -1 && this.A05 == -1 && this.A07.A7F() == C16907C.TIME_UNSET) {
                        if (A0d[1].charAt(24) != 'Q') {
                            String[] strArr2 = A0d;
                            strArr2[7] = "bvBqSLHYyRK7T41Ph";
                            strArr2[3] = "q1iL5o2Amc4Ds9Lvm";
                            this.A00 = 6;
                        } else {
                            A0d[5] = "4JTtgCqRPlniUROX";
                            this.A00 = 6;
                        }
                    }
                    this.A0F = true;
                    this.A0T.ADc(this.A03, this.A07.A9h());
                    this.A08.ADC(this);
                    return;
                }
            }
        }
        throw new RuntimeException();
    }

    private void A0A() {
        C9096XY c9096xy = new C9096XY(this, this.A0Q, this.A0W, this.A0S, this.A0Y);
        if (this.A0F) {
            AbstractC8120Hf.A04(A0I());
            if (this.A03 != C16907C.TIME_UNSET) {
                long j3 = this.A06;
                long j4 = this.A03;
                if (A0d[5].length() == 14) {
                    throw new RuntimeException();
                }
                String[] strArr = A0d;
                strArr[4] = "EEVowzvPGAuoS8G3kXEqEFrH8fWZZ317";
                strArr[6] = "VR26HTJrPSZGT1wLH8eUhUMOdoWDO7dv";
                if (j3 >= j4) {
                    this.A0B = true;
                    this.A06 = C16907C.TIME_UNSET;
                    return;
                }
            }
            c9096xy.A04(this.A07.A8H(this.A06).A00.A00, this.A06);
            this.A06 = C16907C.TIME_UNSET;
        }
        this.A02 = A00();
        this.A0U.A0E(c9096xy.A03, 1, -1, null, 0, null, c9096xy.A02, this.A03, this.A0X.A04(c9096xy, this, this.A00));
    }

    private void A0C(int i3) {
        if (!this.A0M[i3]) {
            Format formatA01 = this.A09.A01(i3).A01(0);
            this.A0U.A06(AbstractC8138Hx.A01(formatA01.A0O), formatA01, 0, null, this.A04);
            this.A0M[i3] = true;
        }
    }

    private void A0D(int i3) {
        if (!this.A0E || !this.A0N[i3] || this.A0K[i3].A0M()) {
            return;
        }
        this.A06 = 0L;
        this.A0E = false;
        this.A0D = true;
        this.A04 = 0L;
        this.A02 = 0;
        for (C9091XT c9091xt : this.A0K) {
            c9091xt.A0I();
        }
        this.A08.ABd(this);
    }

    private void A0E(C9096XY c9096xy) {
        if (this.A05 != -1) {
            return;
        }
        this.A05 = c9096xy.A01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8090HB
    /* JADX INFO: renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final void ACS(C9096XY c9096xy, long j3, long j4) {
        long j5;
        if (this.A03 == C16907C.TIME_UNSET) {
            long jA02 = A02();
            if (jA02 == Long.MIN_VALUE) {
                j5 = 0;
            } else {
                j5 = 10000 + jA02;
            }
            this.A03 = j5;
            this.A0T.ADc(this.A03, this.A07.A9h());
        }
        this.A0U.A0G(c9096xy.A03, 1, -1, null, 0, null, c9096xy.A02, this.A03, j3, j4, c9096xy.A00);
        A0E(c9096xy);
        this.A0B = true;
        this.A08.ABd(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8090HB
    /* JADX INFO: renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final void ACQ(C9096XY c9096xy, long j3, long j4, boolean z2) {
        this.A0U.A0F(c9096xy.A03, 1, -1, null, 0, null, c9096xy.A02, this.A03, j3, j4, c9096xy.A00);
        if (!z2) {
            A0E(c9096xy);
            for (C9091XT c9091xt : this.A0K) {
                c9091xt.A0I();
            }
            if (this.A01 > 0) {
                this.A08.ABd(this);
            }
        }
    }

    private boolean A0I() {
        return this.A06 != C16907C.TIME_UNSET;
    }

    private boolean A0J() {
        return this.A0D || A0I();
    }

    private boolean A0K(long j3) {
        int length = this.A0K.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                return true;
            }
            C9091XT c9091xt = this.A0K[i3];
            c9091xt.A0J();
            int i4 = c9091xt.A0D(j3, true, false);
            if (!(i4 != -1) && (this.A0N[i3] || !this.A0A)) {
                return false;
            }
            i3++;
        }
    }

    private boolean A0L(C9096XY c9096xy, int i3) {
        if (this.A05 != -1 || (this.A07 != null && this.A07.A7F() != C16907C.TIME_UNSET)) {
            this.A02 = i3;
            if (A0d[5].length() != 14) {
                A0d[1] = "skDgVB0Ht0zuzgTIxTUQ6nUZxrKrp9x6";
                return true;
            }
        } else {
            if (this.A0F && !A0J()) {
                this.A0E = true;
                return false;
            }
            this.A0D = this.A0F;
            this.A04 = 0L;
            this.A02 = 0;
            for (C9091XT c9091xt : this.A0K) {
                c9091xt.A0I();
                String[] strArr = A0d;
                if (strArr[4].charAt(26) == strArr[6].charAt(26)) {
                    String[] strArr2 = A0d;
                    strArr2[7] = "KZ8GDv2dcd7yDyxHm";
                    strArr2[3] = "atXiisDnWt347KW7D";
                }
            }
            c9096xy.A04(0L, 0L);
            return true;
        }
        throw new RuntimeException();
    }

    public static boolean A0N(IOException iOException) {
        return iOException instanceof C9089XR;
    }

    public final int A0O(int i3, long j3) {
        int skipCount;
        if (A0J()) {
            return 0;
        }
        C9091XT c9091xt = this.A0K[i3];
        if (this.A0B && j3 > c9091xt.A0F()) {
            skipCount = c9091xt.A0A();
        } else {
            skipCount = c9091xt.A0D(j3, true, true);
            if (skipCount == -1) {
                skipCount = 0;
            }
        }
        if (skipCount > 0) {
            A0C(i3);
        } else {
            A0D(i3);
        }
        return skipCount;
    }

    public final int A0P(int i3, C76649u c76649u, C9179Yw c9179Yw, boolean z2) {
        if (A0J()) {
            return -3;
        }
        C9091XT c9091xt = this.A0K[i3];
        String[] strArr = A0d;
        if (strArr[4].charAt(26) != strArr[6].charAt(26)) {
            throw new RuntimeException();
        }
        A0d[1] = "CFUr7kPjUmptptxTmpAlPyDYAkhTIB3I";
        int iA0E = c9091xt.A0E(c76649u, c9179Yw, z2, this.A0B, this.A04);
        if (iA0E == -4) {
            A0C(i3);
        } else if (iA0E == -3) {
            A0D(i3);
        }
        return iA0E;
    }

    public final void A0Q() throws IOException {
        this.A0X.A06(this.A00);
    }

    public final void A0R() {
        if (this.A0F) {
            for (C9091XT c9091xt : this.A0K) {
                c9091xt.A0H();
            }
        }
        this.A0X.A07(this);
        this.A0R.removeCallbacksAndMessages(null);
        this.A08 = null;
        this.A0G = true;
        this.A0U.A04();
    }

    public final boolean A0S(int i3) {
        return !A0J() && (this.A0B || this.A0K[i3].A0M());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final boolean A4p(long j3) {
        if (this.A0B || this.A0E) {
            return false;
        }
        if (this.A0F && this.A01 == 0) {
            return false;
        }
        boolean zA02 = this.A0Y.A02();
        boolean continuedLoading = this.A0X.A08();
        if (!continuedLoading) {
            A0A();
            return true;
        }
        return zA02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final void A5W(long j3, boolean z2) {
        int length = this.A0K.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.A0K[i3].A0K(j3, z2, this.A0L[i3]);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7791Bz
    public final void A5u() {
        this.A0H = true;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long A6L(long j3, C7688AI c7688ai) {
        if (!this.A07.A9h()) {
            return 0L;
        }
        C7797C5 c7797c5A8H = this.A07.A8H(j3);
        return AbstractC8161IK.A0I(j3, c7688ai, c7797c5A8H.A00.A01, c7797c5A8H.A01.A01);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long A6b() {
        long jA02;
        if (this.A0B) {
            return Long.MIN_VALUE;
        }
        if (A0I()) {
            return this.A06;
        }
        if (this.A0A) {
            jA02 = Long.MAX_VALUE;
            int i3 = this.A0K.length;
            for (int i4 = 0; i4 < i3; i4++) {
                if (this.A0N[i4]) {
                    jA02 = Math.min(jA02, this.A0K[i4].A0F());
                }
            }
        } else {
            jA02 = A02();
        }
        if (jA02 == Long.MIN_VALUE) {
            return this.A04;
        }
        return jA02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long A7s() {
        if (this.A01 == 0) {
            return Long.MIN_VALUE;
        }
        return A6b();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final TrackGroupArray A8Z() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final void AAn() throws IOException {
        A0Q();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8093HE
    public final void ACX() {
        for (C9091XT c9091xt : this.A0K) {
            c9091xt.A0I();
        }
        this.A0S.A03();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7974FF
    public final void ADv(Format format) {
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final void AEX(InterfaceC9093XV interfaceC9093XV, long j3) {
        this.A08 = interfaceC9093XV;
        this.A0Y.A02();
        A0A();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long AEo() {
        if (!this.A0C) {
            this.A0U.A05();
            this.A0C = true;
        }
        if (this.A0D) {
            if (!this.A0B && A00() <= this.A02) {
                return C16907C.TIME_UNSET;
            }
            String[] strArr = A0d;
            if (strArr[2].charAt(13) == strArr[0].charAt(13)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0d;
            strArr2[4] = "8QQskbS2Pw4utxbEv0LyYmP5VjWpvONg";
            strArr2[6] = "uwG3ZIcw3rm7jy9KlanJYK16xJWMutQx";
            this.A0D = false;
            return this.A04;
        }
        return C16907C.TIME_UNSET;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final void AEu(long j3) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7791Bz
    public final void AG8(InterfaceC7798C6 interfaceC7798C6) {
        this.A07 = interfaceC7798C6;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long AGB(long j3) {
        if (!this.A07.A9h()) {
            j3 = 0;
        }
        this.A04 = j3;
        this.A0D = false;
        if (!A0I() && A0K(j3)) {
            return j3;
        }
        this.A0E = false;
        this.A06 = j3;
        this.A0B = false;
        if (this.A0X.A08()) {
            C9057Wv c9057Wv = this.A0X;
            if (A0d[5].length() == 14) {
                throw new RuntimeException();
            }
            A0d[1] = "E7sj14dZL93fqj6GUgSTTa20SijXvEHd";
            c9057Wv.A05();
        } else {
            for (C9091XT c9091xt : this.A0K) {
                c9091xt.A0I();
            }
        }
        return j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7791Bz
    public final InterfaceC7801C9 AHA(int i3, int i4) {
        int length = this.A0K.length;
        for (int i5 = 0; i5 < length; i5++) {
            int trackCount = this.A0J[i5];
            if (trackCount == i3) {
                return this.A0K[i5];
            }
        }
        C9091XT c9091xt = new C9091XT(this.A0V);
        c9091xt.A0L(this);
        int trackCount2 = length + 1;
        this.A0J = Arrays.copyOf(this.A0J, trackCount2);
        this.A0J[length] = i3;
        int trackCount3 = length + 1;
        this.A0K = (C9091XT[]) Arrays.copyOf(this.A0K, trackCount3);
        this.A0K[length] = c9091xt;
        return c9091xt;
    }
}
