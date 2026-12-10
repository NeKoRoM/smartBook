package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9045Wj implements InterfaceC8136Hv {
    public static String[] A05 = {"FTSoQUV14LrBCysGNfyNvfqDH1zy4Xlu", "idZtcBMWKPNqKmB4YuvKnZ9J5oClLNYc", "LQ9P31iW1MflfKVPE8yHkhkiIRx8xl24", "rHIFlyKhXEN0aoZxnSfUJTcS8KA", "X5AboSvo1IhWMpgLhiETlyUxrei9zgpK", "UidF5BSHaS3AY9Xa6cN0GZBAou3", "crEFk57nnaqZZzeaZadhB7pPRF0tSKDp", "vzSLCHVnsSnEI3ULYCW3Ix9KGKahHE6s"};
    public long A00;
    public long A01;
    public C7672A2 A02 = C7672A2.A05;
    public boolean A03;
    public final InterfaceC8123Hi A04;

    public C9045Wj(InterfaceC8123Hi interfaceC8123Hi) {
        this.A04 = interfaceC8123Hi;
    }

    public final void A00() {
        if (!this.A03) {
            this.A00 = this.A04.A5p();
            this.A03 = true;
        }
    }

    public final void A01() {
        if (this.A03) {
            A02(A88());
            String[] strArr = A05;
            if (strArr[3].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[3] = "HsFOpdsYzvsCYFETv6neExoACX9";
            strArr2[5] = "q9WJPS0TOrPcuvXJ0JdfmweeOfr";
            this.A03 = false;
        }
    }

    public final void A02(long j3) {
        this.A01 = j3;
        if (this.A03) {
            this.A00 = this.A04.A5p();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final C7672A2 A85() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final long A88() {
        long elapsedSinceBaseMs = this.A01;
        if (this.A03) {
            long jA5p = this.A04.A5p();
            String[] strArr = A05;
            if (strArr[4].charAt(22) != strArr[7].charAt(22)) {
                A05[2] = "W4AB9kX6nQAtCIFkSliOwSWqBfwlRuFp";
                long positionUs = this.A00;
                long j3 = jA5p - positionUs;
                if (this.A02.A01 == 1.0f) {
                    long jA00 = AbstractC76469b.A00(j3);
                    String[] strArr2 = A05;
                    if (strArr2[4].charAt(22) != strArr2[7].charAt(22)) {
                        String[] strArr3 = A05;
                        strArr3[6] = "WGmVHEEDN9tp9RNfsq2N8TcUrFizj2Aj";
                        strArr3[0] = "F6FzT3Uj5KsGZJBmajlciX3TBepBTDoH";
                        return elapsedSinceBaseMs + jA00;
                    }
                } else {
                    C7672A2 c7672a2 = this.A02;
                    if (A05[2].charAt(9) == '8') {
                        long positionUs2 = c7672a2.A00(j3);
                        return elapsedSinceBaseMs + positionUs2;
                    }
                    String[] strArr4 = A05;
                    strArr4[4] = "dKMdYOTDZseZlVx05Wn1bVYEVd2S8aN3";
                    strArr4[7] = "yf4c2ua2Tfc1Hpd1iDrbnRZj0K3dC2iJ";
                    long positionUs3 = c7672a2.A00(j3);
                    return elapsedSinceBaseMs + positionUs3;
                }
            }
            throw new RuntimeException();
        }
        return elapsedSinceBaseMs;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final C7672A2 AGa(C7672A2 c7672a2) {
        if (this.A03) {
            A02(A88());
        }
        this.A02 = c7672a2;
        return c7672a2;
    }
}
