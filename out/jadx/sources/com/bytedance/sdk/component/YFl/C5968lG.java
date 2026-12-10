package com.bytedance.sdk.component.YFl;

import android.webkit.WebView;
import com.bytedance.component.sdk.annotation.UiThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.YFl.lG */
/* JADX INFO: loaded from: classes5.dex */
public class C5968lG {
    static C5962Ne YFl;
    private final C5969nc AlY;

    /* JADX INFO: renamed from: Sg */
    private final YFl f64047Sg;

    /* JADX INFO: renamed from: tN */
    private final WebView f64048tN;

    /* JADX INFO: renamed from: vc */
    private volatile boolean f64049vc;

    /* JADX INFO: renamed from: wN */
    private final List<pDU> f64050wN;

    C5968lG(C5969nc c5969nc) {
        ArrayList arrayList = new ArrayList();
        this.f64050wN = arrayList;
        this.f64049vc = false;
        this.AlY = c5969nc;
        if (c5969nc.qsH && YFl != null) {
            throw null;
        }
        if (c5969nc.YFl != null) {
            YFl yFl = c5969nc.f64053Sg;
            if (yFl == null) {
                this.f64047Sg = new UZM();
            } else {
                this.f64047Sg = yFl;
            }
        } else {
            this.f64047Sg = c5969nc.f64053Sg;
        }
        this.f64047Sg.YFl(c5969nc, (wXo) null);
        this.f64048tN = c5969nc.YFl;
        arrayList.add(c5969nc.f64055nc);
        C5966bZ.YFl(c5969nc.DSW);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56877Sg() {
        if (this.f64049vc) {
            NjR.YFl(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    public static C5969nc YFl(WebView webView) {
        return new C5969nc(webView);
    }

    public C5968lG YFl(String str, AlY.InterfaceC5957Sg interfaceC5957Sg) {
        return YFl(str, (String) null, interfaceC5957Sg);
    }

    public C5968lG YFl(String str, AbstractC5974wN<?, ?> abstractC5974wN) {
        return YFl(str, (String) null, abstractC5974wN);
    }

    @UiThread
    public C5968lG YFl(String str, String str2, AlY.InterfaceC5957Sg interfaceC5957Sg) {
        m56877Sg();
        this.f64047Sg.DSW.YFl(str, interfaceC5957Sg);
        return this;
    }

    @UiThread
    public C5968lG YFl(String str, String str2, AbstractC5974wN<?, ?> abstractC5974wN) {
        m56877Sg();
        this.f64047Sg.DSW.YFl(str, abstractC5974wN);
        return this;
    }

    public void YFl() {
        if (this.f64049vc) {
            return;
        }
        this.f64047Sg.mo56870Sg();
        this.f64049vc = true;
        Iterator<pDU> it = this.f64050wN.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
