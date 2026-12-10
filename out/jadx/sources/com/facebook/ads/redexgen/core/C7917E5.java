package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.E5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7917E5 implements InterfaceC9092XU, InterfaceC9093XV {
    public static String[] A06 = {"FKxkeTyNcELruURTBl6lcHzQkOtglqVi", "5VUPZyR", "h4QAdQ2k4bq5I5kw9k507iFMyPiUKBqg", "ACG7if3eIl7svvFGCbIXgylPM5X6", "MMEOde", "Ne8Swyj20Utm40D", "fzp5cmA7a9jEIH2cS1qn9VNYlxJ5WcKE", "e38WKWMIi9RGh5e82fLDO75VNnvmj40O"};
    public long A00;
    public long A01;
    public long A02;
    public InterfaceC9093XV A03;
    public C9098Xa[] A04 = new C9098Xa[0];
    public final InterfaceC9092XU A05;

    public C7917E5(InterfaceC9092XU interfaceC9092XU, boolean z2, long j3, long j4) {
        this.A05 = interfaceC9092XU;
        this.A02 = z2 ? j3 : C16907C.TIME_UNSET;
        this.A01 = j3;
        this.A00 = j4;
    }

    private C7688AI A00(long j3, C7688AI c7688ai) {
        long toleranceBeforeUs = AbstractC8161IK.A0E(c7688ai.A01, 0L, j3 - this.A01);
        long j4 = c7688ai.A00;
        long j5 = this.A00 == Long.MIN_VALUE ? Long.MAX_VALUE : this.A00 - j3;
        if (A06[6].length() != 32) {
            throw new RuntimeException();
        }
        A06[7] = "39x0yJkTHKofHHETezutF7bVoixqTCZQ";
        long jA0E = AbstractC8161IK.A0E(j4, 0L, j5);
        if (toleranceBeforeUs == c7688ai.A01 && jA0E == c7688ai.A00) {
            return c7688ai;
        }
        return new C7688AI(toleranceBeforeUs, jA0E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7976FH
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void ABd(InterfaceC9092XU interfaceC9092XU) {
        this.A03.ABd(this);
    }

    public static boolean A02(long j3, InterfaceC8064Gl[] interfaceC8064GlArr) {
        if (j3 != 0) {
            for (InterfaceC8064Gl interfaceC8064Gl : interfaceC8064GlArr) {
                if (interfaceC8064Gl != null && !AbstractC8138Hx.A09(interfaceC8064Gl.A8I().A0O)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A03() {
        return this.A02 != C16907C.TIME_UNSET;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final boolean A4p(long j3) {
        return this.A05.A4p(j3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final void A5W(long j3, boolean z2) {
        this.A05.A5W(j3, z2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long A6L(long j3, C7688AI c7688ai) {
        if (j3 == this.A01) {
            return this.A01;
        }
        return this.A05.A6L(j3, A00(j3, c7688ai));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long A6b() {
        long jA6b = this.A05.A6b();
        if (jA6b != Long.MIN_VALUE) {
            long bufferedPositionUs = this.A00;
            if (A06[2].charAt(4) == 'm') {
                throw new RuntimeException();
            }
            A06[2] = "v7PeKUnzeGhoG0IESTdo7BlOEWICkZOG";
            if (bufferedPositionUs == Long.MIN_VALUE || jA6b < this.A00) {
                return jA6b;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long A7s() {
        long jA7s = this.A05.A7s();
        if (jA7s == Long.MIN_VALUE || (this.A00 != Long.MIN_VALUE && jA7s >= this.A00)) {
            return Long.MIN_VALUE;
        }
        return jA7s;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final TrackGroupArray A8Z() {
        return this.A05.A8Z();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final void AAn() throws IOException {
        this.A05.AAn();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9093XV
    public final void ADC(InterfaceC9092XU interfaceC9092XU) {
        this.A03.ADC(this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final void AEX(InterfaceC9093XV interfaceC9093XV, long j3) {
        this.A03 = interfaceC9093XV;
        this.A05.AEX(this, j3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long AEo() {
        if (A03()) {
            long childDiscontinuityUs = this.A02;
            this.A02 = C16907C.TIME_UNSET;
            long initialDiscontinuityUs = AEo();
            return initialDiscontinuityUs != C16907C.TIME_UNSET ? initialDiscontinuityUs : childDiscontinuityUs;
        }
        long jAEo = this.A05.AEo();
        if (jAEo == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        boolean z2 = true;
        AbstractC8120Hf.A04(jAEo >= this.A01);
        long discontinuityUs = this.A00;
        if (discontinuityUs != Long.MIN_VALUE && jAEo > this.A00) {
            z2 = false;
        }
        AbstractC8120Hf.A04(z2);
        return jAEo;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final void AEu(long j3) {
        this.A05.AEu(j3);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long AGB(long j3) {
        this.A02 = C16907C.TIME_UNSET;
        boolean z2 = false;
        for (C9098Xa c9098Xa : this.A04) {
            if (c9098Xa != null) {
                c9098Xa.A00();
            }
        }
        long jAGB = this.A05.AGB(j3);
        if (jAGB != j3) {
            long seekUs = this.A01;
            if (A06[1].length() == 28) {
                throw new RuntimeException();
            }
            A06[1] = "IA7KJv";
            if (jAGB >= seekUs && (this.A00 == Long.MIN_VALUE || jAGB <= this.A00)) {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        AbstractC8120Hf.A04(z2);
        return jAGB;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1 A[SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.core.InterfaceC9092XU
    public final long AGC(InterfaceC8064Gl[] interfaceC8064GlArr, boolean[] zArr, InterfaceC7975FG[] interfaceC7975FGArr, boolean[] zArr2, long j3) {
        long j4;
        C9098Xa c9098Xa;
        String[] strArr;
        this.A04 = new C9098Xa[interfaceC7975FGArr.length];
        InterfaceC7975FG[] interfaceC7975FGArr2 = new InterfaceC7975FG[interfaceC7975FGArr.length];
        int i3 = 0;
        while (true) {
            InterfaceC7975FG interfaceC7975FG = null;
            if (i3 >= interfaceC7975FGArr.length) {
                break;
            }
            this.A04[i3] = (C9098Xa) interfaceC7975FGArr[i3];
            InterfaceC7975FG[] childStreams = this.A04;
            if (childStreams[i3] != null) {
                interfaceC7975FG = this.A04[i3].A01;
            }
            interfaceC7975FGArr2[i3] = interfaceC7975FG;
            i3++;
        }
        InterfaceC9092XU interfaceC9092XU = this.A05;
        if (A06[4].length() != 6) {
            throw new RuntimeException();
        }
        A06[6] = "OTl9eV95pfASS0X2SBfNi6LofBhZAJkF";
        long jAGC = interfaceC9092XU.AGC(interfaceC8064GlArr, zArr, interfaceC7975FGArr2, zArr2, j3);
        if (A03() && j3 == this.A01 && A02(this.A01, interfaceC8064GlArr)) {
            j4 = jAGC;
        } else {
            j4 = C16907C.TIME_UNSET;
        }
        this.A02 = j4;
        AbstractC8120Hf.A04(jAGC == j3 || (jAGC >= this.A01 && (this.A00 == Long.MIN_VALUE || jAGC <= this.A00)));
        int i4 = 0;
        while (true) {
            int length = interfaceC7975FGArr.length;
            if (A06[6].length() != 32) {
                A06[1] = "kmvZDHTk06t1d";
                if (i4 >= length) {
                    break;
                }
                if (interfaceC7975FGArr2[i4] == null) {
                    InterfaceC7975FG[] childStreams2 = this.A04;
                    childStreams2[i4] = null;
                } else if (interfaceC7975FGArr[i4] != null) {
                    c9098Xa = this.A04[i4];
                    strArr = A06;
                    if (strArr[5].length() != strArr[3].length()) {
                        A06[4] = "coIUYK";
                        if (c9098Xa.A01 != interfaceC7975FGArr2[i4]) {
                            this.A04[i4] = new C9098Xa(this, interfaceC7975FGArr2[i4]);
                        }
                    } else {
                        String[] strArr2 = A06;
                        strArr2[5] = "umLIfS6Hl5hNB2Z";
                        strArr2[3] = "muELT5JxW7sQH6jin7b7yhtBjbIz";
                        if (c9098Xa.A01 != interfaceC7975FGArr2[i4]) {
                            this.A04[i4] = new C9098Xa(this, interfaceC7975FGArr2[i4]);
                        }
                    }
                } else {
                    this.A04[i4] = new C9098Xa(this, interfaceC7975FGArr2[i4]);
                }
                InterfaceC7975FG[] childStreams3 = this.A04;
                interfaceC7975FGArr[i4] = childStreams3[i4];
                i4++;
            } else {
                A06[7] = "P7hx2UqbN1pJuRwLHU4MB7ovE67CehaW";
                if (i4 >= length) {
                    break;
                }
                if (interfaceC7975FGArr2[i4] == null) {
                    InterfaceC7975FG[] childStreams4 = this.A04;
                    childStreams4[i4] = null;
                } else if (interfaceC7975FGArr[i4] != null) {
                    c9098Xa = this.A04[i4];
                    strArr = A06;
                    if (strArr[5].length() != strArr[3].length()) {
                        A06[4] = "coIUYK";
                        if (c9098Xa.A01 != interfaceC7975FGArr2[i4]) {
                            this.A04[i4] = new C9098Xa(this, interfaceC7975FGArr2[i4]);
                        }
                    } else {
                        String[] strArr3 = A06;
                        strArr3[5] = "umLIfS6Hl5hNB2Z";
                        strArr3[3] = "muELT5JxW7sQH6jin7b7yhtBjbIz";
                        if (c9098Xa.A01 != interfaceC7975FGArr2[i4]) {
                            this.A04[i4] = new C9098Xa(this, interfaceC7975FGArr2[i4]);
                        }
                    }
                } else {
                    this.A04[i4] = new C9098Xa(this, interfaceC7975FGArr2[i4]);
                }
                InterfaceC7975FG[] childStreams5 = this.A04;
                interfaceC7975FGArr[i4] = childStreams5[i4];
                i4++;
            }
        }
        return jAGC;
    }
}
