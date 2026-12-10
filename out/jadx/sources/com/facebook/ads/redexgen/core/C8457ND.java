package com.facebook.ads.redexgen.core;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ND */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8457ND extends RelativeLayout {
    public final int A00;
    public final int A01;
    public final C72212S A02;
    public final C9237Zs A03;
    public final InterfaceC8460NG A04;
    public final boolean A05;
    public static final int A09 = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A0A = (int) (AbstractC8345LP.A02 * 8.0f);
    public static final int A0D = (int) (AbstractC8345LP.A02 * 44.0f);
    public static final int A08 = (int) (AbstractC8345LP.A02 * 10.0f);
    public static final int A07 = A09 - A08;
    public static final int A0E = (int) (AbstractC8345LP.A02 * 75.0f);
    public static final int A0B = (int) (AbstractC8345LP.A02 * 25.0f);
    public static final int A0F = (int) (AbstractC8345LP.A02 * 45.0f);
    public static final int A0C = (int) (AbstractC8345LP.A02 * 15.0f);
    public static final int A06 = (int) (AbstractC8345LP.A02 * 16.0f);

    public C8457ND(C8456NC c8456nc) {
        super(c8456nc.A0C);
        this.A03 = c8456nc.A0C;
        this.A02 = AbstractC72222T.A00(this.A03.A01());
        this.A04 = c8456nc.A02;
        this.A01 = c8456nc.A0B ? A0E : A0F;
        this.A00 = c8456nc.A0B ? A0B : A0C;
        this.A05 = c8456nc.A07;
        setFocusable(true);
        View viewA01 = A01(c8456nc);
        View viewA00 = A00(c8456nc);
        View footerView = getFooterView();
        AbstractC8385M3.A0K(viewA01);
        AbstractC8385M3.A0K(viewA00);
        AbstractC8385M3.A0K(footerView);
        RelativeLayout.LayoutParams contentParams = new RelativeLayout.LayoutParams(-1, -2);
        contentParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        layoutParams.addRule(3, viewA01.getId());
        layoutParams.addRule(2, footerView.getId());
        RelativeLayout.LayoutParams footerParams = new RelativeLayout.LayoutParams(-1, -2);
        footerParams.addRule(12);
        footerParams.setMargins(A09, 0, A09, A09);
        addView(viewA01, contentParams);
        addView(viewA00, layoutParams);
        addView(footerView, footerParams);
        footerView.setVisibility(c8456nc.A08 ? 0 : 8);
    }

    public /* synthetic */ C8457ND(C8456NC c8456nc, ViewOnClickListenerC8454NA viewOnClickListenerC8454NA) {
        this(c8456nc);
    }

    private View A00(C8456NC c8456nc) {
        ImageView imageView = new ImageView(getContext());
        imageView.setPadding(this.A00, this.A00, this.A00, this.A00);
        imageView.setImageBitmap(AbstractC8394MC.A01(c8456nc.A01));
        imageView.setColorFilter(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.A01, this.A01);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(c8456nc.A00);
        AbstractC8385M3.A0S(imageView, gradientDrawable);
        layoutParams.gravity = 17;
        layoutParams.setMargins(A09, 0, A09, A09);
        TextView subtitleView = new TextView(getContext());
        AbstractC8385M3.A0Y(subtitleView, true, 20);
        subtitleView.setTextColor(-14934495);
        subtitleView.setText(c8456nc.A06);
        subtitleView.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(A09, 0, A09, A09);
        TextView titleView = new TextView(getContext());
        AbstractC8385M3.A0Y(titleView, false, 16);
        titleView.setTextColor(-10459280);
        titleView.setText(c8456nc.A05);
        titleView.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(A09, 0, A09, A09);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(subtitleView, layoutParams2);
        linearLayout.addView(titleView, layoutParams3);
        if (c8456nc.A09) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(17);
            if (!TextUtils.isEmpty(c8456nc.A04)) {
                C8536OU c8536ou = new C8536OU(this.A03);
                LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(A0F, A0F);
                iconParams.setMargins(0, 0, A0A, 0);
                c8536ou.setFullCircleCorners(true);
                new AsyncTaskC8926Un(c8536ou, this.A03).A05(A0F, A0F).A07(c8456nc.A04);
                linearLayout2.addView(c8536ou, iconParams);
            }
            C8462NI c8462ni = new C8462NI(this.A03);
            c8462ni.setData(c8456nc.A03, EnumC8393MB.CHECKMARK);
            c8462ni.setSelected(true);
            linearLayout2.addView(c8462ni, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(linearLayout2);
        }
        return linearLayout;
    }

    private View A01(C8456NC c8456nc) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        if (c8456nc.A0A) {
            ImageView imageView = new ImageView(getContext());
            imageView.setPadding(A08, A08, A08, A08);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.CROSS));
            imageView.setOnClickListener(new ViewOnClickListenerC8454NA(this));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A0D, A0D);
            layoutParams.setMargins(A07, A07, A07, A07);
            linearLayout.addView(imageView, layoutParams);
        }
        return linearLayout;
    }

    private View getFooterView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.SETTINGS));
        imageView.setColorFilter(-13272859);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A06, A06);
        layoutParams.gravity = 17;
        TextView textView = new TextView(getContext());
        AbstractC8385M3.A0Y(textView, false, 16);
        textView.setTextColor(-13272859);
        textView.setPadding(A0A, A0A, A0A, A0A);
        textView.setText(this.A02.A0J());
        LinearLayout.LayoutParams settingsIconParams = new LinearLayout.LayoutParams(-2, -2);
        settingsIconParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setOnClickListener(new ViewOnClickListenerC8455NB(this));
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, settingsIconParams);
        return linearLayout;
    }
}
