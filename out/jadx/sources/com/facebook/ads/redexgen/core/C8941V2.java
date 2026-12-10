package com.facebook.ads.redexgen.core;

import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.V2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8941V2 extends AbstractC8458NE {
    public static byte[] A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public final HorizontalScrollView A00;
    public final ImageView A01;
    public final LinearLayout A02;
    public final LinearLayout A03;
    public final C72212S A04;
    public final C9237Zs A05;

    public static String A0B(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 20);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A06 = new byte[]{3, 32, 34, 42, 3, 44, 47, 51, 37, 96, 1, 36, 96, Ascii.DC2, 37, 48, 47, 50, 52, 41, 46, 39};
    }

    static {
        A0C();
        A09 = (int) (AbstractC8345LP.A02 * 4.0f);
        A08 = (int) (AbstractC8345LP.A02 * 10.0f);
        A07 = (int) (AbstractC8345LP.A02 * 44.0f);
    }

    public C8941V2(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str) {
        super(c9237Zs, interfaceC8208J7, str);
        this.A05 = c9237Zs;
        this.A04 = AbstractC72222T.A00(c9237Zs.A01());
        this.A01 = new ImageView(getContext());
        this.A01.setPadding(A08, A08, A08, A08);
        this.A01.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.A01.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A07, A07);
        layoutParams.gravity = 16;
        this.A02 = new LinearLayout(getContext());
        this.A02.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 17;
        this.A00 = new HorizontalScrollView(getContext());
        this.A00.setHorizontalScrollBarEnabled(false);
        this.A00.setLayoutParams(layoutParams2);
        this.A00.addView(this.A02, layoutParams2);
        this.A03 = new LinearLayout(getContext());
        this.A03.setOrientation(0);
        AbstractC8385M3.A0M(this.A03, -218103809);
        this.A03.setMotionEventSplittingEnabled(false);
        this.A03.addView(this.A01, layoutParams);
        this.A03.addView(this.A00, layoutParams2);
        addView(this.A03, new FrameLayout.LayoutParams(-1, -1));
        this.A03.setClickable(true);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0L() {
        this.A01.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.CROSS));
        this.A01.setOnClickListener(new ViewOnClickListenerC8467NN(this));
        this.A01.setContentDescription(A0B(4, 18, 84));
        C8462NI c8462ni = new C8462NI(this.A05);
        c8462ni.setData(this.A04.A0H(), EnumC8393MB.HIDE_AD);
        c8462ni.setOnClickListener(new ViewOnClickListenerC8468NO(this, c8462ni));
        C8462NI c8462ni2 = new C8462NI(this.A05);
        c8462ni2.setData(this.A04.A0L(), EnumC8393MB.REPORT_AD);
        c8462ni2.setOnClickListener(new ViewOnClickListenerC8469NP(this, c8462ni2));
        C8462NI c8462ni3 = new C8462NI(this.A05);
        c8462ni3.setData(this.A04.A0M(), EnumC8393MB.AD_CHOICES_ICON);
        c8462ni3.setOnClickListener(new ViewOnClickListenerC8470NQ(this, c8462ni3));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A09, A09, A09);
        AbstractC8385M3.A0T(this.A03);
        this.A02.removeAllViews();
        this.A02.addView(c8462ni, layoutParams);
        this.A02.addView(c8462ni2, layoutParams);
        this.A02.addView(c8462ni3, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0M() {
        AbstractC8385M3.A0I(this);
        AbstractC8385M3.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0N(C72252W c72252w, EnumC72232U enumC72232U) {
        this.A01.setOnClickListener(null);
        TextView textView = new TextView(getContext());
        AbstractC8385M3.A0Y(textView, true, 14);
        textView.setText(this.A04.A0D());
        textView.setGravity(17);
        AbstractC8385M3.A0T(this.A03);
        this.A03.removeAllViews();
        this.A03.addView(textView, new LinearLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0O(C72252W c72252w, EnumC72232U enumC72232U) {
        AbstractC8385M3.A0T(this.A03);
        this.A01.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.BACK_ARROW));
        this.A01.setOnClickListener(new ViewOnClickListenerC8471NR(this));
        this.A01.setContentDescription(A0B(0, 4, 85));
        this.A02.removeAllViews();
        this.A00.fullScroll(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A09, A09, A09);
        for (C72252W c72252w2 : c72252w.A05()) {
            C8462NI c8462ni = new C8462NI(this.A05);
            c8462ni.setData(c72252w2.A04(), null);
            c8462ni.setOnClickListener(new ViewOnClickListenerC8472NS(this, c8462ni, c72252w2));
            this.A02.addView(c8462ni, layoutParams);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final boolean A0P() {
        return true;
    }
}
