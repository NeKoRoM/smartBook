package com.facebook.ads.redexgen.core;

import android.webkit.WebView;
import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c0 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9366c0 implements InterfaceC74706X {
    public final C71681b A00;
    public final InterfaceC71821p A01;
    public final C74786f A02;
    public final C9237Zs A03;
    public final boolean A04;

    public C9366c0(C9237Zs c9237Zs, InterfaceC71821p interfaceC71821p, C74786f c74786f, C71681b c71681b, boolean z2) {
        this.A03 = c9237Zs;
        this.A01 = interfaceC71821p;
        this.A02 = c74786f;
        this.A00 = c71681b;
        this.A04 = z2;
    }

    private final void A00() {
        WebView webView = new WebView(this.A03);
        webView.getSettings().setCacheMode(1);
        C71831q playableWebViewClient = new C71831q(this.A00, this.A01, this.A04);
        webView.setWebViewClient(playableWebViewClient);
        webView.loadUrl(this.A00.A0F());
        playableWebViewClient.A03();
    }

    private void A01(boolean z2) {
        if (this.A00.A0A() == EnumC71691c.A05) {
            A00();
            return;
        }
        String strA0F = this.A00.A0F();
        if (z2) {
            C74786f c74786f = this.A02;
            String markupUrlResult = this.A00.A0F();
            strA0F = c74786f.A0R(markupUrlResult);
        }
        this.A00.A0K(strA0F);
        this.A01.AD3();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABT() {
        if (this.A04) {
            this.A01.AD2(AdError.CACHE_ERROR);
        } else {
            A01(false);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABc() {
        A01(true);
    }
}
