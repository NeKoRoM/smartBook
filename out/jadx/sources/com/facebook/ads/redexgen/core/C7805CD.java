package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7805CD extends C9299at {
    public static String[] A08 = {"3Z4oVcBXIxTGfHDkJENHcNR3oKWZn0O4", "rFv82zPhlr6ageKpcxYW53i7WQEhI", "2tYR0SC80tVMegpE61nD", "NxUbiyfiYIyXyrFLuBvPtjT94e88s", "0hjSAQsR9gnR7LOOW", "3YJcpQnZmcsLDiaVOnEQeEpmcgGPkAOH", "Bqc2ZUTwiywYobMvaWapE1roD64Q2E5u", "7wlgBc9wtLyqXjV7RP"};
    public float A00;
    public int A01;
    public int A02;
    public C7808CG A03;
    public int[] A04;
    public final C9237Zs A05;
    public final C8643QD A06;
    public final C8644QE A07;

    public C7805CD(C9237Zs c9237Zs, C8644QE c8644qe, C8643QD c8643qd) {
        super(c9237Zs);
        this.A02 = 0;
        this.A00 = 50.0f;
        this.A05 = c9237Zs;
        this.A07 = c8644qe;
        this.A06 = c8643qd;
        this.A01 = -1;
        this.A03 = new C7808CG(this, this.A05);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1J(C73724w c73724w, C737953 c737953, int i3, int widthMode) {
        int[] iArrA02;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(widthMode);
        if ((mode == 1073741824 && A26() == 1) || (mode2 == 1073741824 && A26() == 0)) {
            super.A1J(c73724w, c737953, i3, widthMode);
            return;
        }
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(widthMode);
        if (this.A06.A01(this.A01)) {
            iArrA02 = this.A06.A02(this.A01);
        } else {
            iArrA02 = new int[]{0, 0};
            if (c737953.A03() >= 1) {
                int i4 = A0W() > 0 ? 1 : A0W();
                for (int heightMode = 0; heightMode < i4; heightMode++) {
                    View viewA1m = A1m(heightMode);
                    if (viewA1m == null) {
                        break;
                    }
                    this.A04 = this.A07.A00(viewA1m, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    if (A26() == 0) {
                        iArrA02[0] = iArrA02[0] + this.A04[0];
                        if (heightMode == 0) {
                            iArrA02[1] = this.A04[1] + A0g() + A0d();
                        }
                    } else {
                        iArrA02[1] = iArrA02[1] + this.A04[1];
                        if (heightMode == 0) {
                            iArrA02[0] = this.A04[0] + A0e() + A0f();
                        }
                    }
                }
                int i5 = this.A01;
                String[] strArr = A08;
                if (strArr[1].length() != strArr[3].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A08;
                strArr2[0] = "c7gaApi93PYPuTyj4vut3Dl9rZW6DyZw";
                strArr2[7] = "eCokdcVdwhThfuMVf9";
                if (i5 != -1) {
                    this.A06.A00(this.A01, iArrA02);
                }
            }
        }
        if (mode == 1073741824) {
            iArrA02[0] = size;
        }
        if (mode2 == 1073741824) {
            iArrA02[1] = size2;
        }
        A13(iArrA02[0], iArrA02[1]);
    }

    @Override // com.facebook.ads.redexgen.core.C9299at, com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1p(int i3) {
        A2B(i3, this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.C9299at, com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1x(C7980FL c7980fl, C737953 c737953, int i3) {
        this.A03.A0A(i3);
        A1L(this.A03);
    }

    public final void A2G(double d3) {
        if (d3 <= 0.0d) {
            d3 = 1.0d;
        }
        this.A00 = (float) (50.0d / d3);
        this.A03 = new C7808CG(this, this.A05);
    }

    public final void A2H(int i3) {
        this.A01 = i3;
    }

    public final void A2I(int i3) {
        this.A02 = i3;
    }
}
