package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5E */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C73905E {
    public static byte[] A02;
    public static String[] A03 = {"TTkBeT", "dgqPpyxawDBTokVKz6usds7DGGljbLlG", "Om", "1", "lOfLhIubd0jJyTpTkNltmpZf14oHCLV9", "yX0qRkYxaN2cv8t3SuJSwpxSeia", "n9D4XHOOTGgVdLWa6Wuko3wZCERnKgc", "NKR9b6EIrIhl49GaATLNKeLdYiLud"};
    public final C9314bA<AbstractC738256, C73885C> A00 = new C9314bA<>();
    public final C72472s<AbstractC738256> A01 = new C72472s<>();

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 13);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {78, 118, 112, 119, 35, 115, 113, 108, 117, 106, 103, 102, 35, 101, 111, 98, 100, 35, 83, 81, 70, 35, 108, 113, 35, 83, 76, 80, 87};
        if (A03[1].charAt(27) != 'j') {
            throw new RuntimeException();
        }
        A03[0] = "DMTuNl";
        A02 = bArr;
    }

    static {
        A02();
    }

    private C73594j A00(AbstractC738256 abstractC738256, int i3) {
        C73885C c73885cA0B;
        C73594j info;
        int iA08 = this.A00.A08(abstractC738256);
        if (iA08 >= 0 && (c73885cA0B = this.A00.A0B(iA08)) != null) {
            int i4 = c73885cA0B.A00;
            if (A03[2].length() != 2) {
                throw new RuntimeException();
            }
            A03[2] = "6x";
            if ((i4 & i3) != 0) {
                int index = i3 ^ (-1);
                c73885cA0B.A00 &= index;
                if (i3 == 4) {
                    info = c73885cA0B.A02;
                } else if (i3 == 8) {
                    info = c73885cA0B.A01;
                } else {
                    throw new IllegalArgumentException(A01(0, 29, 14));
                }
                int index2 = c73885cA0B.A00;
                if ((index2 & 12) == 0) {
                    this.A00.A0A(iA08);
                    C73885C.A02(c73885cA0B);
                }
                return info;
            }
        }
        return null;
    }

    public final C73594j A03(AbstractC738256 abstractC738256) {
        return A00(abstractC738256, 8);
    }

    public final C73594j A04(AbstractC738256 abstractC738256) {
        return A00(abstractC738256, 4);
    }

    public final AbstractC738256 A05(long j3) {
        return this.A01.A08(j3);
    }

    public final void A06() {
        this.A00.clear();
        this.A01.A09();
    }

    public final void A07() {
        C73885C.A01();
    }

    public final void A08(long j3, AbstractC738256 abstractC738256) {
        this.A01.A0B(j3, abstractC738256);
    }

    public final void A09(AbstractC738256 abstractC738256) {
        C73885C c73885cA00 = this.A00.get(abstractC738256);
        if (c73885cA00 == null) {
            c73885cA00 = C73885C.A00();
            this.A00.put(abstractC738256, c73885cA00);
        }
        c73885cA00.A00 |= 1;
    }

    public final void A0A(AbstractC738256 abstractC738256) {
        C73885C c73885c = this.A00.get(abstractC738256);
        if (c73885c == null) {
            return;
        }
        c73885c.A00 &= -2;
    }

    public final void A0B(AbstractC738256 abstractC738256) {
        for (int iA06 = this.A01.A06() - 1; iA06 >= 0; iA06--) {
            if (abstractC738256 == this.A01.A07(iA06)) {
                this.A01.A0A(iA06);
                break;
            }
        }
        C73885C info = this.A00.remove(abstractC738256);
        if (info != null) {
            C73885C.A02(info);
        }
    }

    public final void A0C(AbstractC738256 abstractC738256) {
        A0A(abstractC738256);
    }

    public final void A0D(AbstractC738256 abstractC738256, C73594j c73594j) {
        C73885C c73885cA00 = this.A00.get(abstractC738256);
        if (c73885cA00 == null) {
            c73885cA00 = C73885C.A00();
            this.A00.put(abstractC738256, c73885cA00);
        }
        c73885cA00.A00 |= 2;
        c73885cA00.A02 = c73594j;
    }

    public final void A0E(AbstractC738256 abstractC738256, C73594j c73594j) {
        C73885C c73885cA00 = this.A00.get(abstractC738256);
        if (c73885cA00 == null) {
            c73885cA00 = C73885C.A00();
            this.A00.put(abstractC738256, c73885cA00);
        }
        c73885cA00.A01 = c73594j;
        c73885cA00.A00 |= 8;
    }

    public final void A0F(AbstractC738256 abstractC738256, C73594j c73594j) {
        C73885C c73885cA00 = this.A00.get(abstractC738256);
        if (c73885cA00 == null) {
            c73885cA00 = C73885C.A00();
            this.A00.put(abstractC738256, c73885cA00);
        }
        c73885cA00.A02 = c73594j;
        c73885cA00.A00 |= 4;
    }

    public final void A0G(InterfaceC73895D interfaceC73895D) {
        for (int size = this.A00.size() - 1; size >= 0; size--) {
            AbstractC738256 abstractC738256A09 = this.A00.A09(size);
            C73885C c73885cA0A = this.A00.A0A(size);
            if ((c73885cA0A.A00 & 3) == 3) {
                interfaceC73895D.AHG(abstractC738256A09);
            } else {
                int index = c73885cA0A.A00;
                if ((index & 1) != 0) {
                    if (c73885cA0A.A02 == null) {
                        interfaceC73895D.AHG(abstractC738256A09);
                    } else {
                        interfaceC73895D.AEe(abstractC738256A09, c73885cA0A.A02, c73885cA0A.A01);
                    }
                } else if ((c73885cA0A.A00 & 14) == 14) {
                    interfaceC73895D.AEc(abstractC738256A09, c73885cA0A.A02, c73885cA0A.A01);
                } else if ((c73885cA0A.A00 & 12) == 12) {
                    interfaceC73895D.AEg(abstractC738256A09, c73885cA0A.A02, c73885cA0A.A01);
                } else {
                    int index2 = c73885cA0A.A00;
                    if ((index2 & 4) != 0) {
                        interfaceC73895D.AEe(abstractC738256A09, c73885cA0A.A02, null);
                    } else {
                        int index3 = c73885cA0A.A00;
                        if ((index3 & 8) != 0) {
                            C73594j c73594j = c73885cA0A.A02;
                            if (A03[4].charAt(6) == 'y') {
                                throw new RuntimeException();
                            }
                            A03[7] = "pRTOxDzzIVV0VuKMKqyuKOShfW9n8";
                            interfaceC73895D.AEc(abstractC738256A09, c73594j, c73885cA0A.A01);
                        } else {
                            continue;
                        }
                    }
                }
            }
            C73885C.A02(c73885cA0A);
        }
    }

    public final boolean A0H(AbstractC738256 abstractC738256) {
        C73885C record = this.A00.get(abstractC738256);
        return (record == null || (record.A00 & 1) == 0) ? false : true;
    }

    public final boolean A0I(AbstractC738256 abstractC738256) {
        C73885C record = this.A00.get(abstractC738256);
        return (record == null || (record.A00 & 4) == 0) ? false : true;
    }
}
