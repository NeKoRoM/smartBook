package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.exoplayer2.common.base.Ascii;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Um */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8925Um extends AbstractC72332e {
    public static byte[] A07;
    public static String[] A08 = {"YL1yLKFo15UZj59z8sTirpPX5rRsAE8", "O", "O6aHciR8nIcXgMvSQpLVacnv7HWgT320", "WCwGMxKVAM83NNo23MC3P4tNfApW0jy", "jLj4WTNtvai9N9Pzwov0sYarXBGRxB6J", "t8UiaIyNKCcrJZePb4XsdzT37H29Zzi", "ckjPU6sQ4thPoQS3sFeS4HnUH", ""};
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public final LinearLayout A00;
    public final RelativeLayout A01;
    public final AbstractC9379cD A02;
    public final C9237Zs A03;
    public final InterfaceC8208J7 A04;
    public final C8377Lv A05;
    public final InterfaceC8409MR A06;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 65);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A05() {
        RelativeLayout relativeLayout = new RelativeLayout(this.A03);
        C8536OU c8536ou = new C8536OU(this.A03);
        new AsyncTaskC8926Un(c8536ou, this.A03).A05(A0D, A0D).A07(this.A02.A1S().A01());
        c8536ou.setFullCircleCorners(true);
        AbstractC8385M3.A0M(c8536ou, 0);
        AbstractC8385M3.A0K(c8536ou);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A0D, A0D);
        layoutParams.setMargins(A0C, A0C, A0C, A0C);
        layoutParams.addRule(14);
        relativeLayout.addView(c8536ou, layoutParams);
        TextView textView = new TextView(this.A03);
        AbstractC8385M3.A0K(textView);
        textView.setTextColor(this.A02.A1O().A01().A06(true));
        textView.setText(this.A02.A1P().A0F().A08());
        textView.setGravity(17);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(3, c8536ou.getId());
        relativeLayout.addView(textView, layoutParams2);
        LinearLayout linearLayout = new LinearLayout(this.A03);
        AbstractC8385M3.A0K(linearLayout);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(A0C, 0, A0C, A0C);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, textView.getId());
        relativeLayout.addView(linearLayout, layoutParams3);
        C8538OW c8538ow = new C8538OW(this.A03, A0B, 5, A0A, -1);
        c8538ow.setGravity(16);
        linearLayout.addView(c8538ow, new LinearLayout.LayoutParams(-2, -1));
        TextView textView2 = new TextView(this.A03);
        textView2.setTextColor(this.A02.A1O().A01().A06(true));
        textView2.setGravity(16);
        textView2.setIncludeFontPadding(false);
        AbstractC8385M3.A0Y(textView2, false, 14);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams4.leftMargin = A09;
        linearLayout.addView(textView2, layoutParams4);
        if (TextUtils.isEmpty(this.A02.A1P().A0F().A05())) {
            String[] strArr = A08;
            if (strArr[3].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[4] = "pDxc6WlcrgExZnzDlKhHZoNjTSnAqRc0";
            strArr2[2] = "JfppCwNpdT1PFGKwLRSAK2lJbowaAIWW";
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            c8538ow.setRating(Float.parseFloat(this.A02.A1P().A0F().A05()));
            if (this.A02.A1P().A0F().A04() != null) {
                textView2.setText(A03(0, 1, 116) + NumberFormat.getNumberInstance().format(Integer.parseInt(this.A02.A1P().A0F().A04())) + A03(1, 1, 1));
            }
        }
        TextView textView3 = new TextView(this.A03);
        textView3.setTextColor(this.A02.A1O().A01().A06(true));
        textView3.setText(this.A02.A1P().A0F().A02());
        textView3.setGravity(17);
        textView3.setPadding(A0C, A0C, A0C, A0C);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, linearLayout.getId());
        relativeLayout.addView(textView3, layoutParams5);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 4;
        layoutParams6.weight = 0.8f;
        this.A00.addView(relativeLayout, layoutParams6);
    }

    public static void A06() {
        A07 = new byte[]{Ascii.f52484GS, 105};
    }

    static {
        A06();
        A0C = (int) (AbstractC72332e.A08 * 12.0f);
        A0D = (int) (AbstractC72332e.A08 * 84.0f);
        A0B = (int) (AbstractC72332e.A08 * 14.0f);
        A09 = (int) (AbstractC72332e.A08 * 8.0f);
        A0A = AbstractC72442p.A01(-1, 77);
    }

    public C8925Um(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR) {
        super(c9237Zs);
        this.A05 = new C8377Lv();
        this.A03 = c9237Zs;
        this.A02 = abstractC9379cD;
        this.A04 = interfaceC8208J7;
        this.A06 = interfaceC8409MR;
        this.A05.A05();
        setRadius(20.0f);
        setMaxCardElevation(75.0f);
        this.A01 = new RelativeLayout(c9237Zs);
        AbstractC8543Ob.A00(c9237Zs, this.A01, abstractC9379cD.A1P().A0E().A07());
        this.A00 = new LinearLayout(this.A03);
        this.A00.setOrientation(1);
        A05();
        A04();
        this.A01.addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
    }

    private void A04() {
        ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui = new ViewOnClickListenerC8921Ui(this.A03, EnumC8687Qv.A04.A03(), this.A02.A1O().A01(), this.A02.A1P().A0G().A06(), this.A04, this.A06, null, this.A05, this.A02.A1Q());
        viewOnClickListenerC8921Ui.setViewShowsOverMedia(true);
        AbstractC8385M3.A0G(1001, viewOnClickListenerC8921Ui);
        viewOnClickListenerC8921Ui.setCta(this.A02.A1P().A0G(), this.A02.A1U(), new HashMap(), null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        viewOnClickListenerC8921Ui.setPadding(A0C, A0C, A0C, A0C);
        layoutParams.setMargins(A0C, A0C, A0C, A0C * 2);
        this.A00.addView(viewOnClickListenerC8921Ui, layoutParams);
    }
}
