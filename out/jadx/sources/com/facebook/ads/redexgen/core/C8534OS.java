package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.RewardData;
import com.mbridge.msdk.mbbid.out.BidResponsed;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8534OS extends FrameLayout {
    public static String[] A07 = {"Q8PK8a4jCXFMgXydViX", "2t", "0mtDJDWqZSrfiocTEOLDLA", "JwyFxt7bdt7eCUIm0ln", "fPboxvDBMmOISakSS", "MBnzPw5d2FxZEvBrnzM1TlMBrMh4WSuO", "jLpHRmCuYtO7UfmYbZzhe3ed5a74x24O", "3APcS373YHqcuLzV9G"};
    public AbstractC8408MQ A00;
    public final AbstractC9379cD A01;
    public final C9237Zs A02;
    public final InterfaceC8409MR A03;
    public final InterfaceC8533OR A04;
    public final C8822T7 A05;
    public final View[] A06;

    public C8534OS(C8554Om c8554Om, AbstractC9379cD abstractC9379cD, C8822T7 c8822t7, InterfaceC8409MR interfaceC8409MR, InterfaceC8533OR interfaceC8533OR, View... viewArr) {
        this(c8554Om.A05(), c8554Om.A09(), abstractC9379cD, c8822t7, interfaceC8409MR, interfaceC8533OR, viewArr);
    }

    public C8534OS(C8554Om c8554Om, AbstractC9379cD abstractC9379cD, C8822T7 c8822t7, C8449N5 c8449n5, AbstractC8520OE abstractC8520OE, InterfaceC8409MR interfaceC8409MR, InterfaceC8533OR interfaceC8533OR) {
        this(c8554Om, abstractC9379cD, c8822t7, interfaceC8409MR, interfaceC8533OR, c8449n5, abstractC8520OE);
    }

    public C8534OS(C9237Zs c9237Zs, AbstractC8408MQ abstractC8408MQ, AbstractC9379cD abstractC9379cD, C8822T7 c8822t7, InterfaceC8409MR interfaceC8409MR, InterfaceC8533OR interfaceC8533OR, View... viewArr) {
        super(c9237Zs);
        this.A02 = c9237Zs;
        this.A00 = abstractC8408MQ;
        this.A01 = abstractC9379cD;
        this.A06 = viewArr;
        this.A03 = interfaceC8409MR;
        this.A05 = c8822t7;
        this.A04 = interfaceC8533OR;
        A03();
    }

    private void A03() {
        String title;
        RewardData rewardDataA0W = this.A01.A0W();
        if (rewardDataA0W == null) {
            title = this.A01.A1R().A05();
        } else {
            title = this.A01.A1R().A06(rewardDataA0W.getCurrency(), rewardDataA0W.getQuantity());
        }
        C8431Mn c8431Mn = new C8431Mn(this.A02, -1, -16777216, title, null, this.A01.A1R().A04(), this.A01.A1R().A03(), AbstractC8394MC.A01(EnumC8393MB.REWARD_ICON));
        c8431Mn.A02.setOnClickListener(new ViewOnClickListenerC8531OP(this));
        c8431Mn.A01.setOnClickListener(new ViewOnClickListenerC8532OQ(this));
        addView(c8431Mn, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (this.A05 != null) {
            this.A05.A0a(EnumC8679Qn.A07);
        }
        this.A04.AB7();
        if (!this.A01.A1P().A0Q()) {
            this.A01.A1X(this.A03);
        }
    }

    public final void A07(ViewGroup viewGroup) {
        if (this.A05 != null && !this.A05.A0k()) {
            this.A05.A0f(false, false, 11);
            String[] strArr = A07;
            if (strArr[0].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[4] = "1Ran1dt8ESvXQPCOL";
            strArr2[1] = BidResponsed.KEY_WN;
            AbstractC8385M3.A0N(this.A05, 4);
        }
        if (this.A00 != null) {
            AbstractC8385M3.A0H(this.A00);
        }
        for (View view : this.A06) {
            view.clearAnimation();
            AbstractC8385M3.A0N(view, 4);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        viewGroup.addView(this, layoutParams);
        this.A04.ACd();
    }
}
