package com.bytedance.sdk.openadsdk.p188tN;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class NjR extends C6824tN implements C6945nc.AlY, C6945nc.Sg, C6945nc.YFl, C6945nc.tN {
    private final C6945nc AlY;
    private C6944eT DSW;

    /* JADX INFO: renamed from: GA */
    private int f67390GA;
    private View NjR;

    /* JADX INFO: renamed from: Sg */
    private int f67391Sg;
    C6948vc YFl;
    private int YoT;

    /* JADX INFO: renamed from: eT */
    private qsH f67392eT;

    /* JADX INFO: renamed from: nc */
    private AlY f67393nc;
    private FilterWord pDU;
    private View qsH;

    /* JADX INFO: renamed from: tN */
    private int f67394tN;

    /* JADX INFO: renamed from: vc */
    private TextView f67395vc;

    /* JADX INFO: renamed from: wN */
    private qsH f67396wN;

    public NjR(Context context, C6945nc c6945nc) {
        this(context, c6945nc, null);
    }

    public NjR(Context context, C6945nc c6945nc, List<FilterWord> list) {
        super(context);
        this.AlY = c6945nc;
        c6945nc.YFl((C6945nc.tN) this);
        c6945nc.YFl((C6945nc.Sg) this);
        c6945nc.YFl((C6945nc.AlY) this);
        c6945nc.YFl((C6945nc.YFl) this);
        m60021tN();
        YFl(context);
        if (list == null || list.isEmpty()) {
            return;
        }
        m60019Sg(list);
    }

    private View AlY(Context context) {
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setOrientation(1);
        c6826wN.setLayoutParams(new LinearLayout.LayoutParams(-1, !AlY() ? C6957GS.m60090tN(context, 200.0f) : C6957GS.m60090tN(context, 358.0f)));
        TextView textView = new TextView(context);
        textView.setText(C6133qO.YFl(context, "tt_select_reason"));
        textView.setTextSize(AlY() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = C6957GS.m60090tN(context, AlY() ? 24.0f : 4.0f);
        c6826wN.addView(textView, layoutParams);
        C6948vc c6948vc = new C6948vc(context, this.AlY);
        this.YFl = c6948vc;
        c6826wN.addView(c6948vc);
        if (rkt.JwO().mo59656iY()) {
            qsH qsh = new qsH(context);
            this.f67392eT = qsh;
            qsh.setId(C6956GA.f67452MZ);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = AlY() ? this.f67391Sg : C6957GS.m60090tN(context, 6.0f);
            layoutParams2.gravity = 17;
            this.f67392eT.setLayoutParams(layoutParams2);
            this.f67392eT.setFocusable(false);
            this.f67392eT.setHint(C6133qO.YFl(context, "tt_add_bad_reason"));
            this.f67392eT.setHintTextColor(Color.parseColor("#57000000"));
            this.f67392eT.setTextColor(Color.rgb(22, 24, 35));
            this.f67392eT.setTextSize(15.0f);
            this.f67392eT.setGravity(8388615);
            this.f67392eT.setVisibility(0);
            this.f67392eT.setPadding(0, C6957GS.m60090tN(context, 15.0f), 0, C6957GS.m60090tN(context, 14.0f));
            this.f67392eT.setEllipsize(TextUtils.TruncateAt.END);
            this.f67392eT.setSingleLine();
            this.f67392eT.setMaxLines(1);
            this.f67392eT.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.tN.NjR.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NjR.this.AlY.m60034vc();
                }
            });
            c6826wN.addView(this.f67392eT, layoutParams2);
            c6826wN.addView(new C6944eT(context, Color.argb(128, 0, 0, 0)));
        }
        c6826wN.setVisibility(8);
        return c6826wN;
    }

    private boolean AlY() {
        if (this.YoT == 0) {
            m60021tN();
        }
        return this.YoT < this.f67390GA;
    }

    /* JADX INFO: renamed from: Sg */
    private qsH m60018Sg(Context context) {
        qsH qsh = new qsH(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = AlY() ? this.f67391Sg : C6957GS.m60090tN(context, 12.0f);
        layoutParams.gravity = 80;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f67394tN);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(this.f67394tN);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        int i3 = this.f67394tN;
        qsh.setPadding(0, i3, 0, i3);
        qsh.setGravity(17);
        qsh.setBackground(stateListDrawable);
        qsh.setTextColor(-1);
        qsh.setTextSize(16.0f);
        qsh.setText(C6133qO.YFl(context, "tt_suggestion_commit"));
        qsh.setEnabled(false);
        qsh.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.tN.NjR.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NjR.this.AlY.AlY();
            }
        });
        qsh.setLayoutParams(layoutParams);
        return qsh;
    }

    /* JADX INFO: renamed from: Sg */
    private void m60019Sg(List<FilterWord> list) {
        this.YFl.YFl(list);
    }

    private void YFl(Context context) {
        this.f67394tN = C6957GS.m60090tN(context, 8.0f);
        this.f67391Sg = C6957GS.m60090tN(context, 20.0f);
        int iM60090tN = C6957GS.m60090tN(context, 56.0f);
        int iM60090tN2 = C6957GS.m60090tN(context, 30.0f);
        int iM60090tN3 = C6957GS.m60090tN(context, 12.0f);
        if (AlY()) {
            iM60090tN3 = this.f67391Sg;
        }
        if (!AlY()) {
            iM60090tN = iM60090tN2;
        }
        View view = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, C6957GS.m60090tN(getContext(), 98.0f));
        view.setBackground(C6133qO.m57505tN(context, "tt_ad_bg_header_gradient"));
        addView(view, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f67394tN);
        gradientDrawable.setColor(-1);
        setBackground(gradientDrawable);
        setLayoutParams(layoutParams2);
        AlY alY = new AlY(context);
        int iM60090tN4 = C6957GS.m60090tN(context, 24.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iM60090tN4, iM60090tN4);
        layoutParams3.setMargins(0, iM60090tN3, iM60090tN3, 0);
        layoutParams3.gravity = 8388661;
        alY.setImageDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_titlebar_close_seletor"));
        addView(alY, layoutParams3);
        alY.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.tN.NjR.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                NjR.this.AlY.m60035wN();
            }
        });
        AlY alY2 = new AlY(context);
        this.f67393nc = alY2;
        alY2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.tN.NjR.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                NjR.this.m60022Sg();
            }
        });
        this.f67393nc.setVisibility(8);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iM60090tN4, iM60090tN4);
        layoutParams4.setMargins(iM60090tN3, iM60090tN3, 0, 0);
        layoutParams4.gravity = 8388659;
        Drawable drawableYFl = com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_leftbackicon_selector");
        drawableYFl.setAutoMirrored(true);
        this.f67393nc.setImageDrawable(drawableYFl);
        addView(this.f67393nc, layoutParams4);
        C6826wN c6826wN = new C6826wN(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(iM60090tN3, iM60090tN, iM60090tN3, iM60090tN3);
        c6826wN.setOrientation(1);
        addView(c6826wN, layoutParams5);
        View viewM60020tN = m60020tN(context);
        this.qsH = viewM60020tN;
        c6826wN.addView(viewM60020tN);
        View viewAlY = AlY(context);
        this.NjR = viewAlY;
        c6826wN.addView(viewAlY);
        qsH qshM60018Sg = m60018Sg(context);
        this.f67396wN = qshM60018Sg;
        c6826wN.addView(qshM60018Sg);
    }

    /* JADX INFO: renamed from: tN */
    private View m60020tN(Context context) {
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        c6826wN.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText(C6133qO.YFl(context, "tt_like_this_ad"));
        textView.setTextSize(AlY() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        c6826wN.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText(C6133qO.YFl(context, "tt_feel_hint"));
        textView2.setTextSize(AlY() ? 14 : 10);
        textView2.setAlpha(0.5f);
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        if (AlY()) {
            layoutParams2.topMargin = C6957GS.m60090tN(context, 4.0f);
        }
        c6826wN.addView(textView2, layoutParams2);
        C6826wN c6826wN2 = new C6826wN(context);
        c6826wN2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int iM60090tN = C6957GS.m60090tN(context, 16.0f);
        int iM60090tN2 = C6957GS.m60090tN(context, 12.0f);
        int iM60090tN3 = C6957GS.m60090tN(context, 8.0f);
        if (AlY()) {
            layoutParams3.topMargin = iM60090tN;
            layoutParams3.bottomMargin = iM60090tN;
        } else {
            layoutParams3.topMargin = iM60090tN2;
            layoutParams3.bottomMargin = iM60090tN3;
        }
        c6826wN.addView(c6826wN2, layoutParams3);
        c6826wN2.addView(new ViewOnClickListenerC6949wN(context, 1, this.AlY));
        ViewOnClickListenerC6949wN viewOnClickListenerC6949wN = new ViewOnClickListenerC6949wN(context, 2, this.AlY);
        ViewGroup.LayoutParams layoutParams4 = viewOnClickListenerC6949wN.getLayoutParams();
        boolean z2 = layoutParams4 instanceof LinearLayout.LayoutParams;
        ViewGroup.LayoutParams layoutParams5 = layoutParams4;
        if (!z2) {
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
            layoutParams6.weight = 1.0f;
            layoutParams5 = layoutParams6;
        }
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams7.leftMargin = iM60090tN;
        layoutParams7.rightMargin = iM60090tN;
        c6826wN2.addView(viewOnClickListenerC6949wN, layoutParams5);
        c6826wN2.addView(new ViewOnClickListenerC6949wN(context, 3, this.AlY));
        C6944eT c6944eT = new C6944eT(context);
        this.DSW = c6944eT;
        c6826wN.addView(c6944eT);
        this.f67395vc = new TextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        if (!AlY()) {
            iM60090tN = iM60090tN3;
        }
        layoutParams8.topMargin = iM60090tN;
        this.f67395vc.setTextColor(-16777216);
        this.f67395vc.setPadding(iM60090tN2, iM60090tN3, iM60090tN2, iM60090tN3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(iM60090tN3);
        gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
        this.f67395vc.setBackground(gradientDrawable);
        this.f67395vc.setText(C6133qO.YFl(context, "tt_report_this_ad"));
        this.f67395vc.setTextSize(AlY() ? 14 : 12);
        Drawable drawableM57505tN = C6133qO.m57505tN(context, "tt_report_ad_arrow");
        drawableM57505tN.setBounds(0, 0, iM60090tN2, iM60090tN2);
        this.f67395vc.setCompoundDrawables(null, null, drawableM57505tN, null);
        this.f67395vc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.tN.NjR.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NjR.this.YFl();
            }
        });
        c6826wN.addView(this.f67395vc, layoutParams8);
        return c6826wN;
    }

    /* JADX INFO: renamed from: tN */
    private void m60021tN() {
        if (this.YoT > 0) {
            return;
        }
        this.YoT = C6957GS.m60089tN(getContext());
        int iAlY = C6957GS.AlY(getContext());
        this.f67390GA = iAlY;
        this.AlY.YFl(this.YoT, iAlY);
    }

    /* JADX INFO: renamed from: Sg */
    public void m60022Sg() {
        View view = this.NjR;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.qsH;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        AlY alY = this.f67393nc;
        if (alY != null) {
            alY.setVisibility(8);
        }
        C6945nc c6945nc = this.AlY;
        if (c6945nc != null) {
            FilterWord filterWord = this.pDU;
            if (filterWord != null) {
                c6945nc.YFl(filterWord);
            } else {
                c6945nc.YFl(C6945nc.YFl);
            }
            this.AlY.m60032tN(null);
        }
    }

    public void YFl() {
        View view = this.NjR;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.qsH;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        AlY alY = this.f67393nc;
        if (alY != null) {
            alY.setVisibility(0);
        }
        C6945nc c6945nc = this.AlY;
        if (c6945nc == null || !c6945nc.m60033tN()) {
            return;
        }
        this.pDU = this.AlY.m60030Sg();
    }

    @Override // com.bytedance.sdk.openadsdk.p188tN.C6945nc.Sg
    public void YFl(int i3) {
        if (C6945nc.f67406tN == i3) {
            this.pDU = null;
            m60022Sg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p188tN.C6945nc.tN
    public void YFl(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.f67396wN != null && TextUtils.isEmpty(this.AlY.DSW())) {
            this.f67396wN.setEnabled(!C6945nc.YFl.equals(filterWord));
        }
        if (ViewOnClickListenerC6949wN.YFl.equals(filterWord) || ViewOnClickListenerC6949wN.f67422Sg.equals(filterWord)) {
            this.f67395vc.setVisibility(8);
            this.DSW.setVisibility(8);
        }
        if (ViewOnClickListenerC6949wN.f67423tN.equals(filterWord) || C6945nc.YFl.equals(filterWord)) {
            this.f67395vc.setVisibility(0);
            this.DSW.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p188tN.C6945nc.AlY
    public void YFl(String str) {
        qsH qsh;
        qsH qsh2 = this.f67392eT;
        if (qsh2 != null) {
            qsh2.setText(str);
        }
        if (!TextUtils.isEmpty(str)) {
            qsH qsh3 = this.f67396wN;
            if (qsh3 != null) {
                qsh3.setEnabled(true);
                return;
            }
            return;
        }
        C6945nc c6945nc = this.AlY;
        if (c6945nc == null || (qsh = this.f67396wN) == null) {
            return;
        }
        qsh.setEnabled(c6945nc.m60033tN());
    }

    @Override // com.bytedance.sdk.openadsdk.p188tN.C6945nc.YFl
    public void YFl(List<FilterWord> list) {
        m60019Sg(list);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p176wN.C6824tN, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams != null) {
            if (this.YoT == 0) {
                m60021tN();
            }
            layoutParams.width = Math.min(this.YoT, this.f67390GA) - (C6957GS.m60090tN(getContext(), 16.0f) * 2);
        }
    }
}
