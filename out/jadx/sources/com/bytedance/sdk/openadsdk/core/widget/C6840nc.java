package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.nc */
/* JADX INFO: loaded from: classes.dex */
public class C6840nc extends FrameLayout {
    private rkt AlY;
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH DSW;
    private String NjR;

    /* JADX INFO: renamed from: Sg */
    private C6839lG f67128Sg;
    private boolean YFl;

    /* JADX INFO: renamed from: nc */
    private com.bytedance.sdk.openadsdk.core.p165Sg.YFl f67129nc;
    private com.bytedance.sdk.openadsdk.core.model.Wwa qsH;

    /* JADX INFO: renamed from: tN */
    private TextView f67130tN;

    /* JADX INFO: renamed from: vc */
    private PAGLogoView f67131vc;

    /* JADX INFO: renamed from: wN */
    private TextView f67132wN;

    public C6840nc(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(C6956GA.qjy);
    }

    /* JADX INFO: renamed from: Sg */
    private void m59782Sg() {
        Context context = getContext();
        boolean z2 = this.qsH.SVa() == 1;
        setBackgroundColor(-16777216);
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setGravity(1);
        c6826wN.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z2 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(C6957GS.m60090tN(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iM60090tN = C6957GS.m60090tN(context, 24.0f);
        layoutParams.rightMargin = iM60090tN;
        layoutParams.leftMargin = iM60090tN;
        addView(c6826wN, layoutParams);
        C6839lG c6839lG = new C6839lG(context);
        this.f67128Sg = c6839lG;
        c6839lG.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 80.0f), C6957GS.m60090tN(context, 80.0f));
        layoutParams2.bottomMargin = C6957GS.m60090tN(context, 12.0f);
        c6826wN.addView(this.f67128Sg, layoutParams2);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f67130tN = qsh;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh.setEllipsize(truncateAt);
        this.f67130tN.setGravity(17);
        this.f67130tN.setMaxLines(2);
        this.f67130tN.setMaxWidth(C6957GS.m60090tN(context, 180.0f));
        this.f67130tN.setTextColor(-1);
        this.f67130tN.setTextSize(2, 24.0f);
        c6826wN.addView(this.f67130tN, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.DSW = qsh2;
        qsh2.setEllipsize(truncateAt);
        this.DSW.setGravity(17);
        this.DSW.setMaxLines(2);
        this.DSW.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.DSW.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = C6957GS.m60090tN(context, 8.0f);
        c6826wN.addView(this.DSW, layoutParams3);
        this.AlY = new rkt(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, C6957GS.m60090tN(context, 16.0f));
        layoutParams4.topMargin = C6957GS.m60090tN(context, 12.0f);
        this.AlY.setVisibility(8);
        c6826wN.addView(this.AlY, layoutParams4);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh3 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f67132wN = qsh3;
        qsh3.setId(520093707);
        this.f67132wN.setGravity(17);
        this.f67132wN.setText(C6133qO.YFl(context, "tt_video_download_apk"));
        this.f67132wN.setTextColor(-1);
        this.f67132wN.setTextSize(2, 16.0f);
        this.f67132wN.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 44.0f));
        layoutParams5.topMargin = C6957GS.m60090tN(context, 54.0f);
        c6826wN.addView(this.f67132wN, layoutParams5);
        this.f67131vc = new PAGLogoView(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, C6957GS.m60090tN(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = C6957GS.m60090tN(context, 18.0f);
        if (z2) {
            layoutParams6.bottomMargin = C6957GS.m60090tN(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = C6957GS.m60090tN(context, 24.0f);
        }
        addView(this.f67131vc, layoutParams6);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void YFl() {
        if (this.YFl) {
            return;
        }
        this.YFl = true;
        m59782Sg();
        this.f67132wN.setOnClickListener(this.f67129nc);
        this.f67132wN.setOnTouchListener(this.f67129nc);
        String strMo59325lL = this.qsH.mo59325lL();
        if (!TextUtils.isEmpty(strMo59325lL)) {
            this.f67132wN.setText(strMo59325lL);
        }
        if (this.f67128Sg != null && this.qsH.dGX() != null && !TextUtils.isEmpty(this.qsH.dGX().YFl())) {
            C6859tN.YFl().YFl(this.qsH.dGX(), this.f67128Sg, this.qsH);
        }
        rkt rktVar = this.AlY;
        if (rktVar != null) {
            C6957GS.YFl((TextView) null, rktVar, this.qsH);
            if (this.qsH.mo59314in() != null) {
                this.AlY.setVisibility(0);
            }
        }
        if (this.f67130tN != null) {
            if (this.qsH.mo59314in() != null && !TextUtils.isEmpty(this.qsH.mo59314in().m59502Sg())) {
                this.f67130tN.setText(this.qsH.mo59314in().m59502Sg());
            } else if (TextUtils.isEmpty(this.qsH.mo59371zG())) {
                this.f67130tN.setVisibility(8);
            } else {
                this.f67130tN.setText(this.qsH.mo59371zG());
            }
        }
        if (this.DSW != null) {
            String strHjb = this.qsH.Hjb();
            if (TextUtils.isEmpty(strHjb)) {
                this.DSW.setVisibility(8);
            } else {
                this.DSW.setText(strHjb);
            }
        }
        this.f67131vc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.nc.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.YFl(C6840nc.this.getContext(), C6840nc.this.qsH, C6840nc.this.NjR);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str, com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl) {
        this.qsH = wwa;
        this.NjR = str;
        this.f67129nc = yFl;
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl) {
        this.f67129nc = yFl;
        TextView textView = this.f67132wN;
        if (textView != null) {
            textView.setOnClickListener(yFl);
            this.f67132wN.setOnTouchListener(this.f67129nc);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        if (i3 == 0) {
            YFl();
        }
    }
}
