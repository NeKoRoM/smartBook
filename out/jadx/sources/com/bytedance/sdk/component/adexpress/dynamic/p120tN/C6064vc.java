package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.C6078Ne;
import com.bytedance.sdk.component.adexpress.p124vc.C6093qO;
import com.bytedance.sdk.component.adexpress.p124vc.C6097vc;
import com.bytedance.sdk.component.adexpress.p124vc.aIu;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.vc */
/* JADX INFO: loaded from: classes3.dex */
public class C6064vc extends C6060lG<C6097vc> {
    public C6064vc(Context context, AbstractC6044wN abstractC6044wN, DSW dsw, int i3, int i4, int i5, JSONObject jSONObject) {
        super(context, abstractC6044wN, dsw);
        this.f64406Sg = context;
        this.AlY = dsw;
        this.f64407tN = abstractC6044wN;
        YFl(i3, i4, i5, jSONObject, dsw);
    }

    private void YFl(int i3, int i4, int i5, JSONObject jSONObject, DSW dsw) {
        int iM57107iY;
        this.YFl = new C6097vc(this.f64406Sg, i3, i4, i5, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) qsH.YFl(this.f64406Sg, 300.0f));
        layoutParams.gravity = 81;
        Context context = this.f64406Sg;
        if (dsw.m57107iY() > 0) {
            iM57107iY = dsw.m57107iY();
        } else {
            iM57107iY = AlY.m56889Sg() ? 0 : 120;
        }
        layoutParams.bottomMargin = (int) qsH.YFl(context, iM57107iY);
        this.YFl.setLayoutParams(layoutParams);
        this.YFl.setClipChildren(false);
        this.YFl.setSlideText(this.AlY.Cqy());
        C6078Ne c6078Ne = this.YFl;
        if (c6078Ne instanceof C6097vc) {
            ((C6097vc) c6078Ne).setShakeText(this.AlY.m57092Jc());
            final aIu shakeView = ((C6097vc) this.YFl).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new C6093qO.YFl() { // from class: com.bytedance.sdk.component.adexpress.dynamic.tN.vc.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.f64407tN.getDynamicClickListener());
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.C6060lG
    protected void AlY() {
    }
}
