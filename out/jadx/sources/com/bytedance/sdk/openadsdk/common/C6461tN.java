package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.NjR.C5931Sg;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C6461tN implements HandlerC6128bZ.YFl {
    private final com.bytedance.sdk.component.NjR.AlY AlY;

    /* JADX INFO: renamed from: EH */
    private boolean f65635EH;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private final boolean f65637Sg;
    private final Wwa YFl;
    private int aIu;

    /* JADX INFO: renamed from: eT */
    private String f65638eT;

    /* JADX INFO: renamed from: lG */
    private boolean f65639lG;

    /* JADX INFO: renamed from: nc */
    private long f65640nc;
    private int pDU;
    private float qsH;
    private long rkt;

    /* JADX INFO: renamed from: tN */
    private WebView f65642tN;

    /* JADX INFO: renamed from: wN */
    private C6450Sg f65644wN;

    /* JADX INFO: renamed from: vc */
    private String f65643vc = "landingpage";
    private final Handler DSW = new HandlerC6128bZ(com.bytedance.sdk.openadsdk.core.pDU.m59522Sg().getLooper(), this);
    private final AtomicBoolean YoT = new AtomicBoolean(false);

    /* JADX INFO: renamed from: GA */
    private Pattern f65636GA = null;

    /* JADX INFO: renamed from: qO */
    private long f65641qO = -1;
    private final List<Integer> Wwa = new ArrayList();

    public C6461tN(Wwa wwa, com.bytedance.sdk.component.NjR.AlY alY, String str, boolean z2) {
        this.YFl = wwa;
        this.AlY = alY;
        this.f65637Sg = z2;
        YFl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void AlY() {
        if (C6979mn.m60185wN()) {
            m58287wN();
        } else {
            com.bytedance.sdk.component.utils.DSW.m57468Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.tN.2
                @Override // java.lang.Runnable
                public void run() {
                    C6461tN.this.m58287wN();
                }
            });
        }
    }

    private int DSW() {
        try {
            return this.f65642tN.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m58278Sg() {
        Handler handler = this.DSW;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.NjR);
        }
    }

    private void YFl() {
        com.bytedance.sdk.component.NjR.AlY alY = this.AlY;
        if (alY != null) {
            this.f65642tN = alY.getWebView();
            View arbitrageLoadingView = this.AlY.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof C6450Sg) {
                this.f65644wN = (C6450Sg) arbitrageLoadingView;
            }
        }
        this.NjR = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().ECi();
        this.qsH = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().VJb();
    }

    private void YFl(final int i3) {
        com.bytedance.sdk.component.utils.DSW.m57468Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.tN.4
            @Override // java.lang.Runnable
            public void run() {
                if (C6461tN.this.f65644wN != null) {
                    C6461tN.this.YoT.set(false);
                    C6461tN.this.f65644wN.YFl(C6461tN.this.YFl, C6461tN.this.f65643vc, i3, C6461tN.this.f65638eT, C6461tN.this.f65640nc, C6461tN.this.f65635EH, C6461tN.this.pDU, C6461tN.this.rkt);
                    C6461tN.this.pDU = 0;
                }
            }
        });
        m58282tN();
    }

    private void YFl(int i3, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i3);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        C6247tN.m57916tN(this.YFl, this.f65643vc, jSONObject);
    }

    private boolean YFl(int i3, int i4) {
        if (i3 < i4 || this.Wwa.contains(Integer.valueOf(i4)) || this.aIu < 2) {
            return false;
        }
        this.Wwa.add(Integer.valueOf(i4));
        return true;
    }

    private void qsH() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.f65641qO);
            jSONObject.put("loading_show_timestamp", this.rkt);
            WebView webView = this.f65642tN;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        C6247tN.m57911Sg(this.YFl, this.f65643vc, jSONObject);
    }

    /* JADX INFO: renamed from: tN */
    private void m58282tN() {
        Handler handler = this.DSW;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vc */
    public boolean m58285vc() {
        return DSW() > 0 && !this.YoT.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: wN */
    public void m58287wN() {
        this.f65635EH = false;
        if (this.YoT.getAndSet(true)) {
            return;
        }
        this.f65640nc = SystemClock.elapsedRealtime();
        this.rkt = System.currentTimeMillis();
        qsH();
        WebView webView = this.f65642tN;
        if (webView != null) {
            this.f65638eT = webView.getUrl();
        }
        C6450Sg c6450Sg = this.f65644wN;
        if (c6450Sg == null) {
            return;
        }
        c6450Sg.setVisibility(0);
        this.f65644wN.YFl(this.YFl);
        this.f65644wN.YFl();
        this.f65644wN.setAlpha(this.qsH);
        this.f65644wN.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.tN.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        m58282tN();
        m58278Sg();
    }

    /* JADX INFO: renamed from: Sg */
    public void m58288Sg(WebView webView, String str, boolean z2) {
        if (!z2 || this.f65644wN == null) {
            return;
        }
        YFl(1);
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        if (message.what == 1) {
            YFl(0);
        }
    }

    public void YFl(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.f65641qO = SystemClock.elapsedRealtime();
        }
    }

    public void YFl(WebView webView, int i3) {
        C6450Sg c6450Sg = this.f65644wN;
        if (c6450Sg != null) {
            c6450Sg.YFl(i3);
        }
        if (this.f65639lG) {
            if (YFl(i3, 30)) {
                YFl(30, webView);
            }
            if (YFl(i3, 50)) {
                YFl(50, webView);
            }
            if (YFl(i3, 70)) {
                YFl(70, webView);
            }
        }
        if (this.f65644wN == null || i3 != 100) {
            return;
        }
        YFl(1);
    }

    public void YFl(WebView webView, String str) {
        Wwa wwa = this.YFl;
        if (wwa == null || !C5931Sg.YFl(wwa.mo59333nc().m59512tN(), str)) {
            return;
        }
        this.pDU++;
        com.bytedance.sdk.component.utils.DSW.m57468Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.tN.1
            @Override // java.lang.Runnable
            public void run() {
                if (C6461tN.this.m58285vc()) {
                    C6461tN.this.AlY();
                }
            }
        });
    }

    public void YFl(WebView webView, String str, boolean z2) {
        if (z2 && m58285vc()) {
            AlY();
        }
    }

    public void YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f65643vc = str;
    }

    /* JADX INFO: renamed from: tN */
    public void m58289tN(WebView webView, String str, boolean z2) {
        this.Wwa.clear();
        this.f65639lG = z2;
        if (z2) {
            this.f65635EH = true;
        }
        this.aIu = DSW();
    }
}
