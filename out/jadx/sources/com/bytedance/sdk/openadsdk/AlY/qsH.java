package com.bytedance.sdk.openadsdk.AlY;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.NjR.C5931Sg;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qsH {
    private final WebView DSW;
    private long NjR;
    private final Wwa YFl;

    /* JADX INFO: renamed from: vc */
    private int f65069vc;

    /* JADX INFO: renamed from: wN */
    private int f65070wN;
    private String qsH = "landingpage";

    /* JADX INFO: renamed from: Sg */
    private final Map<Integer, Long> f65067Sg = new HashMap();

    /* JADX INFO: renamed from: tN */
    private final List<Integer> f65068tN = new ArrayList();
    private final Map<Integer, String> AlY = new HashMap();

    public qsH(Wwa wwa, WebView webView) {
        this.YFl = wwa;
        this.DSW = webView;
    }

    /* JADX INFO: renamed from: Sg */
    private void m57899Sg(boolean z2) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = this.DSW.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                if (z2) {
                    this.f65070wN = webBackForwardListCopyBackForwardList.getCurrentIndex() + 1;
                } else {
                    this.f65069vc = webBackForwardListCopyBackForwardList.getCurrentIndex() + 1;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("ArbitrageLandingLog", th.toString());
        }
    }

    private boolean YFl(boolean z2) {
        int i3 = z2 ? this.f65070wN : this.f65069vc;
        m57899Sg(z2);
        int i4 = z2 ? this.f65070wN : this.f65069vc;
        return i4 > 0 && i4 != i3;
    }

    public void AlY(String str) {
        this.qsH = str;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57900Sg(String str) {
        if (YFl(false)) {
            C6247tN.YFl(this.YFl, this.qsH, this.f65070wN, str, SystemClock.elapsedRealtime() - this.NjR);
        }
    }

    public void YFl(WebView webView, String str) {
        Wwa wwa = this.YFl;
        if (wwa == null || !C5931Sg.YFl(wwa.mo59333nc().m59512tN(), str)) {
            return;
        }
        String str2 = this.AlY.get(Integer.valueOf(this.f65070wN));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        C6247tN.YFl(this.YFl, this.qsH, this.f65070wN, str2, str, 2);
    }

    public void YFl(String str) {
        if (YFl(true)) {
            C6247tN.YFl(this.YFl, this.qsH, this.f65070wN, str);
            this.AlY.put(Integer.valueOf(this.f65070wN), str);
            this.NjR = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m57901tN(String str) {
        String str2 = this.AlY.get(Integer.valueOf(this.f65070wN));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = str2;
        int i3 = this.f65070wN;
        if (i3 > 0) {
            C6247tN.YFl(this.YFl, this.qsH, i3, str3, str, 1);
        }
    }
}
