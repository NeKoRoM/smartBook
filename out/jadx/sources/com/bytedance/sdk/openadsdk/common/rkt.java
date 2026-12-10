package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class rkt extends Dialog {

    /* JADX INFO: renamed from: Sg */
    private static final String[] f65628Sg = {"SDK version", "App", "App version", "OS", "Device", "Creative info"};
    private TextView AlY;
    private final Handler YFl;

    /* JADX INFO: renamed from: tN */
    private String f65629tN;

    /* JADX INFO: renamed from: vc */
    private ImageView f65630vc;

    /* JADX INFO: renamed from: wN */
    private Button f65631wN;

    public rkt(@NonNull Context context) {
        super(context, C6133qO.m57507vc(context, "tt_privacy_dialog_theme_ad_report"));
        this.YFl = new Handler(Looper.getMainLooper());
        this.f65629tN = "";
    }

    /* JADX INFO: renamed from: Sg */
    private void m58277Sg() {
        final String strM60132wN = Sco.m60132wN();
        final String strDSW = Sco.DSW();
        final String str = "Android " + Build.VERSION.RELEASE;
        final String str2 = Build.BRAND + " " + Build.MODEL;
        this.f65631wN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.rkt.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClipboardManager clipboardManager = (ClipboardManager) rkt.this.getContext().getSystemService("clipboard");
                if (clipboardManager != null) {
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = {BuildConfig.VERSION_NAME, strM60132wN, strDSW, str, str2, rkt.this.f65629tN};
                    for (int i3 = 0; i3 < rkt.f65628Sg.length; i3++) {
                        sb.append(rkt.f65628Sg[i3]);
                        sb.append(": ");
                        sb.append(strArr[i3]);
                        sb.append("\n");
                    }
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("pangle sdk build info", sb));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        this.f65630vc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.rkt.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                rkt.this.AlY.setText("loading ...");
                rkt.this.cancel();
            }
        });
    }

    private int YFl(float f3) {
        return C6957GS.m60090tN(getContext(), f3);
    }

    private View YFl(Context context) {
        C6826wN c6826wN = new C6826wN(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        c6826wN.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_ad_report_info_bg"));
        c6826wN.setOrientation(1);
        c6826wN.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.p176wN.DSW dsw = new com.bytedance.sdk.openadsdk.core.p176wN.DSW(context);
        dsw.setLayoutParams(new ViewGroup.LayoutParams(-1, YFl(44.0f)));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(YFl(191.0f), YFl(24.0f));
        layoutParams2.addRule(13);
        qsh.setGravity(17);
        qsh.setText("Ad Report");
        qsh.setTextColor(Color.parseColor("#161823"));
        qsh.setTextSize(1, 17.0f);
        qsh.setLayoutParams(layoutParams2);
        this.f65630vc = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(YFl(40.0f), YFl(44.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = YFl(8.0f);
        this.f65630vc.setPadding(YFl(12.0f), YFl(14.0f), YFl(12.0f), YFl(14.0f));
        this.f65630vc.setImageResource(C6133qO.AlY(context, "tt_ad_xmark"));
        this.f65630vc.setLayoutParams(layoutParams3);
        View view = new View(context);
        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, YFl(0.5f));
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        view.setLayoutParams(layoutParams4);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.leftMargin = YFl(16.0f);
        layoutParams5.rightMargin = YFl(16.0f);
        layoutParams5.weight = 1.0f;
        layoutParams5.setMarginStart(YFl(16.0f));
        layoutParams5.setMarginEnd(YFl(16.0f));
        scrollView.setLayoutParams(layoutParams5);
        C6826wN c6826wN2 = new C6826wN(context);
        ViewGroup.LayoutParams layoutParams6 = new ViewGroup.LayoutParams(-1, -1);
        c6826wN2.setOrientation(1);
        c6826wN2.setLayoutParams(layoutParams6);
        String strM60132wN = Sco.m60132wN();
        String strDSW = Sco.DSW();
        String str = "Android " + Build.VERSION.RELEASE;
        String str2 = Build.BRAND + " " + Build.MODEL;
        C6826wN c6826wNYFl = YFl(context, "SDK version", BuildConfig.VERSION_NAME);
        C6826wN c6826wNYFl2 = YFl(context, "App", strM60132wN);
        C6826wN c6826wNYFl3 = YFl(context, "App version", strDSW);
        C6826wN c6826wNYFl4 = YFl(context, "OS", str);
        C6826wN c6826wNYFl5 = YFl(context, "Device", str2);
        C6826wN c6826wNYFl6 = YFl(context, "Creative info", "loading ...");
        C6826wN c6826wN3 = new C6826wN(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, YFl(76.0f));
        c6826wN3.setBackgroundColor(-1);
        c6826wN3.setLayoutParams(layoutParams7);
        this.f65631wN = new Button(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -1);
        int iYFl = YFl(16.0f);
        layoutParams8.setMargins(iYFl, iYFl, iYFl, iYFl);
        this.f65631wN.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_ad_report_info_button_bg"));
        this.f65631wN.setText("copy all");
        this.f65631wN.setTextColor(Color.parseColor("#333333"));
        this.f65631wN.setTextSize(14.0f);
        this.f65631wN.setLayoutParams(layoutParams8);
        c6826wN.addView(dsw);
        dsw.addView(qsh);
        dsw.addView(this.f65630vc);
        c6826wN.addView(view);
        c6826wN.addView(scrollView);
        scrollView.addView(c6826wN2);
        c6826wN2.addView(c6826wNYFl);
        c6826wN2.addView(c6826wNYFl2);
        c6826wN2.addView(c6826wNYFl3);
        c6826wN2.addView(c6826wNYFl4);
        c6826wN2.addView(c6826wNYFl5);
        c6826wN2.addView(c6826wNYFl6);
        c6826wN.addView(c6826wN3);
        c6826wN3.addView(this.f65631wN);
        return c6826wN;
    }

    private C6826wN YFl(Context context, String str, String str2) {
        C6826wN c6826wN = new C6826wN(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, str.equals("Creative info") ? -2 : YFl(74.0f));
        c6826wN.setOrientation(1);
        c6826wN.setPadding(0, YFl(16.0f), 0, YFl(16.0f));
        c6826wN.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = YFl(7.0f);
        qsh.setIncludeFontPadding(false);
        qsh.setText(str);
        qsh.setTextColor(Color.parseColor("#333333"));
        qsh.setTextSize(16.0f);
        qsh.setTypeface(Typeface.defaultFromStyle(1));
        qsh.setLayoutParams(layoutParams2);
        c6826wN.addView(qsh);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        if (str.equals("Creative info")) {
            this.AlY = qsh2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        qsh2.setIncludeFontPadding(false);
        qsh2.setTextColor(Color.parseColor("#666666"));
        qsh2.setText(str2);
        qsh2.setTextSize(14.0f);
        qsh2.setLayoutParams(layoutParams3);
        c6826wN.addView(qsh2);
        return c6826wN;
    }

    public void YFl(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f65629tN = com.bytedance.sdk.component.utils.YFl.YFl(new JSONObject(str)).toString();
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTPrivacyAdReportDialog", e3.getMessage());
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(YFl(getContext()), new ViewGroup.LayoutParams(C6957GS.m60089tN(getContext()), (int) (((double) C6957GS.AlY(getContext())) * 0.9d)));
        m58277Sg();
        if (getWindow() != null) {
            getWindow().setGravity(80);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            this.YFl.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.rkt.3
                @Override // java.lang.Runnable
                public void run() {
                    rkt.this.AlY.setText(rkt.this.f65629tN);
                }
            }, 1000L);
        } catch (Exception e3) {
            ApmHelper.reportCustomError("showPrivacyAdReportDialogError", "showPrivacyAdReportDialogError", e3);
        }
    }
}
