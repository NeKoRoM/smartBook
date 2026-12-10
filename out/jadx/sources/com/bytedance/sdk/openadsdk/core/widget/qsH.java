package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.UZM;

/* JADX INFO: loaded from: classes4.dex */
public class qsH extends com.bytedance.sdk.openadsdk.core.p176wN.DSW {
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH f67140Sg;
    private C6839lG YFl;

    /* JADX INFO: renamed from: tN */
    private NjR f67141tN;

    /* JADX INFO: renamed from: vc */
    private boolean f67142vc;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.sdk.openadsdk.core.p176wN.AlY f67143wN;

    public qsH(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (YFl()) {
            m59786Sg();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m59786Sg() {
        if (this.f67142vc) {
            return;
        }
        this.f67142vc = true;
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        C6839lG c6839lG = new C6839lG(context);
        this.YFl = c6839lG;
        c6839lG.setId(520093745);
        int iM60090tN = C6957GS.m60090tN(context, 64.0f);
        this.YFl.setLayoutParams(new RelativeLayout.LayoutParams(iM60090tN, iM60090tN));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f67140Sg = qsh;
        qsh.setId(520093746);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 219.0f), -2);
        layoutParams2.topMargin = C6957GS.m60090tN(context, 16.0f);
        this.f67140Sg.setLayoutParams(layoutParams2);
        this.f67140Sg.setEllipsize(TextUtils.TruncateAt.END);
        this.f67140Sg.setGravity(17);
        this.f67140Sg.setMaxWidth(C6957GS.m60090tN(context, 150.0f));
        this.f67140Sg.setMaxLines(2);
        this.f67140Sg.setTextColor(-1);
        this.f67140Sg.setTextSize(1, 16.0f);
        NjR njR = new NjR(context);
        this.f67141tN = njR;
        njR.setId(520093748);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 219.0f), C6957GS.m60090tN(context, 6.0f));
        layoutParams3.topMargin = C6957GS.m60090tN(context, 24.0f);
        this.f67141tN.setLayoutParams(layoutParams3);
        this.AlY = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 138.0f), C6957GS.m60090tN(context, 42.0f));
        layoutParams4.topMargin = C6957GS.m60090tN(context, 48.0f);
        this.AlY.setLayoutParams(layoutParams4);
        this.AlY.setTextColor(-1);
        this.AlY.setTextSize(16.0f);
        this.AlY.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(2, -1);
        gradientDrawable.setCornerRadius(layoutParams4.height / 2);
        this.AlY.setBackground(gradientDrawable);
        linearLayout.addView(this.YFl);
        linearLayout.addView(this.f67140Sg);
        linearLayout.addView(this.f67141tN);
        linearLayout.addView(this.AlY);
        YFl(context);
        addView(linearLayout);
        addView(this.f67143wN);
    }

    public void YFl(Context context) {
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        this.f67143wN = alY;
        alY.setImageDrawable(C6133qO.m57505tN(context, "tt_ad_logo_big"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 64.0f), C6957GS.m60090tN(context, 24.0f));
        layoutParams.bottomMargin = C6957GS.m60090tN(context, 60.0f);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.f67143wN.setLayoutParams(layoutParams);
    }

    public void YFl(final com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3) {
        if (!this.f67142vc || wwa == null || this.DSW) {
            return;
        }
        this.DSW = true;
        boolean zMo59311iY = wwa.mo59311iY();
        if (zMo59311iY || wwa.dGX() == null || TextUtils.isEmpty(wwa.dGX().YFl())) {
            this.YFl.setVisibility(8);
        } else {
            try {
                com.bytedance.sdk.openadsdk.NjR.AlY.YFl(wwa.dGX()).YFl(new C6277Sg(wwa, wwa.dGX().YFl(), new UZM(this.YFl)));
            } catch (Throwable unused) {
                this.YFl.setVisibility(8);
            }
        }
        if (zMo59311iY) {
            this.f67140Sg.setText("Loading");
        } else if (TextUtils.isEmpty(wwa.Hjb())) {
            this.f67140Sg.setVisibility(8);
        } else {
            this.f67140Sg.setText(wwa.Hjb());
        }
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = this.AlY;
        if (qsh != null) {
            qsh.setText(wwa.mo59325lL());
        }
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = this.f67143wN;
        if (alY != null) {
            alY.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.qsH.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Context context = qsH.this.getContext();
                    com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = wwa;
                    TTWebsiteActivity.YFl(context, wwa2, Sco.YFl(wwa2));
                }
            });
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f67143wN.getLayoutParams();
            if (i3 == 1) {
                marginLayoutParams.width = C6957GS.m60090tN(getContext(), 64.0f);
                marginLayoutParams.height = C6957GS.m60090tN(getContext(), 24.0f);
                marginLayoutParams.bottomMargin = C6957GS.m60090tN(getContext(), 60.0f);
            } else {
                marginLayoutParams.width = C6957GS.m60090tN(getContext(), 41.0f);
                marginLayoutParams.height = C6957GS.m60090tN(getContext(), 15.0f);
                marginLayoutParams.bottomMargin = C6957GS.m60090tN(getContext(), 24.0f);
            }
            this.f67143wN.setLayoutParams(marginLayoutParams);
        }
    }

    protected boolean YFl() {
        return true;
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.p176wN.qsH getDownloadButton() {
        return this.AlY;
    }

    @Nullable
    public NjR getLoadingProgressBar() {
        return this.f67141tN;
    }

    public void setProgress(int i3) {
        NjR njR = this.f67141tN;
        if (njR != null) {
            njR.setProgress(i3);
        }
    }
}
