package com.facebook.ads.redexgen.core;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.MO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8406MO extends LinearLayout {
    public static byte[] A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public final ImageView A00;
    public final ImageView A01;
    public final C72212S A02;
    public final C9237Zs A03;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{103, 66};
    }

    static {
        A03();
        A08 = (int) (AbstractC8345LP.A02 * 50.0f);
        A05 = (int) (AbstractC8345LP.A02 * 10.0f);
        A06 = (int) (AbstractC8345LP.A02 * 20.0f);
        A09 = (int) (AbstractC8345LP.A02 * 4.0f);
        A07 = (int) (AbstractC8345LP.A02 * 12.0f);
    }

    public C8406MO(C9237Zs c9237Zs, int i3) {
        super(c9237Zs);
        this.A03 = c9237Zs;
        this.A02 = AbstractC72222T.A00(c9237Zs.A01());
        setOrientation(0);
        this.A00 = new ImageView(c9237Zs);
        this.A01 = new ImageView(c9237Zs);
        A04(i3);
    }

    private void A04(int i3) {
        EnumC8393MB enumC8393MB;
        A05(this.A00, EnumC8393MB.AD_CHOICES_ICON);
        if (i3 == 2) {
            setPadding(A05, A05 / 3, A05, A05 / 3);
            TextView textView = new TextView(this.A03);
            textView.setText(A02(0, 2, 80));
            textView.setTextColor(-1);
            textView.setPadding(0, A05 / 2, A05 / 2, A05 / 2);
            AbstractC8385M3.A0Y(textView, true, 13);
            LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(-2, -2);
            textViewParams.gravity = 16;
            addView(textView, textViewParams);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A07, A07);
            layoutParams.gravity = 16;
            addView(this.A00, layoutParams);
            return;
        }
        setPadding(A05, A05, A05, A05);
        if (i3 == 1) {
            enumC8393MB = EnumC8393MB.AN_INFO_ICON;
        } else {
            enumC8393MB = EnumC8393MB.DEFAULT_INFO_ICON;
        }
        A05(this.A01, enumC8393MB);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(A06, A06);
        layoutParams2.gravity = 17;
        addView(this.A01, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(A06, A06);
        layoutParams3.setMargins(A09, 0, 0, 0);
        layoutParams3.gravity = 17;
        addView(this.A00, layoutParams3);
    }

    public static void A05(ImageView imageView, EnumC8393MB enumC8393MB) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(AbstractC8394MC.A01(enumC8393MB));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(C71661Z c71661z, String str, C8216JF c8216jf, InterfaceC8409MR interfaceC8409MR) {
        setOnClickListener(new ViewOnClickListenerC8405MN(this, c8216jf, interfaceC8409MR, str, c71661z));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(A08);
        gradientDrawable.setColor(i3);
        AbstractC8385M3.A0S(this, gradientDrawable);
    }

    public void setIconColors(int i3) {
        this.A00.setColorFilter(i3);
        this.A01.setColorFilter(i3);
    }
}
