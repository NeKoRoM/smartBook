package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.rkt;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6846zB;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p176wN.C6825vc;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6833tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class TTWebsiteActivity extends TTBaseActivity {

    /* JADX INFO: renamed from: Sg */
    private rkt f65515Sg;
    private String YFl = null;

    /* JADX INFO: renamed from: tN */
    private WebView f65516tN;

    public static void YFl(Context context, Wwa wwa, String str) {
        if (context == null) {
            return;
        }
        C6247tN.YFl(System.currentTimeMillis(), wwa, str, "open_policy");
        if (TextUtils.isEmpty(C6707lG.AlY().Sco())) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTWebsiteActivity.class);
        if (wwa != null) {
            intent.putExtra("_extra_meta", wwa.Gmi().toString());
            intent.putExtra("_extra_glo_d", wwa.mo59265NZ());
        }
        C6125Sg.YFl(context, intent, null);
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C6707lG.m59191Sg(getApplicationContext());
        if (!pDU.m59525wN()) {
            finish();
            return;
        }
        final String stringExtra = getIntent().getStringExtra("_extra_meta");
        String stringExtra2 = getIntent().getStringExtra("_extra_glo_d");
        C6826wN c6826wN = new C6826wN(this);
        c6826wN.setFitsSystemWindows(true);
        c6826wN.setBackgroundColor(-1);
        c6826wN.setId(520093726);
        c6826wN.setOrientation(1);
        c6826wN.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(c6826wN);
            int iM60090tN = C6957GS.m60090tN(this, 5.0f);
            int iM60090tN2 = C6957GS.m60090tN(this, 8.0f);
            int iM60090tN3 = C6957GS.m60090tN(this, 10.0f);
            int iM60090tN4 = C6957GS.m60090tN(this, 12.0f);
            int iM60090tN5 = C6957GS.m60090tN(this, 14.0f);
            int iM60090tN6 = C6957GS.m60090tN(this, 20.0f);
            int iM60090tN7 = C6957GS.m60090tN(this, 24.0f);
            int iM60090tN8 = C6957GS.m60090tN(this, 40.0f);
            int iM60090tN9 = C6957GS.m60090tN(this, 44.0f);
            int iM60090tN10 = C6957GS.m60090tN(this, 191.0f);
            DSW dsw = new DSW(this);
            dsw.setGravity(15);
            dsw.setLayoutParams(new LinearLayout.LayoutParams(-1, iM60090tN9));
            com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(this);
            alY.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM60090tN8, iM60090tN9);
            layoutParams.setMarginStart(iM60090tN2);
            alY.setLayoutParams(layoutParams);
            alY.setClickable(true);
            alY.setFocusable(true);
            alY.setPadding(iM60090tN5, iM60090tN4, iM60090tN5, iM60090tN4);
            alY.setImageDrawable(C6133qO.m57505tN(this, "tt_ad_arrow_backward"));
            final com.bytedance.sdk.openadsdk.core.p176wN.AlY alY2 = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(this);
            alY2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM60090tN8, iM60090tN9);
            layoutParams2.addRule(17, 520093720);
            alY2.setLayoutParams(layoutParams2);
            alY2.setClickable(true);
            alY2.setFocusable(true);
            alY2.setPadding(iM60090tN4, iM60090tN5, iM60090tN4, iM60090tN5);
            alY2.setImageDrawable(C6133qO.m57505tN(this, "tt_ad_xmark"));
            qsH qsh = new qsH(this);
            qsh.setId(C6956GA.SVa);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM60090tN10, iM60090tN7);
            layoutParams3.setMarginStart(iM60090tN);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            qsh.setLayoutParams(layoutParams3);
            qsh.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            qsh.setGravity(17);
            qsh.setSingleLine(true);
            qsh.setTextColor(Color.parseColor("#222222"));
            qsh.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.p176wN.AlY alY3 = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(this);
            alY3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iM60090tN8, iM60090tN9);
            layoutParams4.addRule(16, 520093742);
            alY3.setLayoutParams(layoutParams4);
            alY3.setPadding(iM60090tN3, iM60090tN4, iM60090tN3, iM60090tN4);
            alY3.setImageDrawable(C6133qO.m57505tN(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.p176wN.AlY alY4 = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(this);
            alY4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iM60090tN8, iM60090tN9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(iM60090tN2);
            alY4.setLayoutParams(layoutParams5);
            alY4.setPadding(iM60090tN4, iM60090tN6, iM60090tN4, iM60090tN6);
            alY4.setImageDrawable(C6133qO.m57505tN(this, "tt_ad_threedots"));
            final C6825vc c6825vc = new C6825vc(this, null, R.style.Widget.ProgressBar.Horizontal);
            c6825vc.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, C6957GS.m60090tN(this, 2.0f));
            layoutParams6.addRule(12);
            c6825vc.setLayoutParams(layoutParams6);
            c6825vc.setProgress(1);
            c6825vc.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, C6957GS.m60090tN(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            dsw.addView(alY);
            dsw.addView(alY2);
            dsw.addView(qsh);
            dsw.addView(alY3);
            dsw.addView(alY4);
            dsw.addView(c6825vc);
            dsw.addView(view);
            c6826wN.addView(dsw);
            try {
                WebView webView = new WebView(getApplicationContext());
                this.f65516tN = webView;
                webView.setBackgroundColor(-1);
                c6826wN.addView(this.f65516tN, new ViewGroup.LayoutParams(-1, -1));
                alY.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.f65516tN.canGoBack()) {
                            TTWebsiteActivity.this.f65516tN.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                alY2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                alY2.setVisibility(4);
                alY2.setClickable(false);
                qsh.setText(C6133qO.YFl(this, "tt_privacy_title"));
                alY3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.f65516tN.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return;
                        }
                        intent.setData(Uri.parse(url));
                        C6125Sg.YFl(TTWebsiteActivity.this, intent, null);
                    }
                });
                alY4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.f65515Sg == null) {
                            TTWebsiteActivity.this.f65515Sg = new rkt(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.f65515Sg.YFl(stringExtra);
                            TTWebsiteActivity.this.f65515Sg.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.f65515Sg.show();
                    }
                });
                if (C6707lG.AlY() != null) {
                    this.YFl = C6707lG.AlY().Sco();
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        String strEncode = URLEncoder.encode(stringExtra2);
                        if (this.YFl.contains("?")) {
                            this.YFl += "&gdid_encrypted=" + strEncode;
                        } else {
                            this.YFl += "?gdid_encrypted=" + strEncode;
                        }
                    }
                }
                if (this.YFl == null) {
                    finish();
                    return;
                }
                WebSettings settings = this.f65516tN.getSettings();
                settings.setMixedContentMode(0);
                try {
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(true);
                    settings.setSavePassword(false);
                    settings.setAllowFileAccess(false);
                } catch (Throwable unused) {
                }
                HashMap map = new HashMap();
                map.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
                try {
                    this.f65516tN.loadUrl(this.YFl, map);
                } catch (Throwable unused2) {
                    this.f65516tN.loadUrl(this.YFl);
                }
                this.f65516tN.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView2, int i3) {
                        super.onProgressChanged(webView2, i3);
                        if (c6825vc == null || TTWebsiteActivity.this.isFinishing()) {
                            return;
                        }
                        if (i3 != 100) {
                            c6825vc.setVisibility(0);
                            c6825vc.setProgress(i3);
                            return;
                        }
                        c6825vc.setVisibility(8);
                        if (webView2.canGoBack()) {
                            alY2.setVisibility(0);
                            alY2.setClickable(true);
                        } else {
                            alY2.setVisibility(4);
                            alY2.setClickable(false);
                        }
                    }
                });
                this.f65516tN.setWebViewClient(new com.bytedance.sdk.component.NjR.AlY.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView2, String str) {
                        super.onPageFinished(webView2, str);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, int i3, String str, String str2) {
                        super.onReceivedError(webView2, i3, str, str2);
                    }

                    @Override // android.webkit.WebViewClient
                    @RequiresApi
                    public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView2, webResourceRequest, webResourceError);
                        YoT.YFl("TTAD.TTWebsiteActivity", "onReceivedError invoke....onReceivedError=" + webResourceError.getErrorCode());
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                        YoT.YFl("TTAD.TTWebsiteActivity", "onReceivedHttpError invoke....errorResponse=".concat(String.valueOf(webResourceResponse)));
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                        if (webView2 == null || webResourceRequest == null) {
                            return false;
                        }
                        webView2.loadUrl(webResourceRequest.getUrl().toString());
                        return true;
                    }
                });
                C6833tN.m59760Sg(this.f65516tN);
            } catch (Exception e3) {
                YoT.YFl("TTAD.TTWebsiteActivity", "onCreate: ", e3);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        C6846zB.YFl(this.f65516tN);
        super.onDestroy();
    }
}
