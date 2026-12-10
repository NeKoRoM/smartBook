package com.bytedance.sdk.component.adexpress.p125wN;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.component.sdk.annotation.UiThread;
import com.bytedance.sdk.component.adexpress.InterfaceC6075tN;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.adexpress.p116Sg.AlY;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p116Sg.DSW;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT;
import com.bytedance.sdk.component.adexpress.p116Sg.pDU;
import com.bytedance.sdk.component.adexpress.p116Sg.qsH;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.component.utils.C6129eT;
import com.json.InterfaceC13347c3;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class YFl implements AlY<com.bytedance.sdk.component.NjR.AlY>, InterfaceC5984eT, com.bytedance.sdk.component.adexpress.YFl, com.bytedance.sdk.component.adexpress.theme.YFl {
    private String DSW;

    /* JADX INFO: renamed from: GA */
    private boolean f64548GA;
    private volatile DSW NjR;

    /* JADX INFO: renamed from: Sg */
    protected boolean f64549Sg;
    protected JSONObject YFl;
    private C5982GA YoT;

    /* JADX INFO: renamed from: eT */
    private qsH f64550eT;

    /* JADX INFO: renamed from: nc */
    private boolean f64551nc;
    private int pDU;
    private String qsH;

    /* JADX INFO: renamed from: tN */
    protected com.bytedance.sdk.component.NjR.AlY f64552tN;

    /* JADX INFO: renamed from: vc */
    private Context f64553vc;
    protected int AlY = 8;

    /* JADX INFO: renamed from: wN */
    protected AtomicBoolean f64554wN = new AtomicBoolean(false);

    /* JADX INFO: renamed from: EH */
    private boolean f64547EH = false;

    public YFl(Context context, C5982GA c5982ga, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.f64551nc = false;
        this.f64553vc = context;
        this.YoT = c5982ga;
        this.DSW = c5982ga.AlY();
        themeStatusBroadcastReceiver.YFl(this);
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            YoT();
            return;
        }
        com.bytedance.sdk.component.NjR.AlY alYM57398GA = m57398GA();
        this.f64552tN = alYM57398GA;
        if (alYM57398GA != null) {
            this.f64551nc = true;
            Log.d("WebViewRender", "initWebView: reuse WebView");
        } else {
            Log.d("WebViewRender", "initWebView: create WebView");
            if (com.bytedance.sdk.component.adexpress.AlY.YFl() != null) {
                this.f64552tN = new com.bytedance.sdk.component.NjR.AlY(com.bytedance.sdk.component.adexpress.AlY.YFl());
            }
        }
    }

    /* JADX INFO: renamed from: GA */
    private com.bytedance.sdk.component.NjR.AlY m57398GA() {
        return this.YoT.VOe() ? C6105wN.YFl().YFl(this.f64553vc, this.DSW) : C6105wN.YFl().m57405Sg(this.f64553vc, this.DSW);
    }

    /* JADX INFO: renamed from: Sg */
    private int m57399Sg(Activity activity) {
        return activity.hashCode();
    }

    @UiThread
    private void YFl(float f3, float f4) {
        this.YoT.m56952wN().mo56985wN();
        if (mo56938tN() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) YFl().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            YFl().setLayoutParams(layoutParams);
            return;
        }
        int iYFl = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64553vc, f3);
        int iYFl2 = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64553vc, f4);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) YFl().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iYFl, iYFl2);
        }
        layoutParams2.width = iYFl;
        layoutParams2.height = iYFl2;
        YFl().setLayoutParams(layoutParams2);
    }

    private void YFl(int i3, String str) {
        if (this.NjR != null) {
            this.NjR.YFl(i3, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(pDU pdu, float f3, float f4) {
        pdu.m57000eT();
        boolean z2 = this.f64549Sg;
        if (!z2 || this.f64548GA) {
            if (!z2) {
                C6105wN.YFl().m57412wN(this.f64552tN);
            }
            YFl(pdu.m57000eT(), pdu.m57001nc());
        } else {
            YFl(f3, f4);
            YFl(this.AlY);
            if (this.NjR != null) {
                this.NjR.YFl(YFl(), pdu);
            }
        }
    }

    private void YoT() {
        if (this.f64553vc == null && com.bytedance.sdk.component.adexpress.AlY.YFl() != null) {
            this.f64553vc = com.bytedance.sdk.component.adexpress.AlY.YFl();
        }
        if (this.f64553vc != null) {
            com.bytedance.sdk.component.NjR.AlY alYM57398GA = m57398GA();
            this.f64552tN = alYM57398GA;
            if (alYM57398GA == null) {
                Log.d("WebViewRender", "initWebView: create WebView by act");
                this.f64552tN = new com.bytedance.sdk.component.NjR.AlY(new MutableContextWrapper(this.f64553vc.getApplicationContext()));
            } else {
                this.f64551nc = true;
                Log.d("WebViewRender", "initWebView: reuse WebView");
            }
        }
    }

    private void pDU() {
        if (this.YoT.VOe()) {
            C6105wN.YFl().m57408Sg(this.f64552tN);
        } else {
            C6105wN.YFl().m57410tN(this.f64552tN);
        }
    }

    public void AlY() {
        if (this.f64554wN.get()) {
            return;
        }
        this.f64554wN.set(true);
        DSW();
        if (this.f64552tN.getParent() != null) {
            ((ViewGroup) this.f64552tN.getParent()).removeView(this.f64552tN);
        }
        if (this.f64549Sg) {
            pDU();
        } else {
            C6105wN.YFl().m57412wN(this.f64552tN);
        }
    }

    public abstract void DSW();

    protected void NjR() {
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.NjR.AlY mo56939wN() {
        return YFl();
    }

    /* JADX INFO: renamed from: Sg */
    public void m57401Sg(boolean z2) {
        this.f64547EH = z2;
    }

    public com.bytedance.sdk.component.NjR.AlY YFl() {
        return this.f64552tN;
    }

    public abstract void YFl(int i3);

    @Override // com.bytedance.sdk.component.adexpress.YFl
    public void YFl(Activity activity) {
        if (this.pDU == 0 || activity == null || activity.hashCode() != this.pDU) {
            return;
        }
        AlY();
        mo57403nc();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT
    public void YFl(View view, int i3, InterfaceC6075tN interfaceC6075tN) {
        qsH qsh = this.f64550eT;
        if (qsh != null) {
            qsh.YFl(view, i3, interfaceC6075tN);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    public void YFl(DSW dsw) {
        this.NjR = dsw;
        if (YFl() == null || YFl().getWebView() == null) {
            DSW dsw2 = this.NjR;
            StringBuilder sb = new StringBuilder("SSWebview null is ");
            sb.append(YFl() == null);
            sb.append(" or Webview is null");
            dsw2.YFl(102, sb.toString());
            return;
        }
        if (TextUtils.isEmpty(this.qsH)) {
            this.NjR.YFl(102, "url is empty");
            return;
        }
        if (this.YoT.VOe()) {
            if (mo56938tN() == 9 && !C5991Sg.m57019Sg(this.YFl)) {
                DSW dsw3 = this.NjR;
                StringBuilder sb2 = new StringBuilder("data null is ");
                sb2.append(this.YFl == null);
                dsw3.YFl(InterfaceC13347c3.d.b.f99513d, sb2.toString());
                return;
            }
        } else {
            if (!this.f64547EH && !C5991Sg.YFl(this.YFl)) {
                DSW dsw4 = this.NjR;
                StringBuilder sb3 = new StringBuilder("data null is ");
                sb3.append(this.YFl == null);
                dsw4.YFl(InterfaceC13347c3.d.b.f99513d, sb3.toString());
                return;
            }
            if (this.f64547EH && !C5991Sg.m57022tN(this.YFl)) {
                DSW dsw5 = this.NjR;
                StringBuilder sb4 = new StringBuilder("choice ad data null is ");
                sb4.append(this.YFl == null);
                dsw5.YFl(InterfaceC13347c3.d.b.f99513d, sb4.toString());
                return;
            }
        }
        this.YoT.m56952wN().YFl(this.f64551nc);
        if (!this.f64551nc) {
            com.bytedance.sdk.component.NjR.AlY alYYFl = YFl();
            alYYFl.m56770GA();
            this.YoT.m56952wN();
            alYYFl.m56772a_(this.qsH);
            return;
        }
        try {
            this.f64552tN.m56770GA();
            this.YoT.m56952wN();
            C6129eT.YFl(this.f64552tN.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
        } catch (Exception e3) {
            C6105wN.YFl().m57412wN(this.f64552tN);
            this.NjR.YFl(102, "load exception is " + e3.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT
    public void YFl(final pDU pdu) {
        if (pdu == null) {
            if (this.NjR != null) {
                this.NjR.YFl(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean zM57004tN = pdu.m57004tN();
        final float fAlY = (float) pdu.AlY();
        final float fM57007wN = (float) pdu.m57007wN();
        if (mo56938tN() != 0 || (fAlY > 0.0f && fM57007wN > 0.0f)) {
            this.f64549Sg = zM57004tN;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                YFl(pdu, fAlY, fM57007wN);
                return;
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.wN.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        YFl.this.YFl(pdu, fAlY, fM57007wN);
                    }
                });
                return;
            }
        }
        if (this.NjR != null) {
            this.NjR.YFl(105, "width is " + fAlY + "height is " + fM57007wN);
        }
    }

    public void YFl(qsH qsh) {
        this.f64550eT = qsh;
    }

    public void YFl(String str) {
        this.qsH = str;
    }

    public void YFl(JSONObject jSONObject) {
        this.YFl = jSONObject;
    }

    public void YFl(boolean z2) {
        this.f64548GA = z2;
    }

    /* JADX INFO: renamed from: eT */
    public C5982GA m57402eT() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: nc */
    protected void mo57403nc() {
    }

    public void qsH() {
        NjR();
        Activity activityYFl = C6125Sg.YFl(this.f64552tN);
        if (activityYFl != null) {
            this.pDU = m57399Sg(activityYFl);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    /* JADX INFO: renamed from: tN */
    public int mo56938tN() {
        return 0;
    }

    /* JADX INFO: renamed from: vc */
    public void mo57404vc() {
        if (YFl() == null) {
            return;
        }
        try {
            YFl().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }
}
