package com.facebook.ads.redexgen.core;

import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8538OW extends LinearLayout {
    public static final int A06 = (int) (AbstractC8345LP.A02 * 4.0f);
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final C9237Zs A04;
    public final C8539OX[] A05;

    public C8538OW(C9237Zs c9237Zs, int i3, int i4, int i5, int i6) {
        super(c9237Zs);
        this.A00 = A06;
        this.A04 = c9237Zs;
        setOrientation(0);
        this.A03 = i3;
        this.A01 = i5;
        this.A02 = i6;
        this.A05 = new C8539OX[i4];
        for (int i7 = 0; i7 < i4; i7++) {
            this.A05[i7] = A00();
            addView(this.A05[i7]);
        }
        A01();
    }

    private C8539OX A00() {
        C8539OX c8539ox = new C8539OX(this.A04, this.A01, this.A02);
        LinearLayout.LayoutParams starRatingViewParams = new LinearLayout.LayoutParams(this.A03, this.A03);
        starRatingViewParams.gravity = 16;
        c8539ox.setLayoutParams(starRatingViewParams);
        return c8539ox;
    }

    private void A01() {
        int i3 = 0;
        while (i3 < i) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.A05[i3].getLayoutParams();
            int i4 = i3 == 0 ? 0 : this.A00;
            layoutParams.leftMargin = i4;
            i3++;
        }
        requestLayout();
    }

    private void A02(float f3) {
        for (int i3 = 0; i3 < i; i3++) {
            float fillRatio = Math.min(1.0f, f3 - i3);
            if (fillRatio < 0.0f) {
                fillRatio = 0.0f;
            }
            this.A05[i3].setFillRatio(fillRatio);
        }
    }

    public void setItemSpacing(int i3) {
        this.A00 = i3;
        A01();
    }

    public void setRating(float f3) {
        A02(f3);
    }
}
