package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.base.C16592b;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a */
/* JADX INFO: loaded from: classes13.dex */
public final class C16624a {

    /* JADX INFO: renamed from: a */
    private static volatile Boolean f124118a;

    /* JADX INFO: renamed from: b */
    private static volatile Handler f124119b;

    /* JADX INFO: renamed from: c */
    private static Boolean f124120c;

    /* JADX INFO: renamed from: a */
    public static boolean m113543a(final Context context) {
        C16180g c16180gM111485a;
        try {
            c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
        } catch (Exception unused) {
            c16180gM111485a = null;
        }
        if (c16180gM111485a != null) {
            f124120c = Boolean.valueOf(c16180gM111485a.m111297aF());
        } else {
            f124120c = Boolean.FALSE;
        }
        Boolean bool = f124120c;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f124118a == null) {
                try {
                    f124118a = Boolean.valueOf(m113544b(context));
                } catch (Exception unused2) {
                    f124118a = Boolean.FALSE;
                }
            }
            if (f124118a == null) {
                f124118a = new Boolean(false);
            }
            return f124118a.booleanValue();
        }
        if (f124118a == null && f124119b == null) {
            f124119b = new Handler(Looper.getMainLooper());
            f124119b.post(new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (C16624a.f124118a == null) {
                        try {
                            Boolean unused3 = C16624a.f124118a = Boolean.valueOf(C16624a.m113544b(context));
                        } catch (Exception unused4) {
                            Boolean unused5 = C16624a.f124118a = Boolean.FALSE;
                        }
                    }
                }
            });
        }
        if (f124118a == null) {
            return true;
        }
        return f124118a.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m113544b(Context context) {
        WebView webView;
        try {
            webView = new WebView(context);
            webView.setWebViewClient(new C16592b());
        } catch (Exception unused) {
            webView = null;
        }
        if (webView == null) {
            return false;
        }
        try {
            webView.destroy();
            return true;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return true;
            }
            C16489af.m112968b("MBWebViewChecker", "destroy webview error", e3);
            return true;
        }
    }
}
