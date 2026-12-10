package com.facebook.ads.redexgen.core;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8462NI extends LinearLayout {
    public boolean A00;
    public final ImageView A01;
    public final TextView A02;
    public static final int A04 = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A05 = (int) (AbstractC8345LP.A02 * 12.0f);
    public static final int A06 = (int) (AbstractC8345LP.A02 * 12.0f);
    public static final int A03 = (int) (AbstractC8345LP.A02 * 16.0f);

    public C8462NI(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A00 = false;
        setOrientation(0);
        setPadding(A04, A05, A04, A05);
        this.A01 = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A03, A03);
        layoutParams.gravity = 17;
        this.A02 = new TextView(getContext());
        ViewGroup.LayoutParams textViewParams = new LinearLayout.LayoutParams(-2, -2);
        addView(this.A01, layoutParams);
        addView(this.A02, textViewParams);
        A00();
    }

    private void A00() {
        int textColor;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(this.A00 ? -13272859 : -1315344);
        gradientDrawable.setCornerRadius(50.0f);
        AbstractC8385M3.A0S(this, gradientDrawable);
        AbstractC8385M3.A0Y(this.A02, false, 14);
        if (this.A00) {
            textColor = -1;
        } else {
            textColor = -10459280;
        }
        this.A02.setTextColor(textColor);
        this.A01.setColorFilter(textColor);
    }

    public final void A01() {
        setSelected(!this.A00);
    }

    public void setData(String str, EnumC8393MB enumC8393MB) {
        this.A02.setText(str);
        if (enumC8393MB != null) {
            this.A01.setImageBitmap(AbstractC8394MC.A01(enumC8393MB));
            this.A01.setVisibility(0);
            this.A02.setPadding(A06, 0, 0, 0);
        } else {
            this.A01.setVisibility(8);
            this.A02.setPadding(0, 0, 0, 0);
        }
        A00();
    }

    @Override // android.view.View
    public void setSelected(boolean z2) {
        this.A00 = z2;
        A00();
    }
}
