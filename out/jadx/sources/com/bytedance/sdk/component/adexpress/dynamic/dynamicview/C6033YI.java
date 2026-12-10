package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.C6070eT;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YI */
/* JADX INFO: loaded from: classes9.dex */
public class C6033YI extends DSW implements InterfaceC6046tN {

    /* JADX INFO: renamed from: Sg */
    private boolean f64319Sg;
    private boolean YFl;
    private boolean aIu;

    public C6033YI(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(qsh.m57167nc().m57288Sg())) {
            dynamicRootView.setTimedown(this.qsH);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DSW, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        if (com.bytedance.sdk.component.adexpress.AlY.DSW.m56892Sg(this.pDU.getRenderRequest().AlY())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.f64347GA.m57167nc().m57288Sg())) {
            ((TextView) this.f64346EH).setText(String.valueOf((int) Double.parseDouble(this.YoT.m57116nc())));
            return true;
        }
        ((TextView) this.f64346EH).setText(((int) Double.parseDouble(this.YoT.m57116nc())) + "s");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN
    public void YFl(CharSequence charSequence, boolean z2, int i3, boolean z3) {
        if (z3 || this.aIu) {
            ((TextView) this.f64346EH).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z2 && this.pDU.getRenderRequest().YFl() && com.bytedance.sdk.component.adexpress.AlY.DSW.m56892Sg(this.pDU.getRenderRequest().AlY())) {
            if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                ((TextView) this.f64346EH).setText(i3 + "s");
            } else {
                ((TextView) this.f64346EH).setText(String.format(C6133qO.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), "tt_reward_full_skip"), Integer.valueOf(i3)));
            }
            this.YFl = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && !"open_ad".equals(this.pDU.getRenderRequest().AlY()) && this.pDU.getRenderRequest().YFl()) {
            this.aIu = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.f64347GA.m57167nc().m57288Sg())) {
            ((TextView) this.f64346EH).setText(charSequence);
            return;
        }
        ((TextView) this.f64346EH).setText(((Object) charSequence) + "s");
        this.f64319Sg = true;
        if (this.YFl) {
            CharSequence text = ((TextView) this.f64346EH).getText();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (C6070eT.m57344Sg(text != null ? text.toString() : "", this.YoT.m57123wN(), true)[0] + com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57120tN() + this.YoT.AlY())), this.qsH);
            layoutParams.gravity = 8388629;
            this.f64346EH.setLayoutParams(layoutParams);
            this.YFl = false;
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (TextUtils.isEmpty(((TextView) this.f64346EH).getText())) {
            setMeasuredDimension(0, this.qsH);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    /* JADX INFO: renamed from: vc */
    public void mo57309vc() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.f64347GA.m57167nc().m57288Sg()) && !TextUtils.equals("skip-with-time-countdown", this.f64347GA.m57167nc().m57288Sg())) {
            super.mo57309vc();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.DSW, this.qsH);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            layoutParams.leftMargin = this.NjR;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
