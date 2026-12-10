package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: loaded from: classes9.dex */
public class wXo extends DSW implements InterfaceC6046tN {

    /* JADX INFO: renamed from: Sg */
    private int f64356Sg;
    private int[] YFl;
    private int aIu;

    public wXo(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        dynamicRootView.setTimeOutListener(this);
    }

    private void YFl() {
        int iYFl = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57123wN());
        this.f64356Sg = ((this.qsH - iYFl) / 2) - this.YoT.YFl();
        this.aIu = 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DSW, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        ((TextView) this.f64346EH).setText("");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN
    @SuppressLint({"SetTextI18n"})
    public void YFl(CharSequence charSequence, boolean z2, int i3, boolean z3) {
        String strYFl = C6133qO.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), "tt_reward_screen_skip_tx");
        if (i3 == 0) {
            this.f64346EH.setVisibility(0);
            ((TextView) this.f64346EH).setText("| ".concat(String.valueOf(strYFl)));
            this.f64346EH.measure(-2, -2);
            this.YFl = new int[]{this.f64346EH.getMeasuredWidth() + 1, this.f64346EH.getMeasuredHeight()};
            View view = this.f64346EH;
            int[] iArr = this.YFl;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.f64346EH).setGravity(17);
            ((TextView) this.f64346EH).setIncludeFontPadding(false);
            YFl();
            this.f64346EH.setPadding(this.YoT.m57120tN(), this.f64356Sg, this.YoT.AlY(), this.aIu);
        }
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (TextUtils.isEmpty(((TextView) this.f64346EH).getText())) {
            setMeasuredDimension(0, this.qsH);
        } else {
            setMeasuredDimension(this.DSW, this.qsH);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    /* JADX INFO: renamed from: vc */
    public void mo57309vc() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.DSW, this.qsH);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
