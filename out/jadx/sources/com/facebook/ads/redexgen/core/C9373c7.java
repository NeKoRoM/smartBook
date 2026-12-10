package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9373c7 implements InterfaceC71731g {
    public static String[] A07 = {"LaTcnwnUfzgLTffZJQ1IPucRbglpEgMo", "12hOZJfgSqwHBnuTqXHxpHxEQ0NbZO7A", "Dr9pHE3G5odEHWCsCqxBSNpdFpwa86Mh", "MDWd5GjifHIGoqp8wS2KmhLcZ8", "Ozio236b3SA3ZtX", "C3UkekSSOdUqAnfYGByVev7l4a4YpLBv", "Q070rE4WAmrDPncHn0R1JG2tySYrh7TO", ""};
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC9379cD A01;
    public final /* synthetic */ C9377cB A02;
    public final /* synthetic */ InterfaceC71731g A03;
    public final /* synthetic */ C71741h A04;
    public final /* synthetic */ C9237Zs A05;
    public final /* synthetic */ EnumSet A06;

    public C9373c7(C71741h c71741h, C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, C9377cB c9377cB, int i3, InterfaceC71731g interfaceC71731g, EnumSet enumSet) {
        this.A04 = c71741h;
        this.A05 = c9237Zs;
        this.A01 = abstractC9379cD;
        this.A02 = c9377cB;
        this.A00 = i3;
        this.A03 = interfaceC71731g;
        this.A06 = enumSet;
    }

    private final void A00() {
        if (this.A00 + 1 < this.A02.A1K()) {
            this.A04.A0A(this.A05, this.A06, this.A02, this.A02.A1N(this.A00 + 1), this.A00 + 1, this.A03);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71731g
    public final void AB4(AdError adError) {
        if (this.A00 == 0) {
            this.A03.AB4(adError);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71731g
    public final void AB5() {
        this.A05.A00().AGG(this.A01.A1U(), this.A02.A1O());
        if (this.A00 == 0) {
            InterfaceC71731g interfaceC71731g = this.A03;
            String[] strArr = A07;
            if (strArr[5].charAt(13) != strArr[6].charAt(13)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[3] = "Mfrds6r17BKRZSfVfcuH4MZ0YR";
            strArr2[4] = "cdrsota1fCopt7F";
            interfaceC71731g.AB5();
        }
        A00();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71731g
    public final void AEv() {
        if (this.A00 == 0) {
            this.A03.AEv();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71731g
    public final void AHE() {
        if (this.A00 == 0) {
            this.A03.AHE();
        }
    }
}
