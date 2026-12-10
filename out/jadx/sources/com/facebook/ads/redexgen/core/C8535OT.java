package com.facebook.ads.redexgen.core;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8535OT extends LinearLayout {
    public int A00;
    public List<GradientDrawable> A01;
    public final int A02;
    public final int A03;
    public final int A04;

    public C8535OT(C9237Zs c9237Zs, C71551O c71551o, int i3) {
        super(c9237Zs);
        this.A00 = -1;
        setOrientation(0);
        setGravity(17);
        float f3 = AbstractC8345LP.A02;
        int i4 = (int) (8.0f * f3);
        int i5 = (int) (6.0f * f3);
        this.A02 = (int) (1.0f * f3);
        this.A04 = c71551o.A04(false);
        this.A03 = AbstractC72442p.A01(this.A04, 128);
        this.A01 = new ArrayList();
        for (int margin = 0; margin < i3; margin++) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setSize(i4, i4);
            gradientDrawable.setStroke(this.A02, 0);
            ImageView imageView = new ImageView(c9237Zs);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, i5, 0);
            layoutParams.gravity = 17;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageDrawable(gradientDrawable);
            this.A01.add(gradientDrawable);
            addView(imageView);
        }
        A00(0);
    }

    public final void A00(int i3) {
        int i4;
        int borderColor;
        if (this.A00 == i3) {
            return;
        }
        this.A00 = i3;
        for (int i5 = 0; i5 < i; i5++) {
            if (i5 == i3) {
                i4 = this.A04;
                borderColor = this.A04;
            } else {
                i4 = this.A03;
                borderColor = 0;
            }
            GradientDrawable gradientDrawable = this.A01.get(i5);
            int i6 = this.A02;
            gradientDrawable.setStroke(i6, borderColor);
            this.A01.get(i5).setColor(i4);
            this.A01.get(i5).invalidateSelf();
        }
    }
}
