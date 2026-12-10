package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeBannerAd;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8830TF extends LinearLayout implements InterfaceC8672Qg {
    public final NativeBannerAd A00;
    public final C9237Zs A01;
    public final ArrayList<View> A02;
    public static final int A04 = (int) (AbstractC8345LP.A02 * 42.0f);
    public static final int A03 = (int) (AbstractC8345LP.A02 * 48.0f);
    public static final int A05 = (int) (AbstractC8345LP.A02 * 54.0f);
    public static final int A07 = (int) (AbstractC8345LP.A02 * 4.0f);
    public static final int A06 = (int) (AbstractC8345LP.A02 * 8.0f);

    public C8830TF(C9237Zs c9237Zs, NativeBannerAd nativeBannerAd, C8233JW c8233jw, EnumC8234JX enumC8234JX, MediaView mediaView, AdOptionsView adOptionsView) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams ctaButtonParams;
        super(c9237Zs);
        this.A02 = new ArrayList<>();
        this.A00 = nativeBannerAd;
        this.A01 = c9237Zs;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int iA00 = A00(enumC8234JX);
        C8537OV c8537ov = new C8537OV(this.A01);
        c8537ov.setFullCircleCorners(true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iA00, iA00);
        layoutParams2.gravity = 16;
        c8537ov.addView(mediaView, new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(c8537ov, layoutParams2);
        C8669Qd c8669Qd = new C8669Qd(c9237Zs, this.A00, enumC8234JX, c8233jw, adOptionsView);
        c8669Qd.setPadding(A06, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 1.0f;
        layoutParams3.gravity = 16;
        linearLayout.addView(c8669Qd, layoutParams3);
        if (enumC8234JX == EnumC8234JX.A0A) {
            setPadding(A07, A07, A07, A07);
            setOrientation(0);
            layoutParams = new LinearLayout.LayoutParams(0, -1);
            ctaButtonParams = new LinearLayout.LayoutParams(-2, -1);
            linearLayout.setPadding(0, 0, A07, 0);
        } else {
            setPadding(A06, A06, A06, A06);
            setOrientation(1);
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
            ctaButtonParams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setPadding(0, 0, 0, A06);
        }
        layoutParams.weight = 1.0f;
        addView(linearLayout, layoutParams);
        TextView ctaButton = new TextView(getContext());
        ctaButton.setPadding(A06, A07, A06, A07);
        c8233jw.A05(ctaButton);
        ctaButton.setText(this.A00.getAdCallToAction());
        addView(ctaButton, ctaButtonParams);
        this.A02.add(mediaView);
        this.A02.add(ctaButton);
    }

    public static int A00(EnumC8234JX enumC8234JX) {
        switch (enumC8234JX) {
            case A0A:
                return A04;
            case A06:
                return A03;
            default:
                return A05;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8672Qg
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8672Qg
    public ArrayList<View> getViewsForInteraction() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8672Qg
    public final void unregisterView() {
        this.A00.unregisterView();
    }
}
