package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7812CK {
    public static String[] A06 = {"ASrRCYsKepDTUmzFsC2sW3QzilFSgfPw", "pk2aHy5Gwagx08DT23n03plQM468sRYy", "xOM6LRz9nNuHtWN", "TvyhqxunvhStLR7Kd", "aVtXkPwucpWHbVIgTuViY5Suu", "ZnIfrZLnsjfgp1sFLfOTBH8y8Mk5lEFn", "0lbnIxGi57zCIaJmDAHnbRN3bazOyET0", "5wZWnu4zbKghJljNFYmlUiyghG2Nmbcr"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public boolean A04;
    public final byte[] A05 = new byte[10];

    public final void A00() {
        this.A04 = false;
    }

    public final void A01(InterfaceC7790By interfaceC7790By, int i3, int i4) throws InterruptedException, IOException {
        if (!this.A04) {
            interfaceC7790By.AEO(this.A05, 0, 10);
            interfaceC7790By.AFq();
            if (AbstractC7701AV.A06(this.A05) == -1) {
                return;
            }
            this.A04 = true;
            if (A06[4].length() != 25) {
                throw new RuntimeException();
            }
            A06[3] = "JjREElMDljsf0pPk3";
            this.A02 = 0;
        }
        if (this.A02 == 0) {
            this.A00 = i3;
            this.A01 = 0;
        }
        this.A01 += i4;
    }

    public final void A02(C7811CJ c7811cj) {
        if (this.A04) {
            int i3 = this.A02;
            if (A06[3].length() != 17) {
                throw new RuntimeException();
            }
            A06[3] = "G4r0EfytzI47OGcaJ";
            if (i3 > 0) {
                c7811cj.A0W.AFw(this.A03, this.A00, this.A01, 0, c7811cj.A0V);
                this.A02 = 0;
            }
        }
    }

    public final void A03(C7811CJ c7811cj, long j3) {
        if (!this.A04) {
            return;
        }
        int i3 = this.A02;
        this.A02 = i3 + 1;
        if (i3 == 0) {
            this.A03 = j3;
        }
        if (this.A02 < 16) {
            return;
        }
        c7811cj.A0W.AFw(this.A03, this.A00, this.A01, 0, c7811cj.A0V);
        this.A02 = 0;
    }
}
