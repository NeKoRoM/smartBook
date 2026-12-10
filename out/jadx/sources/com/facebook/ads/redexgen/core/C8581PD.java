package com.facebook.ads.redexgen.core;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.PD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8581PD extends FrameLayout {
    public final int A00;
    public final RelativeLayout A01;
    public final ViewOnClickListenerC8921Ui A02;
    public static final int A05 = (int) (AbstractC8345LP.A02 * 36.0f);
    public static final int A06 = (int) (AbstractC8345LP.A02 * 36.0f);
    public static final int A03 = (int) (AbstractC8345LP.A02 * 23.0f);
    public static final int A04 = (int) (AbstractC8345LP.A02 * 3.0f);
    public static final int A07 = (int) (AbstractC8345LP.A02 * 4.0f);

    public C8581PD(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, C8738Rk c8738Rk, C8377Lv c8377Lv, C71551O c71551o, InterfaceC8522OG interfaceC8522OG) {
        super(c9237Zs);
        this.A00 = c71551o.A08(true);
        this.A01 = new RelativeLayout(c9237Zs);
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        this.A01.setClickable(false);
        A01(c9237Zs, abstractC9379cD.A1P().A0G().A04());
        this.A02 = new ViewOnClickListenerC8921Ui(c9237Zs, abstractC9379cD.A0Y(), (C71551O) null, interfaceC8208J7, interfaceC8409MR, c8738Rk, c8377Lv, abstractC9379cD.A1Q());
        this.A02.setCta(abstractC9379cD.A1P().A0G(), abstractC9379cD.A1U(), new HashMap(), interfaceC8522OG);
        this.A02.setIsInAppBrowser(true);
        FrameLayout.LayoutParams ctaButtonParams = new FrameLayout.LayoutParams(-1, -1);
        addView(this.A02, ctaButtonParams);
    }

    private void A00(C9237Zs c9237Zs, View view) {
        ImageView imageView = new ImageView(c9237Zs);
        imageView.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.MINIMIZE_ARROW));
        imageView.setRotation(180.0f);
        imageView.setClickable(false);
        imageView.setColorFilter(this.A00);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A03, A03);
        imageView.setPadding(A04, A04, A04, A04);
        layoutParams.addRule(2, view.getId());
        layoutParams.addRule(14);
        this.A01.addView(imageView, layoutParams);
    }

    private void A01(C9237Zs c9237Zs, String str) {
        Button button = new Button(c9237Zs);
        AbstractC8385M3.A0K(button);
        button.setPadding(A06, 0, A06, 0);
        button.setText(str.toUpperCase(Locale.getDefault()));
        button.setTextSize(14.0f);
        button.setTypeface(Typeface.defaultFromStyle(1));
        AbstractC8385M3.A0O(button, this.A00, A07);
        button.setTextColor(-16777216);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A05);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(button, ctaParams);
        A00(c9237Zs, button);
    }

    public final void A02(String str) {
        this.A02.A09(str);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(AbstractC9379cD abstractC9379cD, AbstractC8408MQ abstractC8408MQ) {
        this.A02.A0A(abstractC9379cD, abstractC8408MQ);
    }
}
