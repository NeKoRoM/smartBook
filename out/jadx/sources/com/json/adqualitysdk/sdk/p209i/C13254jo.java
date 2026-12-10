package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.json.InterfaceC13347c3;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jo */
/* JADX INFO: loaded from: classes13.dex */
public final class C13254jo {

    /* JADX INFO: renamed from: ﮐ */
    private static char f98921 = 2108;

    /* JADX INFO: renamed from: ﱟ */
    private static char f98922 = 40666;

    /* JADX INFO: renamed from: ﱡ */
    private static int f98923 = 1;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98924 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char f98925 = 29459;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98926 = 63211;

    /* JADX INFO: renamed from: ﻐ */
    private boolean f98927;

    /* JADX INFO: renamed from: ｋ */
    private WeakReference<C13017au.c> f98928;

    /* JADX INFO: renamed from: ﾇ */
    private WeakReference<WebView> f98929;

    public C13254jo(WebView webView) {
        this.f98929 = new WeakReference<>(webView);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m93118(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98921)) ^ ((c4 >>> 5) + f98922)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98925) ^ ((c5 + i5) ^ ((c5 << 4) + f98926))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m93119(C13017au.c cVar) {
        new WeakReference(cVar);
        int i3 = f98924 + 39;
        f98923 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93120(C13017au.c cVar) {
        this.f98928 = new WeakReference<>(cVar);
        int i3 = f98924 + 107;
        f98923 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93121(WebChromeClient webChromeClient) {
        WebView webViewM93125 = m93125();
        if (webViewM93125 != null) {
            try {
                WebChromeClient webChromeClientM93265 = C13268kc.m93265(webViewM93125);
                if (webChromeClientM93265 != null) {
                    int i3 = f98923 + 69;
                    f98924 = i3 % 128;
                    if (i3 % 2 != 0) {
                        boolean z2 = webChromeClientM93265 instanceof WebChromeClient;
                        try {
                            throw null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else {
                        if (webChromeClientM93265 instanceof WebChromeClient) {
                            return;
                        }
                        C13192hg c13192hg = new C13192hg(webChromeClientM93265, webChromeClient);
                        m93119((C13017au.c) c13192hg);
                        webViewM93125.setWebChromeClient(c13192hg);
                        return;
                    }
                }
                return;
            } catch (Exception e3) {
                C13262jw.m93190(m93118("Ἲ愥꺓ာ\ue1ff벣\ue2e0梙평ඞ॥䉠\ue6b3疎菆遽", 16 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), m93118("롬쪃݀嘴ቈ膘됌델㚰⍻홎솢烞얇Ἲ愥幅ꏧ\uf1f2릺ꂔ诈汓הּū⍱॥䉠\ud8a3\uedf5", 29 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), (Throwable) e3, false);
            }
        }
        int i4 = f98923 + 45;
        f98924 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93122(WebViewClient webViewClient) {
        WebView webViewM93125 = m93125();
        if (webViewM93125 != null) {
            try {
                C13196hk c13196hk = new C13196hk(C13268kc.m93256(webViewM93125), webViewClient);
                m93120(c13196hk);
                webViewM93125.setWebViewClient(c13196hk);
                this.f98927 = true;
                f98924 = (f98923 + 21) % 128;
                return;
            } catch (Exception e3) {
                C13262jw.m93190(m93118("Ἲ愥꺓ာ\ue1ff벣\ue2e0梙평ඞ॥䉠\ue6b3疎菆遽", Color.blue(0) + 16).intern(), m93118("롬쪃݀嘴ቈ膘됌델㚰⍻홎솢烞얇Ἲ愥꺓ာ\ue1ff벣랶㝨ū⍱॥䉠\ud8a3\uedf5", Color.green(0) + 27).intern(), (Throwable) e3, false);
            }
        }
        this.f98927 = false;
        int i3 = f98923 + 25;
        f98924 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final boolean m93123() {
        int i3 = f98923 + 45;
        f98924 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f98927;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13017au.c m93124() {
        int i3 = f98923;
        int i4 = (i3 + 43) % 128;
        f98924 = i4;
        WeakReference<C13017au.c> weakReference = this.f98928;
        if (weakReference == null) {
            f98923 = (i4 + 23) % 128;
            return null;
        }
        int i5 = i3 + 31;
        f98924 = i5 % 128;
        if (i5 % 2 == 0) {
            return weakReference.get();
        }
        int i6 = 2 / 0;
        return weakReference.get();
    }

    /* JADX INFO: renamed from: ﾒ */
    public final WebView m93125() {
        f98924 = (f98923 + InterfaceC13347c3.d.b.f99518i) % 128;
        WebView webView = this.f98929.get();
        f98923 = (f98924 + 37) % 128;
        return webView;
    }
}
