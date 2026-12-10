package com.facebook.ads.redexgen.core;

import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mt */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8437Mt extends LinearLayout {
    public static final int A03 = (int) (AbstractC8345LP.A02 * 10.0f);
    public static final int A04 = (int) (AbstractC8345LP.A02 * 24.0f);
    public final ImageView A00;
    public final C72212S A01;
    public final C9237Zs A02;

    public C8437Mt(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A02 = c9237Zs;
        this.A01 = AbstractC72222T.A00(c9237Zs.A01());
        this.A00 = new ImageView(c9237Zs);
        A02();
    }

    private void A02() {
        A03(this.A00, EnumC8393MB.REDESIGN_INFO_ICON);
        setPadding(A03, A03 / 3, A03, A03 / 3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A04, A04);
        layoutParams.gravity = 16;
        addView(this.A00, layoutParams);
    }

    public static void A03(ImageView imageView, EnumC8393MB enumC8393MB) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(AbstractC8394MC.A01(enumC8393MB));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(C71661Z c71661z, String str, C8216JF c8216jf, InterfaceC8409MR interfaceC8409MR) {
        setOnClickListener(new ViewOnClickListenerC8436Ms(this, c8216jf, interfaceC8409MR, str, c71661z));
    }

    public void setIconColors(int i3) {
        this.A00.setColorFilter(i3);
    }
}
