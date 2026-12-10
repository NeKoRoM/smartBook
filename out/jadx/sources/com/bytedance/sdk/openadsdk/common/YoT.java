package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6834vc;
import com.bytedance.sdk.openadsdk.utils.C6956GA;

/* JADX INFO: loaded from: classes10.dex */
public class YoT {
    private com.bytedance.sdk.component.NjR.AlY AlY;
    private C6454lG DSW;

    /* JADX INFO: renamed from: Sg */
    private RelativeLayout f65604Sg;
    private final Wwa YFl;
    private C6448EH qsH;

    /* JADX INFO: renamed from: tN */
    private final Context f65605tN;

    /* JADX INFO: renamed from: vc */
    private final String f65606vc;

    /* JADX INFO: renamed from: wN */
    private ImageView f65607wN;

    public YoT(Context context, Wwa wwa, String str) {
        this.f65605tN = context;
        this.YFl = wwa;
        this.f65606vc = str;
        m58255vc();
    }

    private static RelativeLayout YFl(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new qsH(context));
        com.bytedance.sdk.component.NjR.AlY alY = new com.bytedance.sdk.component.NjR.AlY(context);
        alY.setId(C6956GA.fIu);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, C6956GA.f67515zz);
        relativeLayout.addView(alY, layoutParams);
        DSW dsw = new DSW(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dsw.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(dsw, layoutParams2);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: vc */
    private void m58255vc() {
        RelativeLayout relativeLayoutYFl = YFl(this.f65605tN);
        this.f65604Sg = relativeLayoutYFl;
        this.AlY = (com.bytedance.sdk.component.NjR.AlY) relativeLayoutYFl.findViewById(C6956GA.fIu);
        C6454lG c6454lG = new C6454lG(this.f65605tN, (RelativeLayout) this.f65604Sg.findViewById(C6956GA.f67515zz), this.YFl);
        this.DSW = c6454lG;
        this.f65607wN = c6454lG.m58266tN();
        this.qsH = new C6448EH(this.f65605tN, (LinearLayout) this.f65604Sg.findViewById(C6956GA.ZLB), this.AlY, this.YFl, this.f65606vc);
    }

    public com.bytedance.sdk.component.NjR.AlY AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58256Sg() {
        C6454lG c6454lG = this.DSW;
        if (c6454lG != null) {
            c6454lG.m58265Sg();
        }
        C6448EH c6448eh = this.qsH;
        if (c6448eh != null) {
            c6448eh.m58249Sg();
        }
    }

    public void YFl() {
        C6454lG c6454lG = this.DSW;
        if (c6454lG != null) {
            c6454lG.YFl();
        }
        C6448EH c6448eh = this.qsH;
        if (c6448eh != null) {
            c6448eh.YFl();
        }
    }

    public void YFl(WebView webView, int i3, C6834vc.YFl yFl) {
        C6454lG c6454lG = this.DSW;
        if (c6454lG != null) {
            c6454lG.YFl(i3);
        }
        C6448EH c6448eh = this.qsH;
        if (c6448eh != null) {
            c6448eh.YFl(webView, yFl);
        }
    }

    /* JADX INFO: renamed from: tN */
    public ImageView m58257tN() {
        return this.f65607wN;
    }

    /* JADX INFO: renamed from: wN */
    public View m58258wN() {
        return this.f65604Sg;
    }
}
