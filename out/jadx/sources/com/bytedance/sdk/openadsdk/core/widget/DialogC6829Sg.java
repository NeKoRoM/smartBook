package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.Sg */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC6829Sg extends Dialog {
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH AlY;
    private View DSW;

    /* JADX INFO: renamed from: GA */
    private int f67076GA;
    private String NjR;

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.openadsdk.core.p176wN.AlY f67077Sg;
    public YFl YFl;
    private String YoT;

    /* JADX INFO: renamed from: eT */
    private String f67078eT;

    /* JADX INFO: renamed from: nc */
    private String f67079nc;
    private boolean pDU;
    private final Context qsH;

    /* JADX INFO: renamed from: tN */
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH f67080tN;

    /* JADX INFO: renamed from: vc */
    private com.bytedance.sdk.openadsdk.core.p176wN.YFl f67081vc;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.sdk.openadsdk.core.p176wN.YFl f67082wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.Sg$YFl */
    /* JADX INFO: loaded from: classes12.dex */
    public interface YFl {
        /* JADX INFO: renamed from: Sg */
        void mo58165Sg();

        void YFl();
    }

    public DialogC6829Sg(Context context) {
        super(context, C6133qO.m57507vc(context, "tt_custom_dialog"));
        this.f67076GA = -1;
        this.pDU = false;
        this.qsH = context;
    }

    /* JADX INFO: renamed from: Sg */
    private void m59748Sg() {
        if (TextUtils.isEmpty(this.f67079nc)) {
            this.f67080tN.setVisibility(8);
        } else {
            this.f67080tN.setText(this.f67079nc);
            this.f67080tN.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.NjR)) {
            this.AlY.setText(this.NjR);
        }
        if (TextUtils.isEmpty(this.f67078eT)) {
            this.f67081vc.setText(C6133qO.YFl(C6707lG.YFl(), "tt_postive_txt"));
        } else {
            this.f67081vc.setText(this.f67078eT);
        }
        if (TextUtils.isEmpty(this.YoT)) {
            this.f67082wN.setText(C6133qO.YFl(C6707lG.YFl(), "tt_negtive_txt"));
        } else {
            this.f67082wN.setText(this.YoT);
        }
        int i3 = this.f67076GA;
        if (i3 != -1) {
            this.f67077Sg.setImageResource(i3);
            this.f67077Sg.setVisibility(0);
        } else {
            this.f67077Sg.setVisibility(8);
        }
        if (this.pDU) {
            this.DSW.setVisibility(8);
            this.f67082wN.setVisibility(8);
        } else {
            this.f67082wN.setVisibility(0);
            this.DSW.setVisibility(0);
        }
    }

    private int YFl(float f3) {
        return C6957GS.m60090tN(getContext(), f3);
    }

    private View YFl(Context context) {
        com.bytedance.sdk.openadsdk.core.p176wN.DSW dsw = new com.bytedance.sdk.openadsdk.core.p176wN.DSW(context);
        dsw.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        C6826wN c6826wN = new C6826wN(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        c6826wN.setMinimumWidth(YFl(260.0f));
        c6826wN.setPadding(0, YFl(32.0f), 0, 0);
        c6826wN.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_custom_dialog_bg"));
        c6826wN.setOrientation(1);
        c6826wN.setLayoutParams(layoutParams);
        this.f67080tN = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = YFl(16.0f);
        layoutParams2.rightMargin = YFl(16.0f);
        layoutParams2.bottomMargin = YFl(16.0f);
        this.f67080tN.setGravity(17);
        this.f67080tN.setVisibility(0);
        this.f67080tN.setTextColor(Color.parseColor("#333333"));
        this.f67080tN.setTextSize(18.0f);
        this.f67080tN.setLayoutParams(layoutParams2);
        this.f67077Sg = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = YFl(16.0f);
        layoutParams3.rightMargin = YFl(16.0f);
        layoutParams3.bottomMargin = YFl(10.0f);
        this.f67077Sg.setMaxHeight(YFl(150.0f));
        this.f67077Sg.setMaxWidth(YFl(150.0f));
        this.f67077Sg.setVisibility(0);
        this.f67077Sg.setLayoutParams(layoutParams3);
        this.AlY = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = YFl(20.0f);
        layoutParams4.rightMargin = YFl(20.0f);
        this.AlY.setGravity(17);
        this.AlY.setLineSpacing(YFl(3.0f), 1.2f);
        this.AlY.setTextSize(18.0f);
        this.AlY.setTextColor(Color.parseColor("#000000"));
        this.AlY.setLayoutParams(layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = YFl(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams5);
        C6826wN c6826wN2 = new C6826wN(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        c6826wN2.setOrientation(0);
        c6826wN2.setLayoutParams(layoutParams6);
        com.bytedance.sdk.openadsdk.core.p176wN.YFl yFl = new com.bytedance.sdk.openadsdk.core.p176wN.YFl(context);
        this.f67082wN = yFl;
        yFl.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = YFl(10.0f);
        layoutParams7.weight = 1.0f;
        this.f67082wN.setPadding(0, YFl(16.0f), 0, YFl(16.0f));
        this.f67082wN.setBackground(null);
        this.f67082wN.setGravity(17);
        this.f67082wN.setSingleLine(true);
        this.f67082wN.setTextColor(Color.parseColor("#999999"));
        this.f67082wN.setTextSize(16.0f);
        this.f67082wN.setLayoutParams(layoutParams7);
        this.DSW = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.DSW.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.DSW.setLayoutParams(layoutParams8);
        this.f67081vc = new com.bytedance.sdk.openadsdk.core.p176wN.YFl(context);
        this.f67082wN.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = YFl(10.0f);
        layoutParams9.weight = 1.0f;
        this.f67081vc.setPadding(0, YFl(16.0f), 0, YFl(16.0f));
        this.f67081vc.setBackground(null);
        this.f67081vc.setGravity(17);
        this.f67081vc.setSingleLine(true);
        this.f67081vc.setTextColor(Color.parseColor("#38ADFF"));
        this.f67081vc.setTextSize(16.0f);
        this.f67081vc.setLayoutParams(layoutParams9);
        dsw.addView(c6826wN);
        c6826wN.addView(this.f67080tN);
        c6826wN.addView(this.f67077Sg);
        c6826wN.addView(this.AlY);
        c6826wN.addView(view);
        c6826wN.addView(c6826wN2);
        c6826wN2.addView(this.f67082wN);
        c6826wN2.addView(this.DSW);
        c6826wN2.addView(this.f67081vc);
        return dsw;
    }

    private void YFl() {
        this.f67081vc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.Sg.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YFl yFl = DialogC6829Sg.this.YFl;
                if (yFl != null) {
                    yFl.YFl();
                }
            }
        });
        this.f67082wN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.Sg.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YFl yFl = DialogC6829Sg.this.YFl;
                if (yFl != null) {
                    yFl.mo58165Sg();
                }
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public DialogC6829Sg m59749Sg(String str) {
        this.f67078eT = str;
        return this;
    }

    public DialogC6829Sg YFl(YFl yFl) {
        this.YFl = yFl;
        return this;
    }

    public DialogC6829Sg YFl(String str) {
        this.NjR = str;
        return this;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(YFl(this.qsH));
        setCanceledOnTouchOutside(false);
        m59748Sg();
        YFl();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m59748Sg();
    }

    /* JADX INFO: renamed from: tN */
    public DialogC6829Sg m59750tN(String str) {
        this.YoT = str;
        return this;
    }
}
