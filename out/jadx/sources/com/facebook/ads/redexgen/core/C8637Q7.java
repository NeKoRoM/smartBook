package com.facebook.ads.redexgen.core;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Q7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8637Q7 extends LinearLayout {
    public LinearLayout A00;
    public String A01;
    public boolean A02;
    public final int A03;
    public final C9237Zs A04;
    public final C8536OU A05;
    public final C8542Oa A06;
    public static String[] A07 = {"mO6OCzz183u1Bigulq5KeRnnu3UhUErY", "M8wuVwCqg47swjluxOTBwYkXCALJOS1f", "isO3a6yeUrEqJHaKmCFaV", "J8y0fQZRtVpgz1Itec1cmA3ue79eN13N", "z6IigVxY2j2waSprQRCf4749VcxJv5uz", "GG3OTiE6t7MwpY", "UBA0QA1YjTXejDlGkh9vREu7YbW4o1hK", "iNB15eFG13fee2"};
    public static final int A0A = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A0B = (int) (AbstractC8345LP.A02 * 32.0f);
    public static final int A0C = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A09 = (int) (AbstractC8345LP.A02 * 4.0f);
    public static final int A08 = (int) (AbstractC8345LP.A02 * 72.0f);

    public C8637Q7(C8635Q5 c8635q5) {
        super(c8635q5.A08);
        this.A02 = false;
        this.A01 = "";
        this.A04 = c8635q5.A08;
        this.A05 = new C8536OU(this.A04);
        this.A06 = new C8542Oa(this.A04, c8635q5.A01, true, false, true);
        this.A03 = c8635q5.A00;
        this.A02 = c8635q5.A05;
        this.A01 = c8635q5.A04;
        A03(c8635q5);
    }

    public /* synthetic */ C8637Q7(C8635Q5 c8635q5, C8858Th c8858Th) {
        this(c8635q5);
    }

    private void A00() {
        A01(this.A05, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);
        A01(this.A06, 170);
        if (this.A00 != null) {
            A01(this.A00, 190);
        }
    }

    private void A01(View view, int i3) {
        view.setTranslationY(i3);
        view.setScaleY(0.75f);
        view.setScaleX(0.75f);
        view.animate().translationYBy(-i3).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    private void A02(C8635Q5 c8635q5) {
        if (!TextUtils.isEmpty(c8635q5.A03)) {
            this.A00 = new LinearLayout(getContext());
            this.A00.setGravity(17);
            int i3 = A0C / 2;
            if (this.A02) {
                i3 = 0;
            }
            LinearLayout linearLayout = this.A00;
            int i4 = A0C;
            int i5 = A0C;
            int marginTop = A0C;
            linearLayout.setPadding(i4, i3, i5, marginTop / 2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, i3, 0, 0);
            TextView textView = new TextView(getContext());
            textView.setTextColor(-1);
            AbstractC8385M3.A0Y(textView, false, 16);
            textView.setText(c8635q5.A03);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            ImageView imageView = new ImageView(getContext());
            new AsyncTaskC8926Un(imageView, this.A04).A04().A07(c8635q5.A02);
            int i6 = A0A;
            int marginTop2 = A0A;
            LinearLayout.LayoutParams informativeContainerParams = new LinearLayout.LayoutParams(i6, marginTop2);
            int marginTop3 = A0C;
            informativeContainerParams.setMargins(0, 0, marginTop3 / 2, 0);
            if (this.A02) {
                C8530OO c8530oo = new C8530OO(getContext(), 0, -1, EnumC8393MB.PLAYABLE_ICON);
                c8530oo.setLayoutParams(new LinearLayout.LayoutParams(A0B, A0B));
                this.A00.addView(c8530oo);
            } else {
                this.A00.addView(imageView, informativeContainerParams);
                this.A00.addView(textView, layoutParams2);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(100.0f);
                gradientDrawable.setColor(469762047);
                AbstractC8385M3.A0S(this.A00, gradientDrawable);
            }
            View view = this.A00;
            String[] strArr = A07;
            String str = strArr[5];
            String str2 = strArr[7];
            int length = str.length();
            int marginTop4 = str2.length();
            if (length != marginTop4) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[0] = "6JdK2pyeEPUWkfGuYxPy07w26kgdYt9J";
            strArr2[1] = "5VEwQONd4c8VI19uC0Ib5tVL9YvIxUH6";
            addView(view, layoutParams);
        }
    }

    private void A03(C8635Q5 c8635q5) {
        AbstractC8385M3.A0M(this.A05, 0);
        this.A05.setRadius(50);
        if (!this.A02) {
            if (c8635q5.A06.A00() == EnumC71511K.A05) {
                this.A05.setFullCircleCorners(true);
            } else {
                C8536OU c8536ou = this.A05;
                int i3 = A09;
                String[] strArr = A07;
                if (strArr[5].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                A07[2] = "avcxrBXnTsgV2I5Ie1k2l";
                c8536ou.setRadius(i3);
            }
        } else {
            this.A05.setRadius(A09);
        }
        new AsyncTaskC8926Un(this.A05, this.A04).A04().A07(c8635q5.A07.A01());
        this.A06.A03(c8635q5.A06.A08(), c8635q5.A07.A03(), null, false, true);
        if (!this.A02) {
            this.A06.getDescriptionTextView().setAlpha(0.8f);
        } else {
            this.A06.getDescriptionTextView().setText(this.A01);
        }
        this.A06.setAlignment(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A0C, 0, A0C / 2);
        View view = this.A05;
        ViewGroup.LayoutParams titleAndDescriptionParams = new LinearLayout.LayoutParams(A08, A08);
        addView(view, titleAndDescriptionParams);
        addView(this.A06, layoutParams);
        A02(c8635q5);
        AbstractC8385M3.A0M(this, -14473425);
        setGravity(17);
        setOrientation(1);
    }

    public final void A04(InterfaceC8636Q6 interfaceC8636Q6) {
        A00();
        postDelayed(new C8858Th(this, interfaceC8636Q6), this.A03);
    }
}
