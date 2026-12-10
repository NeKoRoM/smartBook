package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.nc */
/* JADX INFO: loaded from: classes3.dex */
public class C6455nc {
    private C6839lG AlY;

    /* JADX INFO: renamed from: Sg */
    protected Context f65621Sg;
    protected View YFl = m58267wN();

    /* JADX INFO: renamed from: tN */
    private com.bytedance.sdk.openadsdk.core.widget.NjR f65622tN;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH f65623wN;

    public C6455nc(Context context) {
        this.f65621Sg = context;
    }

    /* JADX INFO: renamed from: wN */
    private View m58267wN() {
        C6826wN c6826wN = new C6826wN(this.f65621Sg);
        c6826wN.setGravity(1);
        c6826wN.setOrientation(1);
        C6839lG c6839lG = new C6839lG(this.f65621Sg);
        this.AlY = c6839lG;
        c6839lG.setId(520093745);
        int iM60090tN = C6957GS.m60090tN(this.f65621Sg, 64.0f);
        c6826wN.addView(this.AlY, new LinearLayout.LayoutParams(iM60090tN, iM60090tN));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(this.f65621Sg);
        this.f65623wN = qsh;
        qsh.setId(520093746);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C6957GS.m60090tN(this.f65621Sg, 219.0f), -2);
        layoutParams.topMargin = C6957GS.m60090tN(this.f65621Sg, 16.0f);
        this.f65623wN.setLayoutParams(layoutParams);
        this.f65623wN.setEllipsize(TextUtils.TruncateAt.END);
        this.f65623wN.setGravity(17);
        this.f65623wN.setMaxWidth(C6957GS.m60090tN(this.f65621Sg, 150.0f));
        this.f65623wN.setMaxLines(2);
        this.f65623wN.setTextColor(-1);
        this.f65623wN.setTextSize(1, 16.0f);
        c6826wN.addView(this.f65623wN);
        this.f65622tN = new com.bytedance.sdk.openadsdk.core.widget.NjR(this.f65621Sg);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C6957GS.m60090tN(this.f65621Sg, 219.0f), C6957GS.m60090tN(this.f65621Sg, 6.0f));
        layoutParams2.topMargin = C6957GS.m60090tN(this.f65621Sg, 32.0f);
        c6826wN.addView(this.f65622tN, layoutParams2);
        return c6826wN;
    }

    public void AlY() {
        this.YFl = null;
        this.f65621Sg = null;
    }

    /* JADX INFO: renamed from: Sg */
    public C6839lG m58268Sg() {
        return this.AlY;
    }

    public View YFl() {
        return this.YFl;
    }

    public void YFl(int i3) {
        this.f65622tN.setProgress(i3);
    }

    /* JADX INFO: renamed from: tN */
    public com.bytedance.sdk.openadsdk.core.p176wN.qsH m58269tN() {
        return this.f65623wN;
    }
}
