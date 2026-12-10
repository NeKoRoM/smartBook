package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.C6090nc;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.UZM;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.eT */
/* JADX INFO: loaded from: classes2.dex */
public class C6059eT implements DSW<ViewGroup> {

    /* JADX INFO: renamed from: Sg */
    private final FrameLayout f64405Sg;
    private final C6090nc YFl;

    public C6059eT(Context context, AbstractC6044wN abstractC6044wN, DSW dsw, String str, String str2) {
        C6090nc c6090nc = new C6090nc(context);
        this.YFl = c6090nc;
        c6090nc.setImageLottieTosPath(str);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f64405Sg = frameLayout;
        frameLayout.addView(c6090nc, new FrameLayout.LayoutParams(-2, -2));
        double dM57112lL = dsw.m57112lL();
        dM57112lL = dM57112lL == 0.0d ? 1.0d : dM57112lL;
        double dM57126zz = dsw.m57126zz();
        double d3 = dM57126zz != 0.0d ? dM57126zz : 1.0d;
        if ("22".equals(str2)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) qsH.YFl(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) qsH.YFl(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        if (!"20".equals(str2)) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (((double) abstractC6044wN.getDynamicWidth()) * 0.32d * dM57112lL), (int) (((double) abstractC6044wN.getDynamicWidth()) * 0.32d * d3));
            layoutParams2.gravity = 17;
            frameLayout.setLayoutParams(layoutParams2);
        } else {
            YFl(context, frameLayout, dsw);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 81;
            layoutParams3.bottomMargin = (int) qsH.YFl(context, dsw.m57107iY() > 0 ? dsw.m57107iY() : AlY.m56889Sg() ? 0 : 120);
            frameLayout.setLayoutParams(layoutParams3);
            frameLayout.setClipChildren(false);
        }
    }

    private void YFl(Context context, FrameLayout frameLayout, DSW dsw) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -UZM.YFl(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(C6133qO.m57502Sg(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, UZM.YFl(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(C6133qO.m57502Sg(context, "tt_splash_brush_mask_hint")));
        if (dsw != null && !TextUtils.isEmpty(dsw.Cqy())) {
            textView2.setText(dsw.Cqy());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        this.YFl.m56403vc();
        ViewParent parent = this.f64405Sg.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f64405Sg);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        this.YFl.qsH();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: tN */
    public ViewGroup mo57319tN() {
        return this.f64405Sg;
    }
}
