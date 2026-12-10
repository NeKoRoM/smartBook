package com.facebook.ads.redexgen.core;

import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Y7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9128Y7 implements InterfaceC7857D3 {
    public static byte[] A0D;
    public static String[] A0E = {"U6xxaTgwnpyvNF7dBrF7jy8H0ccYS7uh", "pwqCU4MsG0tpC07kMa2Cozx", "ro9PG3kfplkcrc4zDf47Uz", "tgqRKbRXEgm18AdaPVJDwdGzzx4woeSa", "ILDgXZMCDuz6PSZvyES1oo4T", "cxVIvU", "tSDqSS", "Q0WPqxsOUB7bJ5SYfd3WG"};
    public static final double[] A0F;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public InterfaceC7801C9 A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final boolean[] A0C = new boolean[4];
    public final C7858D4 A0B = new C7858D4(128);

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = bArrCopyOfRange[i6];
            String[] strArr = A0E;
            if (strArr[3].charAt(9) == strArr[0].charAt(9)) {
                throw new RuntimeException();
            }
            A0E[7] = "RfqzANvJ1I6uK4DDRBmzx";
            bArrCopyOfRange[i6] = (byte) ((b3 ^ i5) ^ InterfaceC13347c3.d.b.f99513d);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0D = new byte[]{53, 42, 39, 38, 44, 108, 46, 51, 38, 36, 113};
    }

    static {
        A02();
        A0F = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    }

    public static Pair<Format, Long> A00(C7858D4 c7858d4, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(c7858d4.A02, c7858d4.A00);
        int i3 = bArrCopyOf[4] & 255;
        int firstByte = bArrCopyOf[5] & 255;
        int i4 = (i3 << 4) | (firstByte >> 4);
        int i5 = ((firstByte & 15) << 8) | (bArrCopyOf[6] & 255);
        float f3 = 1.0f;
        switch ((bArrCopyOf[7] & 240) >> 4) {
            case 2:
                int frameRateExtensionD = i5 * 4;
                float f4 = frameRateExtensionD;
                int frameRateExtensionD2 = i4 * 3;
                f3 = f4 / frameRateExtensionD2;
                break;
            case 3:
                int frameRateExtensionD3 = i5 * 16;
                float f5 = frameRateExtensionD3;
                int frameRateExtensionD4 = i4 * 9;
                f3 = f5 / frameRateExtensionD4;
                break;
            case 4:
                int frameRateExtensionD5 = i5 * 121;
                float f6 = frameRateExtensionD5;
                int frameRateExtensionD6 = i4 * 100;
                f3 = f6 / frameRateExtensionD6;
                break;
        }
        Format formatA03 = Format.A03(str, A01(0, 11, 36), null, -1, -1, i4, i5, -1.0f, Collections.singletonList(bArrCopyOf), -1, f3, null);
        long j3 = 0;
        int i6 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
        if (i6 >= 0 && i6 < A0F.length) {
            double d3 = A0F[i6];
            int aspectRatioCode = c7858d4.A01;
            int i7 = (bArrCopyOf[aspectRatioCode + 9] & 96) >> 5;
            int aspectRatioCode2 = bArrCopyOf[aspectRatioCode + 9] & Ascii.f52492US;
            if (i7 != aspectRatioCode2) {
                double d4 = ((double) i7) + 1.0d;
                int thirdByte = aspectRatioCode2 + 1;
                String[] strArr = A0E;
                String str2 = strArr[5];
                String str3 = strArr[6];
                int length = str2.length();
                int frameRateExtensionD7 = str3.length();
                if (length != frameRateExtensionD7) {
                    throw new RuntimeException();
                }
                A0E[7] = "NpF2DYCqOiHWIi5aD2n7H";
                d3 *= d4 / ((double) thirdByte);
            }
            j3 = (long) (1000000.0d / d3);
        }
        return Pair.create(formatA03, Long.valueOf(j3));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b9  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A4n(C8145I4 c8145i4) {
        long j3;
        int iA06 = c8145i4.A06();
        int iA07 = c8145i4.A07();
        byte[] bArr = c8145i4.A00;
        this.A04 += (long) c8145i4.A04();
        this.A05.AFv(c8145i4, c8145i4.A04());
        while (true) {
            int iA04 = AbstractC8141I0.A04(bArr, iA06, iA07, this.A0C);
            if (iA04 == iA07) {
                if (!this.A07) {
                    this.A0B.A01(bArr, iA06, iA07);
                    return;
                }
                return;
            }
            int i3 = c8145i4.A00[iA04 + 3] & 255;
            if (!this.A07) {
                int i4 = iA04 - iA06;
                if (A0E[7].length() != 21) {
                    throw new RuntimeException();
                }
                A0E[7] = "NNFjPZ2LdqS2orBMPTJCg";
                if (i4 > 0) {
                    this.A0B.A01(bArr, iA06, iA04);
                }
                if (this.A0B.A02(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<Format, Long> pairA00 = A00(this.A0B, this.A06);
                    this.A05.A69((Format) pairA00.first);
                    this.A00 = ((Long) pairA00.second).longValue();
                    this.A07 = true;
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = iA07 - iA04;
                if (this.A0A) {
                    boolean z2 = this.A08;
                    if (A0E[2].length() != 22) {
                        String[] strArr = A0E;
                        strArr[3] = "qZ11y6yoX2AAIK0UMJVO1NMp8j0oB732";
                        strArr[0] = "NWeKzAcPml4GtwYeeUzsjci1EgdzRbY9";
                        if (z2) {
                            if (this.A07) {
                                this.A05.AFw(this.A03, this.A09 ? 1 : 0, ((int) (this.A04 - this.A02)) - i5, i5, null);
                            }
                        }
                    } else {
                        String[] strArr2 = A0E;
                        strArr2[5] = "icQ0QL";
                        strArr2[6] = "7eJwtt";
                        if (z2) {
                            if (this.A07) {
                                this.A05.AFw(this.A03, this.A09 ? 1 : 0, ((int) (this.A04 - this.A02)) - i5, i5, null);
                            }
                        }
                    }
                }
                if (!this.A0A || this.A08) {
                    long j4 = this.A04;
                    if (A0E[4].length() != 24) {
                        throw new RuntimeException();
                    }
                    A0E[4] = "clfheL6NAri2rf9l7lKOXyBv";
                    this.A02 = j4 - ((long) i5);
                    if (this.A01 != C16907C.TIME_UNSET) {
                        j3 = this.A01;
                    } else {
                        j3 = this.A0A ? this.A03 + this.A00 : 0L;
                    }
                    this.A03 = j3;
                    this.A09 = false;
                    this.A01 = C16907C.TIME_UNSET;
                    this.A0A = true;
                }
                this.A08 = i3 == 0;
            } else if (i3 == 184) {
                this.A09 = true;
            }
            iA06 = iA04 + 3;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A5B(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        c7871dh.A05();
        this.A06 = c7871dh.A04();
        this.A05 = interfaceC7791Bz.AHA(c7871dh.A03(), 2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEL() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEM(long j3, boolean z2) {
        this.A01 = j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AG6() {
        AbstractC8141I0.A0B(this.A0C);
        this.A0B.A00();
        this.A04 = 0L;
        this.A0A = false;
    }
}
