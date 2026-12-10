package com.bytedance.sdk.component.adexpress.p125wN;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.component.sdk.annotation.UiThread;
import com.bytedance.sdk.component.NjR.AlY;
import com.bytedance.sdk.component.YFl.UZM;
import com.bytedance.sdk.component.adexpress.AlY.C5979wN;
import com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN;
import com.bytedance.sdk.component.adexpress.YFl.YFl.YFl;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.wN.wN */
/* JADX INFO: loaded from: classes14.dex */
public class C6105wN {
    private static volatile C6105wN NjR = null;
    private static int qsH = 10;

    /* JADX INFO: renamed from: vc */
    private static int f64557vc = 10;

    /* JADX INFO: renamed from: wN */
    private static final byte[] f64558wN = new byte[0];
    private final AtomicBoolean DSW = new AtomicBoolean(false);
    private List<AlY> YFl = new ArrayList();

    /* JADX INFO: renamed from: Sg */
    private List<AlY> f64559Sg = new ArrayList();

    /* JADX INFO: renamed from: tN */
    private Map<Integer, C6104tN> f64560tN = new HashMap();
    private Map<Integer, AlY> AlY = new HashMap();

    private C6105wN() {
        InterfaceC5996tN interfaceC5996tNM57048tN = YFl.YFl().m57048tN();
        if (interfaceC5996tNM57048tN != null) {
            f64557vc = interfaceC5996tNM57048tN.mo57055nc();
            qsH = interfaceC5996tNM57048tN.mo57054eT();
        }
    }

    private void DSW(AlY alY) {
        alY.removeAllViews();
        alY.m56777tN();
        alY.setWebChromeClient(null);
        alY.setWebViewClient(null);
        alY.setDownloadListener(null);
        alY.setJavaScriptEnabled(true);
        alY.setAppCacheEnabled(false);
        alY.setSupportZoom(false);
        alY.setUseWideViewPort(true);
        alY.setJavaScriptCanOpenWindowsAutomatically(true);
        alY.setDomStorageEnabled(true);
        alY.setBuiltInZoomControls(false);
        alY.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        alY.setLoadWithOverviewMode(false);
        alY.setDefaultTextEncodingName(C16907C.UTF8_NAME);
        alY.setDefaultFontSize(16);
    }

    public static C6105wN YFl() {
        if (NjR == null) {
            synchronized (C6105wN.class) {
                try {
                    if (NjR == null) {
                        NjR = new C6105wN();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NjR;
    }

    public int AlY() {
        return this.f64559Sg.size();
    }

    public void AlY(AlY alY) {
        if (alY == null) {
            return;
        }
        if (this.YFl.size() >= f64557vc) {
            try {
                Context context = alY.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                alY.YoT();
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (this.YFl.contains(alY)) {
            return;
        }
        try {
            Context context2 = alY.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                alY.setRecycler(true);
                this.YFl.add(alY);
                m57409tN();
            }
        } catch (Throwable th2) {
            m57409tN();
            th2.getMessage();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public AlY m57405Sg(Context context, String str) {
        if (m57409tN() <= 0) {
            return null;
        }
        if (C5979wN.YFl(str) && m57409tN() <= 1) {
            m57409tN();
            return null;
        }
        AlY alYRemove = this.YFl.remove(0);
        if (alYRemove == null) {
            return null;
        }
        try {
            Context context2 = alYRemove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                alYRemove.setRecycler(false);
                m57409tN();
            }
            return alYRemove;
        } catch (Throwable unused) {
            m57409tN();
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m57406Sg() {
        for (AlY alY : this.YFl) {
            if (alY != null) {
                try {
                    Context context = alY.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    alY.YoT();
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
        this.YFl.clear();
        for (AlY alY2 : this.f64559Sg) {
            if (alY2 != null) {
                try {
                    Context context2 = alY2.getContext();
                    if (context2 instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    }
                    alY2.YoT();
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
        this.f64559Sg.clear();
    }

    /* JADX INFO: renamed from: Sg */
    public void m57407Sg(int i3) {
        synchronized (f64558wN) {
            qsH = i3;
        }
    }

    @UiThread
    /* JADX INFO: renamed from: Sg */
    public void m57408Sg(AlY alY) {
        if (alY == null) {
            return;
        }
        DSW(alY);
        alY.m56773b_("SDK_INJECT_GLOBAL");
        m57411vc(alY);
        YFl(alY);
    }

    public AlY YFl(Context context, String str) {
        if (AlY() <= 0) {
            return null;
        }
        if (C5979wN.YFl(str) && AlY() <= 1) {
            AlY();
            return null;
        }
        AlY alYRemove = this.f64559Sg.remove(0);
        if (alYRemove == null) {
            return null;
        }
        try {
            Context context2 = alYRemove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                alYRemove.setRecycler(false);
                AlY();
            }
            return alYRemove;
        } catch (Throwable unused) {
            AlY();
            return null;
        }
    }

    public void YFl(int i3) {
        synchronized (f64558wN) {
            f64557vc = i3;
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public void YFl(WebView webView, UZM uzm, String str) {
        if (webView == null || uzm == null || TextUtils.isEmpty(str)) {
            return;
        }
        AlY alY = this.AlY.get(Integer.valueOf(webView.hashCode()));
        if (alY != null) {
            alY.YFl(uzm);
        } else {
            alY = new AlY(uzm);
            this.AlY.put(Integer.valueOf(webView.hashCode()), alY);
        }
        webView.addJavascriptInterface(alY, str);
    }

    public void YFl(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        AlY alY = this.AlY.get(Integer.valueOf(webView.hashCode()));
        if (alY != null) {
            alY.YFl(null);
        }
        webView.removeJavascriptInterface(str);
    }

    public void YFl(AlY alY) {
        if (alY == null) {
            return;
        }
        if (this.f64559Sg.size() >= qsH) {
            try {
                Context context = alY.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                alY.YoT();
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (this.f64559Sg.contains(alY)) {
            return;
        }
        try {
            Context context2 = alY.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                alY.setRecycler(true);
                this.f64559Sg.add(alY);
                AlY();
            }
        } catch (Throwable th2) {
            AlY();
            th2.getMessage();
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public void YFl(AlY alY, InterfaceC6102Sg interfaceC6102Sg) {
        if (alY == null || interfaceC6102Sg == null) {
            return;
        }
        C6104tN c6104tN = this.f64560tN.get(Integer.valueOf(alY.hashCode()));
        if (c6104tN != null) {
            c6104tN.YFl(interfaceC6102Sg);
        } else {
            c6104tN = new C6104tN(interfaceC6102Sg);
            this.f64560tN.put(Integer.valueOf(alY.hashCode()), c6104tN);
        }
        alY.YFl(c6104tN, "SDK_INJECT_GLOBAL");
    }

    /* JADX INFO: renamed from: tN */
    public int m57409tN() {
        return this.YFl.size();
    }

    @UiThread
    /* JADX INFO: renamed from: tN */
    public void m57410tN(AlY alY) {
        if (alY == null) {
            return;
        }
        DSW(alY);
        alY.m56773b_("SDK_INJECT_GLOBAL");
        m57411vc(alY);
        AlY(alY);
    }

    /* JADX INFO: renamed from: vc */
    public void m57411vc(AlY alY) {
        if (alY == null) {
            return;
        }
        C6104tN c6104tN = this.f64560tN.get(Integer.valueOf(alY.hashCode()));
        if (c6104tN != null) {
            c6104tN.YFl(null);
        }
        alY.m56773b_("SDK_INJECT_GLOBAL");
    }

    /* JADX INFO: renamed from: wN */
    public boolean m57412wN(AlY alY) {
        if (alY == null) {
            return false;
        }
        try {
            Context context = alY.getContext();
            if (context instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
            }
            alY.YoT();
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }
}
