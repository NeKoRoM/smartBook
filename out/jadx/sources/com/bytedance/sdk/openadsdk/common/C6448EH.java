package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6834vc;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.EH */
/* JADX INFO: loaded from: classes2.dex */
public class C6448EH {
    private final String AlY;
    private ImageView DSW;

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.component.NjR.AlY f65598Sg;
    private final LinearLayout YFl;
    private C6834vc.YFl qsH;

    /* JADX INFO: renamed from: tN */
    private final Wwa f65599tN;

    /* JADX INFO: renamed from: vc */
    private ImageView f65600vc;

    /* JADX INFO: renamed from: wN */
    private final Context f65601wN;

    public C6448EH(Context context, LinearLayout linearLayout, com.bytedance.sdk.component.NjR.AlY alY, Wwa wwa, String str) {
        this.f65601wN = context;
        this.YFl = linearLayout;
        this.f65598Sg = alY;
        this.f65599tN = wwa;
        this.AlY = str;
        m58248tN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58246Sg(String str) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f65598Sg.getWebView() != null && (webBackForwardListCopyBackForwardList = this.f65598Sg.getWebView().copyBackForwardList()) != null) {
                String url = webBackForwardListCopyBackForwardList.getItemAtIndex(webBackForwardListCopyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.f65598Sg.getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("first_page", Integer.valueOf(webBackForwardListCopyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        C6247tN.YFl(System.currentTimeMillis(), this.f65599tN, this.AlY, str, jSONObject, (com.bytedance.sdk.openadsdk.AlY.DSW) null, (com.bytedance.sdk.openadsdk.AlY.p144Sg.YFl) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f65598Sg.getWebView() != null && (webBackForwardListCopyBackForwardList = this.f65598Sg.getWebView().copyBackForwardList()) != null) {
                int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
                String url = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.f65598Sg.getUrl();
                }
                String url2 = str.equals(ToolBar.BACKWARD) ? webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl() : "";
                int i3 = 1;
                if (str.equals(ToolBar.FORWARD)) {
                    url2 = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex + 1).getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("next_url", url2);
                if (webBackForwardListCopyBackForwardList.getCurrentIndex() != 0) {
                    i3 = 0;
                }
                jSONObject2.putOpt("first_page", Integer.valueOf(i3));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        C6247tN.YFl(System.currentTimeMillis(), this.f65599tN, this.AlY, str, jSONObject, (com.bytedance.sdk.openadsdk.AlY.DSW) null, (com.bytedance.sdk.openadsdk.AlY.p144Sg.YFl) null);
    }

    /* JADX INFO: renamed from: tN */
    private void m58248tN() {
        this.f65600vc = (ImageView) this.YFl.findViewById(C6956GA.f67460UT);
        this.DSW = (ImageView) this.YFl.findViewById(C6956GA.DjU);
        ImageView imageView = (ImageView) this.YFl.findViewById(C6956GA.f67464YP);
        ImageView imageView2 = (ImageView) this.YFl.findViewById(C6956GA.f67504rE);
        this.f65600vc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.EH.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C6448EH.this.f65598Sg == null || !C6448EH.this.f65598Sg.m56779wN()) {
                    return;
                }
                if (C6448EH.this.qsH != null) {
                    C6448EH.this.qsH.YFl();
                }
                C6448EH.this.YFl(ToolBar.BACKWARD);
                C6448EH.this.f65598Sg.m56778vc();
            }
        });
        this.DSW.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.EH.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C6448EH.this.f65598Sg == null || !C6448EH.this.f65598Sg.DSW()) {
                    return;
                }
                C6448EH.this.YFl(ToolBar.FORWARD);
                C6448EH.this.f65598Sg.qsH();
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.EH.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C6448EH.this.f65598Sg != null) {
                    C6448EH.this.m58246Sg(ToolBar.REFRESH);
                    C6448EH.this.f65598Sg.AlY();
                }
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.EH.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C6448EH.this.f65598Sg != null) {
                    C6448EH.this.m58246Sg("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = C6448EH.this.f65598Sg.getUrl();
                    if (TextUtils.isEmpty(url)) {
                        return;
                    }
                    intent.setData(Uri.parse(url));
                    C6125Sg.YFl(C6448EH.this.f65601wN, intent, null);
                }
            }
        });
        this.YFl.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.EH.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.f65600vc.setClickable(false);
        this.DSW.setClickable(false);
        ImageView imageView3 = this.f65600vc;
        int color = Color.parseColor("#A8FFFFFF");
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView3.setColorFilter(color, mode);
        this.DSW.setColorFilter(Color.parseColor("#A8FFFFFF"), mode);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58249Sg() {
        if (this.YFl.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.YFl, "alpha", 1.0f, 0.0f).setDuration(300L).start();
        }
    }

    public void YFl() {
        if (this.YFl.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.YFl, "alpha", 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    public void YFl(WebView webView, C6834vc.YFl yFl) {
        this.qsH = yFl;
        try {
            if (this.f65600vc != null) {
                if (webView.canGoBack()) {
                    this.f65600vc.setClickable(true);
                    this.f65600vc.clearColorFilter();
                } else {
                    this.f65600vc.setClickable(false);
                    this.f65600vc.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.DSW != null) {
                if (webView.canGoForward()) {
                    this.DSW.setClickable(true);
                    this.DSW.clearColorFilter();
                } else {
                    this.DSW.setClickable(false);
                    this.DSW.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
