package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lG */
/* JADX INFO: loaded from: classes7.dex */
public class C6037lG extends C6043vc {

    /* JADX INFO: renamed from: Ne */
    private TextView f64323Ne;

    /* JADX INFO: renamed from: Sg */
    private TextView f64324Sg;
    private LinearLayout VOe;
    private TextView YFl;
    private TextView aIu;
    private TextView wXo;

    public C6037lG(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.YFl = new TextView(this.f64349eT);
        this.f64324Sg = new TextView(this.f64349eT);
        this.aIu = new TextView(this.f64349eT);
        this.VOe = new LinearLayout(this.f64349eT);
        this.wXo = new TextView(this.f64349eT);
        this.f64323Ne = new TextView(this.f64349eT);
        this.YFl.setTag(9);
        this.f64324Sg.setTag(10);
        this.aIu.setTag(12);
        this.VOe.addView(this.aIu);
        this.VOe.addView(this.f64323Ne);
        this.VOe.addView(this.f64324Sg);
        this.VOe.addView(this.wXo);
        this.VOe.addView(this.YFl);
        addView(this.VOe, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    protected boolean AlY() {
        this.YFl.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.YFl.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.f64324Sg.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.f64324Sg.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.aIu.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.aIu.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        this.aIu.setText("Function");
        this.f64324Sg.setText("Permission list");
        this.wXo.setText(" | ");
        this.f64323Ne.setText(" | ");
        this.YFl.setText("Privacy policy");
        com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW dsw = this.YoT;
        if (dsw != null) {
            this.aIu.setTextColor(dsw.DSW());
            this.aIu.setTextSize(this.YoT.m57123wN());
            this.f64324Sg.setTextColor(this.YoT.DSW());
            this.f64324Sg.setTextSize(this.YoT.m57123wN());
            this.wXo.setTextColor(this.YoT.DSW());
            this.f64323Ne.setTextColor(this.YoT.DSW());
            this.YFl.setTextColor(this.YoT.DSW());
            this.YFl.setTextSize(this.YoT.m57123wN());
            return false;
        }
        this.aIu.setTextColor(-1);
        this.aIu.setTextSize(12.0f);
        this.f64324Sg.setTextColor(-1);
        this.f64324Sg.setTextSize(12.0f);
        this.wXo.setTextColor(-1);
        this.f64323Ne.setTextColor(-1);
        this.YFl.setTextColor(-1);
        this.YFl.setTextSize(12.0f);
        return false;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.DSW, this.qsH);
    }
}
