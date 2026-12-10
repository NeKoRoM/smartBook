package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class dXO extends C6043vc implements InterfaceC6046tN {

    /* JADX INFO: renamed from: Ne */
    private boolean f64320Ne;

    /* JADX INFO: renamed from: Sg */
    boolean f64321Sg;
    int YFl;
    private int aIu;
    private int wXo;

    public dXO(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.wXo = 0;
        setTag(Integer.valueOf(getClickArea()));
        YFl();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().UZM()) {
            return;
        }
        View view = this.f64346EH;
        if (view != null) {
            view.setVisibility(8);
        }
        setVisibility(8);
    }

    private void YFl() {
        List<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH> listM57165eT = this.f64347GA.m57165eT();
        if (listM57165eT == null || listM57165eT.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh : listM57165eT) {
            if (TextUtils.equals("skip-with-time-skip-btn", qsh.m57167nc().m57288Sg())) {
                int iYFl = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, qsh.qsH() + (com.bytedance.sdk.component.adexpress.AlY.m56889Sg() ? qsh.m57158GA() : 0));
                this.aIu = iYFl;
                this.YFl = this.DSW - iYFl;
                break;
            }
        }
        this.wXo = this.DSW - this.YFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        if (com.bytedance.sdk.component.adexpress.AlY.DSW.m56892Sg(this.pDU.getRenderRequest().AlY())) {
            return true;
        }
        super.NjR();
        setPadding((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57120tN()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57096Sg()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.AlY()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.YFl()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN
    public void YFl(CharSequence charSequence, boolean z2, int i3, boolean z3) {
        if (z3 && this.f64320Ne != z3) {
            this.f64320Ne = z3;
            mo57309vc();
            return;
        }
        if (z2 && this.f64321Sg != z2) {
            this.f64321Sg = z2;
            mo57309vc();
        }
        this.f64321Sg = z2;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f64320Ne && this.YoT != null) {
            setMeasuredDimension(this.aIu + ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57120tN())) + ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.AlY())), this.qsH);
        } else if (this.f64321Sg) {
            setMeasuredDimension(this.DSW, this.qsH);
        } else {
            setMeasuredDimension(this.YFl, this.qsH);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    /* JADX INFO: renamed from: vc */
    public void mo57309vc() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.f64321Sg) {
            layoutParams.leftMargin = this.NjR;
        } else {
            layoutParams.leftMargin = this.NjR + this.wXo;
        }
        if (this.f64320Ne && this.YoT != null) {
            layoutParams.leftMargin = ((this.NjR + this.wXo) - ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57120tN()))) - ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.AlY()));
        }
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            layoutParams.topMargin = this.f64351nc - ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57096Sg()));
        } else {
            layoutParams.topMargin = this.f64351nc;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
