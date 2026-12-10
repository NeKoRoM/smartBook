package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ud */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8916Ud extends AbstractC8550Oi implements InterfaceC8339LJ {
    public static byte[] A08;
    public static String[] A09 = {"OqBcBxPX2ZziMc2IT6MCTLtQAfN", "zbHyi1ztTRv4YAmmT0P0cBLwkAbgbibY", "SGCBgG4YDDdHsd7wreTLkUhlfmq", "6SoBxKZAX5xZewPuDXqUB5F5Zi6ZkxRk", "Ec2XCBDA1LqSXAKcLbhR3N0Z6X2H9u1y", "7uWZE4LuLIesc8VJARyN", "MrB", "uRKWJ0Ox"};
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public C8646QG A00;
    public C8440Mw A01;
    public C8391M9 A02;
    public final AbstractC9379cD A03;
    public final C71461F A04;
    public final InterfaceC8409MR A05;
    public final AbstractC8520OE A06;
    public final C8341LL A07;

    public static String A0E(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0F() {
        A08 = new byte[]{-53, -41, -43, -106, -50, -55, -53, -51, -54, -41, -41, -45, -106, -55, -52, -37, -106, -47, -42, -36, -51, -38, -37, -36, -47, -36, -47, -55, -44, -106, -53, -44, -47, -53, -45, -51, -52, 75, 62, 80, 58, 75, 61, 62, 61, 56, 79, 66, 61, 62, 72};
    }

    static {
        A0F();
        A0D = (int) (AbstractC8345LP.A02 * 48.0f);
        A0H = (int) (AbstractC8345LP.A02 * 16.0f);
        A0A = (int) (AbstractC8345LP.A02 * 4.0f);
        A0G = (int) (AbstractC8345LP.A02 * 44.0f);
        A0E = (int) (AbstractC8345LP.A02 * 8.0f);
        A0F = (int) (AbstractC8345LP.A02 * 12.0f);
        A0J = (int) (AbstractC8345LP.A02 * 12.0f);
        A0I = (int) (AbstractC8345LP.A02 * 26.0f);
        A0B = AbstractC72442p.A01(-1, 77);
        A0C = AbstractC72442p.A01(A0B, 90);
    }

    public AbstractC8916Ud(C8554Om c8554Om, boolean z2) {
        super(c8554Om, z2);
        this.A03 = c8554Om.A04();
        this.A07 = C8341LL.A01(c8554Om.A05(), this.A03, this);
        this.A04 = this.A03.A1P();
        this.A06 = A0D(c8554Om);
        AbstractC8408MQ abstractC8408MQA09 = c8554Om.A09();
        this.A05 = c8554Om.A0A();
        if (abstractC8408MQA09 != null) {
            abstractC8408MQA09.setLayoutParams(new RelativeLayout.LayoutParams(-1, abstractC8408MQA09.getToolbarHeight()));
            abstractC8408MQA09.setPageDetailsVisible(false);
        }
    }

    private C8917Ue A0D(C8554Om c8554Om) {
        String strA0E;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (c8554Om.A04().A0c().equals(A0E(37, 14, 119))) {
            EnumC8687Qv enumC8687Qv = EnumC8687Qv.A04;
            String[] strArr = A09;
            if (strArr[0].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A09;
            strArr2[0] = "eRJAPgCpAEYp4zRftRyvsFNgmAI";
            strArr2[2] = "a3ElzwSjsaXIXOeEqc2Ptae8pO7";
            strA0E = enumC8687Qv.A03();
        } else {
            strA0E = A0E(0, 37, 6);
        }
        C8917Ue c8917Ue = new C8917Ue(c8554Om.A05(), A0D, this.A04.A0F().A00() == EnumC71511K.A05, getColors(), this.A04.A0G().A06(), strA0E, c8554Om.A06(), c8554Om.A0A(), c8554Om.A0C(), c8554Om.A08(), c8554Om.A04());
        c8917Ue.getCTAButton().getCtaActionHelper().A04(this.A03);
        c8917Ue.getCTAButton().setCreativeAsCtaLoggingHelper(this.A07);
        this.A02 = new C8391M9(c8917Ue, CommonGatewayClient.CODE_400, 100, 0);
        AbstractC8385M3.A0K(c8917Ue);
        c8917Ue.A0D(c8554Om.A00());
        if (C8187Im.A12(c8554Om.A05())) {
            c8917Ue.A0C();
            if (c8554Om.A09() != null) {
                c8554Om.A09().setCTAClickListener(getCtaButton());
            }
        }
        addView(c8917Ue, layoutParams);
        c8917Ue.getCTAButton().A0A(this.A03, c8554Om.A09());
        return c8917Ue;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public void A0v() {
        super.A0v();
        if (this.A03 != null && this.A03.A1P().A0I() != null) {
            AbstractC8332LC.A06(super.A06.A05().A01(), this.A03.A1P().A0I());
        }
        this.A07.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public void A10(C71461F c71461f, String str, double d3, Bundle bundle) {
        super.A10(c71461f, str, d3, bundle);
        this.A06.setInfo(c71461f.A0F(), c71461f.A0G(), str, this.A03.A1S().A01(), super.A06.A07(), null);
    }

    public final int A13(AbstractC8408MQ abstractC8408MQ) {
        return abstractC8408MQ == null ? AbstractC8408MQ.A00 : abstractC8408MQ.getToolbarHeight();
    }

    public void A14() {
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout != null) {
            this.A00 = new C8646QG(true);
            if (this.A01 != null) {
                this.A00.A0I(this.A01);
            }
            C71551O c71551oA01 = this.A03.A1O().A01();
            this.A00.A0I(new C8438Mu(getAdDetailsView().getCTAButton(), 300, -1, c71551oA01.A09(true)));
            Drawable drawableA08 = AbstractC8385M3.A08(A0B, A0C, A0A);
            Drawable startDrawable = AbstractC8385M3.A05(c71551oA01.A08(true), A0A);
            this.A00.A0I(new C8441Mx(getAdDetailsView().getCTAButton(), 300, drawableA08, startDrawable));
            this.A00.A0I(new C8439Mv(expandableLayout, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, false));
            this.A00.A0H(2300);
        }
    }

    public final void A15() {
        LinearLayout linearLayout = new LinearLayout(super.A06.A05());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(super.A06.A05());
        textView.setText(super.A06.A04().A0g());
        textView.setTextColor(-1);
        AbstractC8385M3.A0Y(textView, false, 15);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(A0H, A0H, A0H, A0H);
        textView.setGravity(1);
        textView.setLayoutParams(layoutParams2);
        C8530OO c8530oo = new C8530OO(super.A06.A05(), 0, -13524404, EnumC8393MB.REWARD_GRANTED_ICON);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(A0D, A0D);
        layoutParams3.gravity = 17;
        c8530oo.setLayoutParams(layoutParams3);
        linearLayout.addView(c8530oo);
        linearLayout.addView(textView);
        addView(linearLayout);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8339LJ
    public final void ACa() {
        this.A05.A4P(getAdDataBundle().A0Y());
    }

    public AbstractC9379cD getAdDataBundle() {
        return this.A03;
    }

    public C8391M9 getAdDetailsAnimation() {
        return this.A02;
    }

    public AbstractC8520OE getAdDetailsView() {
        return this.A06;
    }

    public C71461F getAdInfo() {
        return this.A04;
    }

    public C8646QG getAnimationPlugin() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getAdDetailsView().A0D(configuration.orientation);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout != null && z2 && this.A01 == null) {
            this.A01 = new C8440Mw(expandableLayout, 300, expandableLayout.getHeight(), 0);
            this.A00.A0I(this.A01);
            this.A00.A0G();
        }
    }
}
