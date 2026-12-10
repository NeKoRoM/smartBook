package com.bytedance.sdk.openadsdk.core.qsH;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class AlY {

    /* JADX INFO: renamed from: Sg */
    private static int f66825Sg;

    /* JADX INFO: renamed from: tN */
    private static volatile AlY f66826tN;
    private final List<C6769wN> YFl = new ArrayList();

    public static AlY YFl() {
        if (f66826tN == null) {
            synchronized (AlY.class) {
                try {
                    if (f66826tN == null) {
                        f66826tN = new AlY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f66826tN;
    }

    @Nullable
    /* JADX INFO: renamed from: Sg */
    public C6769wN m59530Sg() {
        C6769wN c6769wNRemove;
        if (m59532tN() > 0 && (c6769wNRemove = this.YFl.remove(0)) != null) {
            return c6769wNRemove;
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59531Sg(C6769wN c6769wN) {
        if (c6769wN != null) {
            if (this.YFl.size() >= f66825Sg) {
                c6769wN.YoT();
            } else {
                if (this.YFl.contains(c6769wN)) {
                    return;
                }
                m59533tN(c6769wN);
                this.YFl.add(c6769wN);
            }
        }
    }

    @UiThread
    public void YFl(C6769wN c6769wN) {
        if (c6769wN != null) {
            m59531Sg(c6769wN);
        }
    }

    /* JADX INFO: renamed from: tN */
    public int m59532tN() {
        return this.YFl.size();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: tN */
    public void m59533tN(C6769wN c6769wN) {
        if (c6769wN == null || c6769wN.getWebView() == null) {
            return;
        }
        if (c6769wN.getParent() != null) {
            ((ViewGroup) c6769wN.getParent()).removeView(c6769wN);
        }
        try {
            c6769wN.removeAllViews();
            c6769wN.m56777tN();
            c6769wN.setWebChromeClient(null);
            c6769wN.setWebViewClient(null);
            c6769wN.setDownloadListener(null);
            c6769wN.setDefaultTextEncodingName(C16907C.UTF8_NAME);
            c6769wN.setAllowFileAccess(false);
            c6769wN.setJavaScriptEnabled(true);
            c6769wN.setAppCacheEnabled(true);
            c6769wN.setDatabaseEnabled(true);
            c6769wN.setSupportZoom(false);
            c6769wN.getWebView().setLayerType(0, null);
            c6769wN.setBackgroundColor(0);
            c6769wN.getWebView().setHorizontalScrollBarEnabled(false);
            c6769wN.getWebView().setHorizontalScrollbarOverlay(false);
            c6769wN.getWebView().setVerticalScrollBarEnabled(false);
            c6769wN.getWebView().setVerticalScrollbarOverlay(false);
            c6769wN.YFl(true);
            c6769wN.m56776nc();
            c6769wN.setMixedContentMode(0);
        } catch (Exception unused) {
        }
    }
}
