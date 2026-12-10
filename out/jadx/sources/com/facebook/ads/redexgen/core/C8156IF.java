package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8156IF {
    public static final Comparator<C8155IE> A07 = new C8153IC();
    public static final Comparator<C8155IE> A08 = new C8154ID();
    public int A01;
    public int A02;
    public int A03;
    public final int A04;
    public final C8155IE[] A06 = new C8155IE[5];
    public final ArrayList<C8155IE> A05 = new ArrayList<>();
    public int A00 = -1;

    public C8156IF(int i3) {
        this.A04 = i3;
    }

    private void A00() {
        if (this.A00 != 1) {
            Collections.sort(this.A05, A07);
            this.A00 = 1;
        }
    }

    private void A01() {
        if (this.A00 != 0) {
            Collections.sort(this.A05, A08);
            this.A00 = 0;
        }
    }

    public final float A02(float f3) {
        A01();
        float f4 = this.A03 * f3;
        int i3 = 0;
        for (int i4 = 0; i4 < this.A05.size(); i4++) {
            C8155IE c8155ie = this.A05.get(i4);
            i3 += c8155ie.A02;
            float desiredWeight = i3;
            if (desiredWeight >= f4) {
                float desiredWeight2 = c8155ie.A00;
                return desiredWeight2;
            }
        }
        if (this.A05.isEmpty()) {
            return Float.NaN;
        }
        float desiredWeight3 = this.A05.get(this.A05.size() - 1).A00;
        return desiredWeight3;
    }

    public final void A03(int i3, float f3) {
        C8155IE oldestSample;
        A00();
        if (this.A02 > 0) {
            C8155IE[] c8155ieArr = this.A06;
            int i4 = this.A02 - 1;
            this.A02 = i4;
            oldestSample = c8155ieArr[i4];
        } else {
            oldestSample = new C8155IE(null);
        }
        int i5 = this.A01;
        this.A01 = i5 + 1;
        oldestSample.A01 = i5;
        oldestSample.A02 = i3;
        oldestSample.A00 = f3;
        this.A05.add(oldestSample);
        this.A03 += i3;
        while (this.A03 > this.A04) {
            int excessWeight = this.A03 - this.A04;
            C8155IE c8155ie = this.A05.get(0);
            if (c8155ie.A02 <= excessWeight) {
                this.A03 -= c8155ie.A02;
                this.A05.remove(0);
                if (this.A02 < 5) {
                    C8155IE[] c8155ieArr2 = this.A06;
                    int excessWeight2 = this.A02;
                    this.A02 = excessWeight2 + 1;
                    c8155ieArr2[excessWeight2] = c8155ie;
                }
            } else {
                c8155ie.A02 -= excessWeight;
                this.A03 -= excessWeight;
            }
        }
    }
}
