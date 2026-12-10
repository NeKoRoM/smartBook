package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xa */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9098Xa implements InterfaceC7975FG {
    public static String[] A03 = {"7b9fG", "b9JIza1iq", "K3VyjjUa81gB6cgwVU2jHXka9iZh", "EoGoOIpCr4mqUndNE", "5ZgFW0YOcFC7K3cyyILWpbh9L", "dXF9qRoKmMpqtq30wkkPlo0zhDUieZVy", "IPOptFHjiBpY8aBdK", "n7dlWK9OIMHRWWLbwG0IyBG9Jd4f"};
    public boolean A00;
    public final InterfaceC7975FG A01;
    public final /* synthetic */ C7917E5 A02;

    public C9098Xa(C7917E5 c7917e5, InterfaceC7975FG interfaceC7975FG) {
        this.A02 = c7917e5;
        this.A01 = interfaceC7975FG;
    }

    public final void A00() {
        this.A00 = false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7975FG
    public final boolean A9b() {
        return !this.A02.A03() && this.A01.A9b();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7975FG
    public final void AAm() throws IOException {
        this.A01.AAm();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x003a, please report this as an issue */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7975FG
    public final int AEn(C76649u c76649u, C9179Yw c9179Yw, boolean z2) {
        long j3;
        int encoderPadding;
        int i3;
        if (this.A02.A03()) {
            return -3;
        }
        if (this.A00) {
            c9179Yw.A02(4);
            return -4;
        }
        int iAEn = this.A01.AEn(c76649u, c9179Yw, z2);
        if (iAEn != -5) {
            if (this.A02.A00 != Long.MIN_VALUE && ((iAEn == -4 && c9179Yw.A00 >= this.A02.A00) || (iAEn == -3 && this.A02.A6b() == Long.MIN_VALUE))) {
                c9179Yw.A07();
                c9179Yw.A02(4);
                this.A00 = true;
                return -4;
            }
            return iAEn;
        }
        Format format = c76649u.A00;
        int result = format.A06;
        if (result == 0) {
            int result2 = format.A07;
            if (result2 != 0) {
                j3 = this.A02.A01;
                if (A03[3].length() != 9) {
                    A03[4] = "RuISqhHF0zDEDt2bjOodlrYJm";
                    if (j3 != 0) {
                        encoderPadding = 0;
                    } else {
                        encoderPadding = format.A06;
                    }
                    i3 = this.A02.A00 == Long.MIN_VALUE ? format.A07 : 0;
                    if (A03[4].length() != 25) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A03;
                    strArr[0] = "xUEww";
                    strArr[1] = "zgsWRTHUk";
                    c76649u.A00 = format.A0G(encoderPadding, i3);
                } else {
                    throw new RuntimeException();
                }
            }
        } else {
            j3 = this.A02.A01;
            if (A03[3].length() != 9) {
                A03[4] = "RuISqhHF0zDEDt2bjOodlrYJm";
                if (j3 != 0) {
                    encoderPadding = 0;
                } else {
                    encoderPadding = format.A06;
                }
                if (this.A02.A00 == Long.MIN_VALUE) {
                }
                if (A03[4].length() != 25) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A03;
                strArr2[0] = "xUEww";
                strArr2[1] = "zgsWRTHUk";
                c76649u.A00 = format.A0G(encoderPadding, i3);
            } else {
                throw new RuntimeException();
            }
        }
        return -5;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7975FG
    public final int AGp(long j3) {
        if (this.A02.A03()) {
            return -3;
        }
        return this.A01.AGp(j3);
    }
}
