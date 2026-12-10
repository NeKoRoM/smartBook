package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY.C5975Sg;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6067wN;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zB */
/* JADX INFO: loaded from: classes7.dex */
public class C6045zB extends C6043vc implements InterfaceC6067wN {

    /* JADX INFO: renamed from: Sg */
    FrameLayout f64357Sg;
    TextView YFl;
    boolean aIu;

    public C6045zB(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.aIu = false;
        View view = new View(context);
        this.f64346EH = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.YFl = new TextView(context);
        this.f64357Sg = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.YFl.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.YFl.setBackground(gradientDrawable);
        this.YFl.setTextSize(10.0f);
        this.YFl.setGravity(17);
        this.YFl.setTextColor(-1);
        this.YFl.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            addView(this.f64357Sg, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.YFl);
        addView(this.f64346EH, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            addView(this.f64357Sg, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.f64357Sg;
        dynamicRootView.setVideoListener(this);
    }

    /* JADX INFO: renamed from: tN */
    private void m57317tN(View view) {
        if (view == this.YFl || view == ((C6043vc) this).f64337qO) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.YFl.f64281vc)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i3 = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i3 >= viewGroup.getChildCount()) {
                return;
            }
            m57317tN(viewGroup.getChildAt(i3));
            i3++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        double dM57174wN = 0.0d;
        double dAlY = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qshYoT = this.f64347GA; qshYoT != null; qshYoT = qshYoT.YoT()) {
            double dM57172vc = dAlY + ((double) qshYoT.m57172vc());
            double dDSW = dM57174wN + ((double) qshYoT.DSW());
            dAlY = dM57172vc - ((double) qshYoT.AlY());
            dM57174wN = dDSW - ((double) qshYoT.m57174wN());
        }
        try {
            float f3 = (float) dAlY;
            int iYFl = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), f3);
            int iYFl2 = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), f3 + this.f64355wN);
            if (C5975Sg.YFl(getContext())) {
                int dynamicWidth = ((Wwa) this.pDU.getChildAt(0)).getDynamicWidth();
                int i3 = dynamicWidth - iYFl2;
                iYFl2 = dynamicWidth - iYFl;
                iYFl = i3;
            }
            if ("open_ad".equals(this.pDU.getRenderRequest().AlY())) {
                this.pDU.videoView = this.f64357Sg;
            } else {
                float f4 = (float) dM57174wN;
                ((Wwa) this.pDU.getChildAt(0)).YFl.YFl(iYFl, (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), f4), iYFl2, (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(getContext(), f4 + this.f64354vc));
            }
        } catch (Exception unused) {
        }
        this.pDU.updateRenderInfoForVideo(dAlY, dM57174wN, this.f64355wN, this.f64354vc, this.YoT.m57088EH());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6067wN
    public void YFl() {
        this.YFl.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6067wN
    public void setTimeUpdate(int i3) {
        if (!this.f64347GA.m57167nc().m57294wN().m57229ep() || i3 <= 0 || this.aIu) {
            this.aIu = true;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                m57317tN(getChildAt(i4));
            }
            this.YFl.setVisibility(8);
            return;
        }
        String str = (i3 >= 60 ? "0" + (i3 / 60) : "00") + StringUtils.PROCESS_POSTFIX_DELIMITER;
        int i5 = i3 % 60;
        this.YFl.setText(i5 > 9 ? str + i5 : str + "0" + i5);
        this.YFl.setVisibility(0);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    /* JADX INFO: renamed from: wN */
    public boolean mo57312wN() {
        return true;
    }
}
