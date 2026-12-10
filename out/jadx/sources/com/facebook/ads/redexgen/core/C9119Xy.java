package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xy */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9119Xy implements InterfaceC7872DI {
    public static String[] A06 = {"7KhjQyd5srDfISX3OvJPA40QhHjbX7cJ", "dUap2eKxV", "ODCKCF1tjk2SY", "dx04XVkYXAdYdHLxgcFE2nTowHcN6V0M", "AglIOiNCR1Dak6huZtCiSMmc6GzIjF8M", "UIjiXptLQ8bS6WOpqXDFU5DO", "flVaSkZhqYGEIEuowlI", "61jPiQbS2wfpOxkxi4o"};
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final InterfaceC7865DB A04;
    public final C8145I4 A05 = new C8145I4(32);

    public C9119Xy(InterfaceC7865DB interfaceC7865DB) {
        this.A04 = interfaceC7865DB;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124 A[SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7872DI
    public final void A4o(C8145I4 c8145i4, boolean z2) {
        boolean z3;
        int bodyBytesToRead;
        int payloadStartPosition;
        int payloadStartOffset = -1;
        if (z2) {
            int payloadStartPosition2 = c8145i4.A0E();
            int payloadStartOffset2 = c8145i4.A06();
            payloadStartOffset = payloadStartOffset2 + payloadStartPosition2;
        }
        if (this.A03) {
            if (!z2) {
                return;
            }
            this.A03 = false;
            c8145i4.A0Y(payloadStartOffset);
            this.A00 = 0;
        }
        while (payloadStartPosition > 0) {
            int i3 = this.A00;
            if (A06[1].length() != 9) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[6] = "Q2Y4tUBv36Q6sRpvhIV";
            strArr[7] = "rjxSBrPQ8nf1dRknAco";
            if (i3 < 3) {
                if (this.A00 == 0) {
                    int iA0E = c8145i4.A0E();
                    int tableId = c8145i4.A06();
                    c8145i4.A0Y(tableId - 1);
                    if (iA0E == 255) {
                        this.A03 = true;
                        return;
                    }
                }
                int iMin = Math.min(c8145i4.A04(), 3 - this.A00);
                byte[] bArr = this.A05.A00;
                int headerBytesToRead = this.A00;
                c8145i4.A0c(bArr, headerBytesToRead, iMin);
                int headerBytesToRead2 = this.A00;
                this.A00 = headerBytesToRead2 + iMin;
                int headerBytesToRead3 = this.A00;
                if (headerBytesToRead3 == 3) {
                    this.A05.A0W(3);
                    this.A05.A0Z(1);
                    int secondHeaderByte = this.A05.A0E();
                    int iA0E2 = this.A05.A0E();
                    int headerBytesToRead4 = secondHeaderByte & 128;
                    this.A02 = headerBytesToRead4 != 0;
                    int headerBytesToRead5 = secondHeaderByte & 15;
                    this.A01 = ((headerBytesToRead5 << 8) | iA0E2) + 3;
                    int iA05 = this.A05.A05();
                    int headerBytesToRead6 = this.A01;
                    if (iA05 < headerBytesToRead6) {
                        byte[] bArr2 = this.A05.A00;
                        C8145I4 c8145i5 = this.A05;
                        int i4 = this.A01;
                        int headerBytesToRead7 = bArr2.length;
                        c8145i5.A0W(Math.min(4098, Math.max(i4, headerBytesToRead7 * 2)));
                        System.arraycopy(bArr2, 0, this.A05.A00, 0, 3);
                    }
                }
            } else {
                int iA04 = c8145i4.A04();
                int headerBytesToRead8 = this.A01;
                int payloadStartPosition3 = this.A00;
                int iMin2 = Math.min(iA04, headerBytesToRead8 - payloadStartPosition3);
                byte[] bArr3 = this.A05.A00;
                int payloadStartPosition4 = this.A00;
                c8145i4.A0c(bArr3, payloadStartPosition4, iMin2);
                int secondHeaderByte2 = this.A00 + iMin2;
                String[] strArr2 = A06;
                String str = strArr2[6];
                String str2 = strArr2[7];
                int bodyBytesToRead2 = str.length();
                int payloadStartPosition5 = str2.length();
                if (bodyBytesToRead2 != payloadStartPosition5) {
                    this.A00 = secondHeaderByte2;
                    int bodyBytesToRead3 = this.A00;
                    int payloadStartPosition6 = this.A01;
                    if (bodyBytesToRead3 == payloadStartPosition6) {
                        z3 = this.A02;
                        bodyBytesToRead = A06[2].length();
                        if (bodyBytesToRead != 12) {
                            A06[1] = "n9xVZhrIv";
                            if (z3) {
                                byte[] bArr4 = this.A05.A00;
                                int bodyBytesToRead4 = this.A01;
                                payloadStartPosition = AbstractC8161IK.A09(bArr4, 0, bodyBytesToRead4, -1);
                                if (payloadStartPosition != 0) {
                                    this.A03 = true;
                                    return;
                                } else {
                                    C8145I4 c8145i6 = this.A05;
                                    int payloadStartPosition7 = this.A01;
                                    c8145i6.A0W(payloadStartPosition7 - 4);
                                }
                            } else {
                                C8145I4 c8145i7 = this.A05;
                                int payloadStartPosition8 = this.A01;
                                c8145i7.A0W(payloadStartPosition8);
                            }
                        } else {
                            String[] strArr3 = A06;
                            strArr3[6] = "pz9f4PYVe3KcMtmdSos";
                            strArr3[7] = "DEtYMSixJlouUmY2wxK";
                            if (z3) {
                                byte[] bArr5 = this.A05.A00;
                                int bodyBytesToRead5 = this.A01;
                                payloadStartPosition = AbstractC8161IK.A09(bArr5, 0, bodyBytesToRead5, -1);
                                if (payloadStartPosition != 0) {
                                    this.A03 = true;
                                    return;
                                } else {
                                    C8145I4 c8145i8 = this.A05;
                                    int payloadStartPosition9 = this.A01;
                                    c8145i8.A0W(payloadStartPosition9 - 4);
                                }
                            } else {
                                C8145I4 c8145i9 = this.A05;
                                int payloadStartPosition10 = this.A01;
                                c8145i9.A0W(payloadStartPosition10);
                            }
                        }
                        this.A04.A4n(this.A05);
                        this.A00 = 0;
                    } else {
                        continue;
                    }
                } else {
                    String[] strArr4 = A06;
                    strArr4[4] = "mbEza70vKSWcIGq9KQJUc5ck0lbgeNs0";
                    strArr4[3] = "DDGUdUFwq7gohVd7sScFWF3MfEU7a9up";
                    this.A00 = secondHeaderByte2;
                    int bodyBytesToRead6 = this.A00;
                    int payloadStartPosition11 = this.A01;
                    if (bodyBytesToRead6 == payloadStartPosition11) {
                        z3 = this.A02;
                        bodyBytesToRead = A06[2].length();
                        if (bodyBytesToRead != 12) {
                            A06[1] = "n9xVZhrIv";
                            if (z3) {
                                byte[] bArr6 = this.A05.A00;
                                int bodyBytesToRead7 = this.A01;
                                payloadStartPosition = AbstractC8161IK.A09(bArr6, 0, bodyBytesToRead7, -1);
                                if (payloadStartPosition != 0) {
                                    this.A03 = true;
                                    return;
                                } else {
                                    C8145I4 c8145i10 = this.A05;
                                    int payloadStartPosition12 = this.A01;
                                    c8145i10.A0W(payloadStartPosition12 - 4);
                                }
                            } else {
                                C8145I4 c8145i11 = this.A05;
                                int payloadStartPosition13 = this.A01;
                                c8145i11.A0W(payloadStartPosition13);
                            }
                        } else {
                            String[] strArr5 = A06;
                            strArr5[6] = "pz9f4PYVe3KcMtmdSos";
                            strArr5[7] = "DEtYMSixJlouUmY2wxK";
                            if (z3) {
                                byte[] bArr7 = this.A05.A00;
                                int bodyBytesToRead8 = this.A01;
                                payloadStartPosition = AbstractC8161IK.A09(bArr7, 0, bodyBytesToRead8, -1);
                                if (payloadStartPosition != 0) {
                                    this.A03 = true;
                                    return;
                                } else {
                                    C8145I4 c8145i12 = this.A05;
                                    int payloadStartPosition14 = this.A01;
                                    c8145i12.A0W(payloadStartPosition14 - 4);
                                }
                            } else {
                                C8145I4 c8145i13 = this.A05;
                                int payloadStartPosition15 = this.A01;
                                c8145i13.A0W(payloadStartPosition15);
                            }
                        }
                        this.A04.A4n(this.A05);
                        this.A00 = 0;
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7872DI
    public final void A9F(C8157IG c8157ig, InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        this.A04.A9F(c8157ig, interfaceC7791Bz, c7871dh);
        this.A03 = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7872DI
    public final void AG6() {
        this.A03 = true;
    }
}
