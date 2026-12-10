package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.json.InterfaceC13347c3;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.kc */
/* JADX INFO: loaded from: classes.dex */
public final class C13268kc {

    /* JADX INFO: renamed from: ﭴ */
    private static int f99011 = 0;

    /* JADX INFO: renamed from: ﭸ */
    private static int f99012 = 1;

    /* JADX INFO: renamed from: ﮉ */
    private static char f99013;

    /* JADX INFO: renamed from: ﮐ */
    private static char f99014;

    /* JADX INFO: renamed from: ﱟ */
    private static d f99015;

    /* JADX INFO: renamed from: ﱡ */
    private static char f99016;

    /* JADX INFO: renamed from: ﺙ */
    private static char f99017;

    /* JADX INFO: renamed from: ﻏ */
    private static d f99018;

    /* JADX INFO: renamed from: ﻐ */
    private static boolean f99019;

    /* JADX INFO: renamed from: ﻛ */
    private static boolean f99020;

    /* JADX INFO: renamed from: ｋ */
    private static boolean f99021;

    /* JADX INFO: renamed from: ﾇ */
    private static boolean f99022;

    /* JADX INFO: renamed from: ﾒ */
    private static boolean f99023;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.kc$d */
    /* JADX INFO: loaded from: classes4.dex */
    static class d {

        /* JADX INFO: renamed from: ﻛ */
        private boolean f99025;

        /* JADX INFO: renamed from: ﾒ */
        private boolean f99026;

        private d() {
            this.f99025 = false;
            this.f99026 = false;
        }

        /* synthetic */ d(byte b3) {
            this();
        }

        /* JADX INFO: renamed from: ﾒ */
        private boolean m93272() {
            return this.f99025;
        }

        /* JADX INFO: renamed from: ﻐ */
        final void m93273() {
            this.f99026 = true;
        }

        /* JADX INFO: renamed from: ﻛ */
        final boolean m93274() {
            return m93272() || m93275();
        }

        /* JADX INFO: renamed from: ｋ */
        final boolean m93275() {
            return this.f99026;
        }

        /* JADX INFO: renamed from: ﾇ */
        final void m93276() {
            this.f99025 = true;
        }
    }

    static {
        m93271();
        f99021 = true;
        f99019 = true;
        f99023 = true;
        byte b3 = 0;
        f99022 = false;
        f99020 = false;
        f99018 = new d(b3);
        f99015 = new d(b3);
        int i3 = f99011 + 125;
        f99012 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private static synchronized C13019aw m93253() {
        C13019aw c13019awMo90973;
        f99011 = (f99012 + 47) % 128;
        c13019awMo90973 = AbstractC13011ao.m90959().mo90973();
        f99012 = (f99011 + 119) % 128;
        return c13019awMo90973;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static InterfaceC13204hs<WebChromeClient> m93254(WebView webView) {
        int i3 = f99012 + 57;
        f99011 = i3 % 128;
        if (i3 % 2 != 0) {
            m93260(webView.getContext());
            m93257(webView, m93259(), f99015);
            throw null;
        }
        m93260(webView.getContext());
        InterfaceC13204hs<WebChromeClient> interfaceC13204hsM93257 = m93257(webView, m93259(), f99015);
        int i4 = f99011 + 3;
        f99012 = i4 % 128;
        if (i4 % 2 != 0) {
            return interfaceC13204hsM93257;
        }
        throw null;
    }

    @RequiresApi
    /* JADX INFO: renamed from: ﻐ */
    private static boolean m93255(Context context) {
        boolean z2;
        int i3 = f99011 + 41;
        f99012 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (f99019) {
            try {
                f99019 = false;
                WebView webView = new WebView(context);
                C13196hk c13196hk = new C13196hk(null, new WebViewClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.5
                });
                webView.setWebViewClient(c13196hk);
                if (c13196hk == webView.getWebViewClient()) {
                    f99011 = (f99012 + 91) % 128;
                    z2 = true;
                } else {
                    z2 = false;
                }
                f99022 = z2;
            } catch (Throwable th) {
                C13262jw.m93190(m93266("龔ﺞ瑹䕥疂䤚ۀ䤴슠챷ጝ勲", 12 - TextUtils.getCapsMode("", 0, 0)).intern(), m93266("ዮ里꽙㖈ㅤ騐툑鰗\uf70dゑ\ue5be樫䥬ℛ媧㤂䄳뷩胁&ﻉ႖\uf7b7黁㧥뿧ꤛ蚡래鱍뛐싲疂䤚퇪ᥙ", (ViewConfiguration.getLongPressTimeout() >> 16) + 36).intern(), th, false);
            }
        }
        return f99022;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX INFO: renamed from: ﻛ */
    public static WebViewClient m93256(WebView webView) {
        InterfaceC13204hs<WebViewClient> interfaceC13204hsM93268;
        WebViewClient webViewClientMo92760;
        if (Build.VERSION.SDK_INT < 26 || !m93253().m91146()) {
            interfaceC13204hsM93268 = m93268(webView);
            if (interfaceC13204hsM93268 == null) {
                throw new RuntimeException(m93266("㺱晝Ⅰﲪ籠\ud8a0\uf35e떜醋꿴\u2d28蜛백ಳ龔ﺞ瑹䕥疂䤚ข\udfd9Ի總藣①䦽锜\uf552庩\uf175耑儅湩", 33 - Color.red(0)).intern());
            }
            webViewClientMo92760 = interfaceC13204hsM93268.mo92760();
        } else {
            int i3 = f99012 + 91;
            f99011 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 76 / 0;
                if (m93255(webView.getContext())) {
                    webViewClientMo92760 = webView.getWebViewClient();
                } else {
                    interfaceC13204hsM93268 = m93268(webView);
                    if (interfaceC13204hsM93268 == null) {
                        throw new RuntimeException(m93266("㺱晝Ⅰﲪ籠\ud8a0\uf35e떜醋꿴\u2d28蜛백ಳ龔ﺞ瑹䕥疂䤚ข\udfd9Ի總藣①䦽锜\uf552庩\uf175耑儅湩", 33 - Color.red(0)).intern());
                    }
                    webViewClientMo92760 = interfaceC13204hsM93268.mo92760();
                }
            } else if (m93255(webView.getContext())) {
                webViewClientMo92760 = webView.getWebViewClient();
            } else {
                interfaceC13204hsM93268 = m93268(webView);
                if (interfaceC13204hsM93268 == null) {
                    throw new RuntimeException(m93266("㺱晝Ⅰﲪ籠\ud8a0\uf35e떜醋꿴\u2d28蜛백ಳ龔ﺞ瑹䕥疂䤚ข\udfd9Ի總藣①䦽锜\uf552庩\uf175耑儅湩", 33 - Color.red(0)).intern());
                }
                webViewClientMo92760 = interfaceC13204hsM93268.mo92760();
            }
        }
        int i5 = f99011 + 85;
        f99012 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return webViewClientMo92760;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static <T> InterfaceC13204hs<T> m93257(WebView webView, InterfaceC13207hv interfaceC13207hv, d dVar) {
        T tMo92760;
        try {
            if (dVar.m93274()) {
                int i3 = f99011 + 117;
                f99012 = i3 % 128;
                if (i3 % 2 == 0) {
                    m93258(webView, interfaceC13207hv, m93253().m91143(), m93253().m91144());
                    dVar.m93275();
                    throw null;
                }
                InterfaceC13204hs<T> interfaceC13204hsM93258 = m93258(webView, interfaceC13207hv, m93253().m91143(), m93253().m91144());
                if (!dVar.m93275()) {
                    return interfaceC13204hsM93258;
                }
                int i4 = f99011 + 5;
                f99012 = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                if (interfaceC13204hsM93258 != null && (tMo92760 = interfaceC13204hsM93258.mo92760()) != null) {
                    int i5 = f99012 + 33;
                    f99011 = i5 % 128;
                    if (i5 % 2 != 0) {
                        tMo92760.getClass().equals(interfaceC13204hsM93258.mo92759().getType());
                        throw null;
                    }
                    if (!tMo92760.getClass().equals(interfaceC13204hsM93258.mo92759().getType())) {
                        return m93262(tMo92760, interfaceC13207hv, m93253().m91142(), m93253().m91145());
                    }
                }
                return interfaceC13204hsM93258;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m93266("龔ﺞ瑹䕥疂䤚ۀ䤴슠챷ጝ勲", KeyEvent.keyCodeFromString("") + 12).intern(), m93266("ዮ里꽙㖈ㅤ騐浮셎\uf549㊸\u2d28蜛顐さ皞\uf449疂䤚퇪ᥙ醋꿴疂䤚彊꺄", TextUtils.indexOf((CharSequence) "", '0', 0) + 27).intern(), th, false);
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static <T> InterfaceC13204hs<T> m93258(WebView webView, InterfaceC13207hv interfaceC13207hv, List<String> list, int i3) {
        f99012 = (f99011 + 7) % 128;
        InterfaceC13204hs<T> interfaceC13204hsM93269 = m93269(webView, interfaceC13207hv, list, i3);
        int i4 = f99011 + 19;
        f99012 = i4 % 128;
        if (i4 % 2 != 0) {
            return interfaceC13204hsM93269;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static InterfaceC13207hv m93259() {
        InterfaceC13207hv interfaceC13207hv = new InterfaceC13207hv() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.6
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13207hv
            /* JADX INFO: renamed from: ｋ */
            public final boolean mo92272(InterfaceC13204hs interfaceC13204hs) {
                return WebChromeClient.class.equals(interfaceC13204hs.mo92759().getType());
            }
        };
        f99012 = (f99011 + 25) % 128;
        return interfaceC13207hv;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: ﻛ */
    private static void m93260(Context context) {
        int i3 = f99011 + 29;
        f99012 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 92 / 0;
            if (f99021) {
                f99021 = false;
                try {
                    WebView webView = new WebView(context);
                    C13196hk c13196hk = new C13196hk(null, new WebViewClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.2
                    });
                    webView.setWebViewClient(c13196hk);
                    C13192hg c13192hg = new C13192hg(null, new WebChromeClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.4
                    });
                    webView.setWebChromeClient(c13192hg);
                    f99018 = m93270(webView, c13196hk, m93263());
                    f99015 = m93270(webView, c13192hg, m93259());
                    return;
                } catch (Throwable th) {
                    C13262jw.m93190(m93266("龔ﺞ瑹䕥疂䤚ۀ䤴슠챷ጝ勲", 11 - TextUtils.indexOf((CharSequence) "", '0')).intern(), m93266("ዮ里꽙㖈ㅤ騐툑鰗\uf70dゑ\ue5be樫䥬ℛ醋꿴Ⱕ捠媧㤂\udf2e죖網蛐믺︠Ի總藣①❁ዕ", 31 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), th, false);
                }
            }
        } else if (f99021) {
            f99021 = false;
            WebView webView2 = new WebView(context);
            C13196hk c13196hk2 = new C13196hk(null, new WebViewClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.2
            });
            webView2.setWebViewClient(c13196hk2);
            C13192hg c13192hg2 = new C13192hg(null, new WebChromeClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.4
            });
            webView2.setWebChromeClient(c13192hg2);
            f99018 = m93270(webView2, c13196hk2, m93263());
            f99015 = m93270(webView2, c13192hg2, m93259());
            return;
        }
        int i5 = f99011 + 77;
        f99012 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 61 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93261(WebView webView, String str) {
        int i3 = f99011 + 125;
        f99012 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (webView != null && (webView.getHandler() != null || webView.getRootView() != null)) {
            StringBuilder sb = new StringBuilder();
            sb.append(m93266("왡欣礦⥱\uf6bb冞䈖숝钪ᩕ逓\ueb40礦⥱拉ꒉ狙\uda1e轣焂\ueea7න", 21 - TextUtils.indexOf((CharSequence) "", '0')).intern());
            sb.append(C13210hy.m92863(str.getBytes()));
            sb.append(m93266("덤诗\udfc7䒝", Color.rgb(0, 0, 0) + 16777220).intern());
            webView.loadUrl(sb.toString());
        }
        f99011 = (f99012 + 105) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static <T> InterfaceC13204hs<T> m93262(T t2, InterfaceC13207hv interfaceC13207hv, List<String> list, int i3) {
        int i4 = f99011 + 35;
        f99012 = i4 % 128;
        if (i4 % 2 == 0) {
            m93269(t2, interfaceC13207hv, list, i3);
            throw null;
        }
        InterfaceC13204hs<T> interfaceC13204hsM93269 = m93269(t2, interfaceC13207hv, list, i3);
        int i5 = f99012 + 81;
        f99011 = i5 % 128;
        if (i5 % 2 == 0) {
            return interfaceC13204hsM93269;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static InterfaceC13207hv m93263() {
        InterfaceC13207hv interfaceC13207hv = new InterfaceC13207hv() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.7
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13207hv
            /* JADX INFO: renamed from: ｋ */
            public final boolean mo92272(InterfaceC13204hs interfaceC13204hs) {
                return WebViewClient.class.equals(interfaceC13204hs.mo92759().getType());
            }
        };
        f99012 = (f99011 + 107) % 128;
        return interfaceC13207hv;
    }

    /* JADX INFO: renamed from: ｋ */
    public static boolean m93264(WebView webView) {
        f99012 = (f99011 + 17) % 128;
        boolean z2 = m93256(webView) instanceof C13196hk;
        int i3 = f99012 + 3;
        f99011 = i3 % 128;
        if (i3 % 2 == 0) {
            return z2;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX INFO: renamed from: ﾇ */
    public static WebChromeClient m93265(WebView webView) {
        WebChromeClient webChromeClient;
        InterfaceC13204hs<WebChromeClient> interfaceC13204hsM93254;
        int i3 = f99012 + 121;
        f99011 = i3 % 128;
        if (i3 % 2 == 0 ? Build.VERSION.SDK_INT < 26 : Build.VERSION.SDK_INT < 104) {
            interfaceC13204hsM93254 = m93254(webView);
            if (interfaceC13204hsM93254 != null) {
                throw new RuntimeException(m93266("㺱晝Ⅰﲪ籠\ud8a0\uf35e떜醋꿴\u2d28蜛백ಳ龔ﺞ\uaac7\udde3\ueebe㡔סּ雜ຎ䙲Ի總藣①䦽锜\uf552庩\uf175耑儅湩", 35 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
            }
            webChromeClient = interfaceC13204hsM93254.mo92760();
        } else if (m93253().m91141() && m93267(webView.getContext())) {
            webChromeClient = webView.getWebChromeClient();
        } else {
            interfaceC13204hsM93254 = m93254(webView);
            if (interfaceC13204hsM93254 != null) {
                throw new RuntimeException(m93266("㺱晝Ⅰﲪ籠\ud8a0\uf35e떜醋꿴\u2d28蜛백ಳ龔ﺞ\uaac7\udde3\ueebe㡔סּ雜ຎ䙲Ի總藣①䦽锜\uf552庩\uf175耑儅湩", 35 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
            }
            webChromeClient = interfaceC13204hsM93254.mo92760();
        }
        f99012 = (f99011 + 21) % 128;
        return webChromeClient;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93266(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f99016)) ^ ((c4 >>> 5) + f99013)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f99014) ^ ((c5 + i5) ^ ((c5 << 4) + f99017))));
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

    @RequiresApi
    /* JADX INFO: renamed from: ﾇ */
    private static boolean m93267(Context context) {
        f99012 = (f99011 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        if (f99023) {
            boolean z2 = false;
            f99023 = false;
            WebView webView = new WebView(context);
            C13192hg c13192hg = new C13192hg(null, new WebChromeClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.1
            });
            webView.setWebChromeClient(c13192hg);
            if (c13192hg == webView.getWebChromeClient()) {
                int i3 = f99011 + 7;
                f99012 = i3 % 128;
                if (i3 % 2 != 0) {
                    z2 = true;
                }
            }
            f99020 = z2;
            f99012 = (f99011 + 15) % 128;
        }
        boolean z3 = f99020;
        f99012 = (f99011 + 29) % 128;
        return z3;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static InterfaceC13204hs<WebViewClient> m93268(WebView webView) {
        f99012 = (f99011 + 85) % 128;
        m93260(webView.getContext());
        InterfaceC13204hs<WebViewClient> interfaceC13204hsM93257 = m93257(webView, m93263(), f99018);
        f99011 = (f99012 + 125) % 128;
        return interfaceC13204hsM93257;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static <T> InterfaceC13204hs<T> m93269(Object obj, InterfaceC13207hv interfaceC13207hv, final List<String> list, int i3) {
        InterfaceC13204hs<T> interfaceC13204hsM92855 = C13203hr.m92755().m92757().m92855(obj, interfaceC13207hv, new InterfaceC13202hq() { // from class: com.ironsource.adqualitysdk.sdk.i.kc.3
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13202hq
            /* JADX INFO: renamed from: ﻛ */
            public final Field[] mo92754(Object obj2) {
                C13203hr.m92755().m92758();
                return C13200ho.m92740(obj2.getClass(), true, -1, list);
            }
        }, list, i3);
        int i4 = f99012 + 35;
        f99011 = i4 % 128;
        if (i4 % 2 == 0) {
            return interfaceC13204hsM92855;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static <T> d m93270(WebView webView, T t2, InterfaceC13207hv interfaceC13207hv) {
        d dVar = new d((byte) 0);
        InterfaceC13204hs interfaceC13204hsM93258 = m93258(webView, interfaceC13207hv, m93253().m91143(), m93253().m91144());
        if (interfaceC13204hsM93258 != null) {
            Object objMo92760 = interfaceC13204hsM93258.mo92760();
            if (objMo92760 == t2) {
                int i3 = f99012 + 59;
                f99011 = i3 % 128;
                if (i3 % 2 != 0) {
                    dVar.m93276();
                    int i4 = 51 / 0;
                } else {
                    dVar.m93276();
                }
            } else {
                InterfaceC13204hs interfaceC13204hsM93262 = m93262(objMo92760, interfaceC13207hv, m93253().m91142(), m93253().m91145());
                if (interfaceC13204hsM93262 != null) {
                    int i5 = f99012 + 1;
                    f99011 = i5 % 128;
                    if (i5 % 2 != 0) {
                        interfaceC13204hsM93262.mo92760();
                        throw null;
                    }
                    if (interfaceC13204hsM93262.mo92760() == t2) {
                        dVar.m93273();
                    }
                }
            }
        }
        return dVar;
    }

    /* JADX INFO: renamed from: ﾒ */
    static void m93271() {
        f99016 = (char) 4593;
        f99014 = (char) 11950;
        f99013 = (char) 35990;
        f99017 = (char) 12519;
    }
}
