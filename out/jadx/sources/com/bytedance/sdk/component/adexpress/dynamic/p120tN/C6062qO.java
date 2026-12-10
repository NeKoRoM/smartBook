package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6002nc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl;
import com.bytedance.sdk.component.adexpress.p124vc.C6085YI;
import com.bytedance.sdk.component.utils.C6133qO;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.qO */
/* JADX INFO: loaded from: classes13.dex */
public class C6062qO implements DSW<C6085YI> {
    private DSW AlY;

    /* JADX INFO: renamed from: Sg */
    private Context f64409Sg;
    private C6085YI YFl;

    /* JADX INFO: renamed from: tN */
    private AbstractC6044wN f64410tN;

    /* JADX INFO: renamed from: vc */
    private C6002nc f64411vc;

    /* JADX INFO: renamed from: wN */
    private String f64412wN;

    public C6062qO(Context context, AbstractC6044wN abstractC6044wN, DSW dsw, String str, C6002nc c6002nc) {
        this.f64409Sg = context;
        this.f64410tN = abstractC6044wN;
        this.AlY = dsw;
        this.f64412wN = str;
        this.f64411vc = c6002nc;
        m57327wN();
    }

    /* JADX INFO: renamed from: wN */
    private void m57327wN() {
        int iM57107iY = this.AlY.m57107iY();
        final YFl dynamicClickListener = this.f64410tN.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 2);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.f64412wN)) {
            Context context = this.f64409Sg;
            C6085YI c6085yi = new C6085YI(context, com.bytedance.sdk.component.adexpress.p123tN.YFl.NjR(context), this.f64411vc);
            this.YFl = c6085yi;
            if (c6085yi.getWriggleLayout() != null) {
                this.YFl.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.YFl.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.AlY.m57109in())) {
                    this.YFl.getTopTextView().setText(C6133qO.m57502Sg(this.f64409Sg, "tt_splash_wriggle_top_text_style_17"));
                } else {
                    this.YFl.getTopTextView().setText(this.AlY.m57109in());
                }
            }
        } else {
            Context context2 = this.f64409Sg;
            this.YFl = new C6085YI(context2, com.bytedance.sdk.component.adexpress.p123tN.YFl.NjR(context2), this.f64411vc);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.YFl.setTranslationY(-((int) qsH.YFl(this.f64409Sg, iM57107iY)));
        this.YFl.setLayoutParams(layoutParams);
        this.YFl.setShakeText(this.AlY.Cqy());
        this.YFl.setClipChildren(false);
        final View wriggleProgressIv = this.YFl.getWriggleProgressIv();
        this.YFl.setOnShakeViewListener(new C6085YI.YFl() { // from class: com.bytedance.sdk.component.adexpress.dynamic.tN.qO.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public C6085YI mo57319tN() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        this.YFl.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        this.YFl.YFl();
    }
}
