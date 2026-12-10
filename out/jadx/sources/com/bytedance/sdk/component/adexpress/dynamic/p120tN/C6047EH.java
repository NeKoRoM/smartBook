package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl;
import com.bytedance.sdk.component.adexpress.p124vc.C6093qO;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.EH */
/* JADX INFO: loaded from: classes2.dex */
public class C6047EH implements DSW<C6093qO> {
    private DSW AlY;
    private int DSW;
    private JSONObject NjR;

    /* JADX INFO: renamed from: Sg */
    private Context f64358Sg;
    private C6093qO YFl;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private AbstractC6044wN f64359tN;

    /* JADX INFO: renamed from: vc */
    private int f64360vc;

    /* JADX INFO: renamed from: wN */
    private String f64361wN;

    public C6047EH(Context context, AbstractC6044wN abstractC6044wN, DSW dsw, String str, int i3, int i4, int i5, JSONObject jSONObject) {
        this.f64358Sg = context;
        this.f64359tN = abstractC6044wN;
        this.AlY = dsw;
        this.f64361wN = str;
        this.f64360vc = i3;
        this.DSW = i4;
        this.qsH = i5;
        this.NjR = jSONObject;
        m57320wN();
    }

    /* JADX INFO: renamed from: wN */
    private void m57320wN() {
        final YFl dynamicClickListener = this.f64359tN.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 1);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.f64361wN)) {
            Context context = this.f64358Sg;
            C6093qO c6093qO = new C6093qO(context, com.bytedance.sdk.component.adexpress.p123tN.YFl.qsH(context), this.f64360vc, this.DSW, this.qsH, this.NjR);
            this.YFl = c6093qO;
            if (c6093qO.getShakeLayout() != null) {
                this.YFl.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.f64358Sg;
            this.YFl = new C6093qO(context2, com.bytedance.sdk.component.adexpress.p123tN.YFl.DSW(context2), this.f64360vc, this.DSW, this.qsH, this.NjR);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.YFl.setGravity(17);
        layoutParams.gravity = 17;
        this.YFl.setLayoutParams(layoutParams);
        this.YFl.setTranslationY(qsH.YFl(this.f64358Sg, this.AlY.Vmj()));
        this.YFl.setShakeText(this.AlY.Cqy());
        this.YFl.setClipChildren(false);
        this.YFl.setOnShakeViewListener(new C6093qO.YFl() { // from class: com.bytedance.sdk.component.adexpress.dynamic.tN.EH.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public C6093qO mo57319tN() {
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
