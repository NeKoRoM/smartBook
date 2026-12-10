package com.bytedance.sdk.openadsdk.component.NjR;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.qsH.C6769wN;
import com.bytedance.sdk.openadsdk.core.widget.C6843tN;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rkt;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.NjR.wN */
/* JADX INFO: loaded from: classes7.dex */
public class C6476wN extends AbstractC6474tN {

    /* JADX INFO: renamed from: GA */
    YFl f65684GA;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.NjR.wN$YFl */
    /* JADX INFO: loaded from: classes.dex */
    public interface YFl {
        void YFl(View view, int i3);
    }

    public C6476wN(Context context, Wwa wwa) {
        super(context);
        YFl(context, wwa);
    }

    private void YFl(Context context, Wwa wwa) {
        C6769wN c6769wN = new C6769wN(context);
        com.bytedance.sdk.openadsdk.core.qsH.AlY.YFl().m59533tN(c6769wN);
        c6769wN.YFl(wwa, new C6769wN.Sg() { // from class: com.bytedance.sdk.openadsdk.component.NjR.wN.1
            @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
            /* JADX INFO: renamed from: Sg */
            public View mo58307Sg() {
                return C6476wN.this;
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
            public View YFl() {
                DSW dsw = C6476wN.this.qsH;
                if (dsw != null) {
                    return dsw.getTopDislike();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
            public void YFl(int i3, int i4) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
            public void YFl(View view, int i3) {
                YFl yFl = C6476wN.this.f65684GA;
                if (yFl != null) {
                    yFl.YFl(view, i3);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
            /* JADX INFO: renamed from: e_ */
            public void mo58308e_() {
            }
        }, "open_ad");
        addView(c6769wN, new ViewGroup.LayoutParams(-1, -1));
        c6769wN.rkt();
        int iM60090tN = C6957GS.m60090tN(context, 9.0f);
        int iM60090tN2 = C6957GS.m60090tN(context, 10.0f);
        this.AlY = new PAGLogoView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C6957GS.m60090tN(context, 14.0f));
        layoutParams.leftMargin = iM60090tN2;
        layoutParams.bottomMargin = iM60090tN2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.AlY, layoutParams);
        C6843tN c6843tN = new C6843tN(context);
        this.YoT = c6843tN;
        c6843tN.setPadding(iM60090tN, 0, iM60090tN, 0);
        this.YoT.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 32.0f), C6957GS.m60090tN(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, iM60090tN2, iM60090tN2);
        addView(this.YoT, layoutParams2);
        View view = this.qsH;
        if (view != null) {
            addView(view);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public com.bytedance.sdk.openadsdk.core.p176wN.AlY getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public com.bytedance.sdk.openadsdk.core.p176wN.qsH getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public rkt getScoreBar() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public View getUserInfo() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f65684GA = null;
    }

    public void setRenderListener(YFl yFl) {
        this.f65684GA = yFl;
    }
}
