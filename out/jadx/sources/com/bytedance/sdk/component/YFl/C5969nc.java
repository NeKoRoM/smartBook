package com.bytedance.sdk.component.YFl;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.bytedance.sdk.component.YFl.nc */
/* JADX INFO: loaded from: classes6.dex */
public class C5969nc {
    qsH AlY;
    boolean DSW;

    /* JADX INFO: renamed from: EH */
    boolean f64051EH;
    InterfaceC5961GA NjR;

    /* JADX INFO: renamed from: Sg */
    YFl f64053Sg;
    WebView YFl;

    /* JADX INFO: renamed from: nc */
    pDU f64055nc;
    boolean pDU;
    boolean qsH;
    InterfaceC5967eT.YFl rkt;

    /* JADX INFO: renamed from: vc */
    boolean f64057vc;

    /* JADX INFO: renamed from: wN */
    Context f64058wN;

    /* JADX INFO: renamed from: tN */
    String f64056tN = "IESJSBridge";

    /* JADX INFO: renamed from: eT */
    String f64054eT = "host";
    final Set<String> YoT = new LinkedHashSet();

    /* JADX INFO: renamed from: GA */
    final Set<String> f64052GA = new LinkedHashSet();

    C5969nc() {
    }

    C5969nc(WebView webView) {
        this.YFl = webView;
    }

    /* JADX INFO: renamed from: tN */
    private void m56878tN() {
        if ((this.YFl == null && !this.pDU && this.f64053Sg == null) || ((TextUtils.isEmpty(this.f64056tN) && this.YFl != null) || this.AlY == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    /* JADX INFO: renamed from: Sg */
    public C5968lG m56879Sg() {
        m56878tN();
        return new C5968lG(this);
    }

    /* JADX INFO: renamed from: Sg */
    public C5969nc m56880Sg(boolean z2) {
        this.DSW = z2;
        return this;
    }

    public C5969nc YFl() {
        this.f64051EH = true;
        return this;
    }

    public C5969nc YFl(YFl yFl) {
        this.f64053Sg = yFl;
        return this;
    }

    public C5969nc YFl(YoT yoT) {
        this.AlY = qsH.YFl(yoT);
        return this;
    }

    public C5969nc YFl(String str) {
        this.f64056tN = str;
        return this;
    }

    public C5969nc YFl(boolean z2) {
        this.f64057vc = z2;
        return this;
    }
}
