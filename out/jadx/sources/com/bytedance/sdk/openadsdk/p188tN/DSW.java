package com.bytedance.sdk.openadsdk.p188tN;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes9.dex */
public class DSW extends LinearLayout {

    /* JADX INFO: renamed from: Sg */
    private qsH f67388Sg;
    private final FilterWord YFl;

    /* JADX INFO: renamed from: tN */
    private final C6945nc f67389tN;

    public DSW(Context context, FilterWord filterWord, C6945nc c6945nc) {
        super(context);
        setOrientation(1);
        this.YFl = filterWord;
        this.f67389tN = c6945nc;
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    private void m60016Sg() {
        this.f67388Sg = new qsH(getContext(), this.f67389tN);
        new LinearLayout.LayoutParams(-1, -2);
        this.f67388Sg.YFl(this.YFl.getOptions());
        addView(this.f67388Sg);
    }

    private void YFl() {
        m60017tN();
        m60016Sg();
    }

    /* JADX INFO: renamed from: tN */
    private void m60017tN() {
        String name = this.YFl.getName();
        qsH qsh = new qsH(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = C6957GS.m60090tN(getContext(), 12.0f);
        layoutParams.gravity = 17;
        qsh.setGravity(17);
        qsh.setText(name);
        qsh.setTextColor(Color.argb(85, 22, 24, 35));
        qsh.setTextSize(this.f67389tN.NjR() ? 14 : 10);
        addView(qsh, layoutParams);
    }
}
