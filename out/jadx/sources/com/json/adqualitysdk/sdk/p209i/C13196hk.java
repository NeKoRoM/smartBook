package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.http.SslError;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hk */
/* JADX INFO: loaded from: classes8.dex */
public class C13196hk extends WebViewClient implements C13017au.c, InterfaceC13060cj {

    /* JADX INFO: renamed from: ﱡ */
    private static int f98416 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98417;

    /* JADX INFO: renamed from: ﾇ */
    private WebViewClient f98421;

    /* JADX INFO: renamed from: ﾒ */
    private WebViewClient f98422;

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98418 = {'<', 128, 133, '~', 129, 137, 144, Ascii.MAX, 'y', 140, 137, 139, 147, '~', 'v', 134, 139, 146, 139, 140, 147, 146, ':', 138, 161, 159, 159, 'x', 's', 154, 'v', 'u', 143, 138, 134, 137, 157, 162, 155, 152, 152, 154, 'x', 'v', 157, 142, 135, 147, 149, 139, 146, 153, 152, 162, 155, 147, 'R', 162, '{', 128, 167, 167, 169, 146, 147, 170, 163, 164, 170, 162, 146, 154, 169, 161, 155, 161, 162, 163, 168, 146, 141, 159, 167, 169, 162, 164, 128, 128, 162, 160, 160, 163, 170, 165, 145, 142, 146, 151, '}', ':', 'l', 'd', 'V', 'X', 'n', 's', 'q', 'p', 'u', '_', '[', 'r', 'p', 'p', 'I', 'D', 'k', 'G', 'F', '`', '[', 'W', 'Z', 'n', 's', 'l', 'i', 'i', 'k', 'I', 'B', 'i', 'b', 'b', 'j', 'b', 'j', 'l', ']', '_', 'n', 'n', '9', 'p', 'p', 'r', '[', 'X', 'o', 'c', '[', 'd', 'm', 'o', 'g', 'd', 'd', '[', '`', 'n', 'G', 'I', 'k', 'i', 'i', 'l', 's', 'n', 'Z', 'W', '[', '`', 'F', 'G', 'k', 'D', 'I', 'p', 'p', 'r', '[', 'H', 146, 153, 158, 151, 153, 142, 133, 148, 156, 158, 151, 153, 'u', 'u', 151, 149, 149, 152, 159, 154, 134, 131, 135, 140, 'r', 's', 151, 'p', 'u', 156, 156, 158, 135, 136, 157, 149, 153, 137, 139, 155, 132, 132, '4', 'Z', 'W', '[', '`', 'F', 'G', 'k', 'D', 'I', 'p', 'p', 'r', '[', '[', 'p', 'p', 'r', '[', 'Z', 'r', 't', '^', 'V', 'd', 'm', 'o', 'g', 'd', 'd', '[', '`', 'n', 'G', 'I', 'k', 'i', 'i', 'l', 's', 'U', 174, 179, 160, 162, 184, 177, 169, 174, 181, 166, 166, 176, 169, 174, 174, 160, 165, 179, 140, 142, 176, 174, 174, 177, 184, 179, 159, 156, 160, 165, 139, 140, 176, 137, 142, 181, 181, 183, 160, '*', '[', '\\', '^', 'c', '\\', '_', 'g', 'n', ']', 'W', 'j', 'g', 'i', 'q', 'm', 'f', 'l'};

    /* JADX INFO: renamed from: ﱟ */
    private static boolean f98415 = true;

    /* JADX INFO: renamed from: ﮐ */
    private static boolean f98414 = true;

    /* JADX INFO: renamed from: ｋ */
    private static int f98420 = 141;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98419 = {210, 255, 252, 173, 246, 251, 250, 225, 239, 217, 256, 257, 242, 245, 258, 249, 241, 220, 259, 226, 238, 244, 181, 182, 208, 254, 221, 211, 223, 240, 218, 262, 213, 253, 206, 216, 224, 228, 227, 260};

    public C13196hk(WebViewClient webViewClient, WebViewClient webViewClient2) {
        this.f98422 = webViewClient;
        this.f98421 = webViewClient2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92687(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f98418, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private boolean m92688(WebView webView, String str, boolean z2) {
        int i3 = f98416 + 35;
        f98417 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                this.f98421.shouldOverrideUrlLoading(webView, str);
                throw null;
            }
            if (this.f98421.shouldOverrideUrlLoading(webView, str) || z2) {
                WebViewClient webViewClient = this.f98422;
                if (webViewClient instanceof C13196hk) {
                    ((C13196hk) webViewClient).m92688(webView, str, true);
                }
                return true;
            }
            f98416 = (f98417 + 119) % 128;
            if (m92690()) {
                f98417 = (f98416 + 19) % 128;
                try {
                    boolean zShouldOverrideUrlLoading = this.f98422.shouldOverrideUrlLoading(webView, str);
                    int i4 = f98417 + 29;
                    f98416 = i4 % 128;
                    if (i4 % 2 != 0) {
                        return zShouldOverrideUrlLoading;
                    }
                    throw null;
                } catch (Throwable th) {
                    C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, AndroidCharacter.getMirror('0') + 'O', "\u0098\u0090\u0082\u008f\u0097\u0096\u0086\u0085\u0091\u0095\u0083\u008a\u0090\u0082\u0094\u008d\u0091\u0085\u0082\u0082\u008d\u0093\u0092\u0091\u0090\u008f\u0083\u008e\u008b\u0084\u008c\u0086\u008d\u0085\u0090\u0099\u0086\u0085\u0096\u0085\u0082\u0092\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th2) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 126 - TextUtils.lastIndexOf("", '0', 0), "\u0098\u0090\u0082\u008f\u0097\u0096\u0086\u0085\u0091\u0095\u0083\u008a\u0090\u0082\u0094\u008d\u0091\u0085\u0082\u0082\u008d\u0093\u0092\u0091\u0090\u008f\u0083\u008e\u008b\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th2, false);
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92689(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13273o.f99039) {
            try {
                char[] cArr2 = f98419;
                int i4 = f98420;
                if (f98414) {
                    int length = bArr.length;
                    C13273o.f99038 = length;
                    char[] cArr3 = new char[length];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i5 = C13273o.f99037;
                        int i6 = C13273o.f99038 - 1;
                        int i7 = C13273o.f99037;
                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                        C13273o.f99037 = i7 + 1;
                    }
                    return new String(cArr3);
                }
                if (f98415) {
                    int length2 = cArr.length;
                    C13273o.f99038 = length2;
                    char[] cArr4 = new char[length2];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i8 = C13273o.f99037;
                        int i9 = C13273o.f99038 - 1;
                        int i10 = C13273o.f99037;
                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                        C13273o.f99037 = i10 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                C13273o.f99038 = length3;
                char[] cArr5 = new char[length3];
                C13273o.f99037 = 0;
                while (C13273o.f99037 < C13273o.f99038) {
                    int i11 = C13273o.f99037;
                    int i12 = C13273o.f99038 - 1;
                    int i13 = C13273o.f99037;
                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                    C13273o.f99037 = i13 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private boolean m92690() {
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            return false;
        }
        int i3 = f98417 + 3;
        f98416 = i3 % 128;
        int i4 = i3 % 2;
        Class<?> cls = webViewClient.getClass();
        if (i4 == 0) {
            cls.equals(WebViewClient.class);
            throw null;
        }
        if (cls.equals(WebViewClient.class)) {
            return false;
        }
        f98416 = (f98417 + 65) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ｋ */
    private Object m92691() {
        int i3 = f98416;
        WebViewClient webViewClient = this.f98421;
        int i4 = i3 + 11;
        f98417 = i4 % 128;
        if (i4 % 2 == 0) {
            return webViewClient;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private WebViewClient m92692() {
        int i3 = f98417;
        WebViewClient webViewClient = this.f98422;
        f98416 = (i3 + 101) % 128;
        return webViewClient;
    }

    @RequiresApi
    /* JADX INFO: renamed from: ﾇ */
    private boolean m92693(WebView webView, WebResourceRequest webResourceRequest, boolean z2) {
        int i3 = f98417 + 93;
        f98416 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f98421.shouldOverrideUrlLoading(webView, webResourceRequest);
                throw null;
            }
            if (this.f98421.shouldOverrideUrlLoading(webView, webResourceRequest) || z2) {
                WebViewClient webViewClient = this.f98422;
                if (webViewClient instanceof C13196hk) {
                    ((C13196hk) webViewClient).m92693(webView, webResourceRequest, true);
                }
                return true;
            }
            WebViewClient webViewClient2 = this.f98422;
            if (webViewClient2 != null) {
                f98416 = (f98417 + 85) % 128;
                try {
                    return webViewClient2.shouldOverrideUrlLoading(webView, webResourceRequest);
                } catch (Throwable th) {
                    C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 127 - TextUtils.getOffsetBefore("", 0), "\u0098\u008c\u008b\u008d\u008f\u009a\u008d\u0082\u0097\u0096\u0086\u0085\u0091\u0095\u0083\u008a\u0090\u0082\u0094\u008d\u0091\u0085\u0082\u0082\u008d\u0093\u0092\u0091\u0090\u008f\u0083\u008e\u008b\u0084\u008c\u0086\u008d\u0085\u0090\u0099\u0086\u0085\u0096\u0085\u0082\u0092\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
                }
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        } catch (Throwable th2) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, KeyEvent.keyCodeFromString("") + 127, "\u0098\u008c\u008b\u008d\u008f\u009a\u008d\u0082\u0097\u0096\u0086\u0085\u0091\u0095\u0083\u008a\u0090\u0082\u0094\u008d\u0091\u0085\u0082\u0082\u008d\u0093\u0092\u0091\u0090\u008f\u0083\u008e\u008b\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th2, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z2) {
        try {
            this.f98421.doUpdateVisitedHistory(webView, str, z2);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000", false, new int[]{99, 43, 0, 10}).intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient != null) {
            f98417 = (f98416 + 99) % 128;
            webViewClient.doUpdateVisitedHistory(webView, str, z2);
            return;
        }
        super.doUpdateVisitedHistory(webView, str, z2);
        int i3 = f98416 + 47;
        f98417 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        f98416 = (f98417 + 125) % 128;
        try {
            this.f98421.onFormResubmission(webView, message, message2);
            f98417 = (f98416 + 87) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 126 - TextUtils.lastIndexOf("", '0', 0), "\u0086\u0083\u0085\u008b\u008b\u0085\u0087\u0089\u008f\u008b\u008d\u009d\u0087\u0082\u0083\u009c\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        try {
            WebViewClient webViewClient = this.f98422;
            if (webViewClient == null) {
                super.onFormResubmission(webView, message, message2);
                int i3 = f98416 + 33;
                f98417 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                return;
            }
            f98416 = (f98417 + 49) % 128;
            webViewClient.onFormResubmission(webView, message, message2);
            int i4 = f98417 + 113;
            f98416 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Error e3) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, TextUtils.indexOf("", "", 0) + 127, "\u0086\u0083\u0085\u008b\u008b\u0085\u0087\u0089\u008f\u008b\u008d\u009d\u0087\u0082\u0083\u009c\u0086\u0083\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), (Throwable) e3, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        f98417 = (f98416 + 53) % 128;
        try {
            this.f98421.onLoadResource(webView, str);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 127 - (KeyEvent.getMaxKeyCode() >> 16), "\u008d\u009e\u0082\u008f\u0083\u008b\u008d\u009d\u0091\u0095\u0083\u008a\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onLoadResource(webView, str);
        } else {
            f98416 = (f98417 + InterfaceC13347c3.d.b.f99513d) % 128;
            webViewClient.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public void onPageCommitVisible(WebView webView, String str) {
        f98416 = (f98417 + 47) % 128;
        try {
            this.f98421.onPageCommitVisible(webView, str);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{22, 34, 47, 0}).intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onPageCommitVisible(webView, str);
            return;
        }
        int i3 = f98417 + InterfaceC13347c3.d.b.f99513d;
        f98416 = i3 % 128;
        if (i3 % 2 != 0) {
            webViewClient.onPageCommitVisible(webView, str);
        } else {
            webViewClient.onPageCommitVisible(webView, str);
            int i4 = 87 / 0;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        try {
            this.f98421.onPageFinished(webView, str);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, KeyEvent.keyCodeFromString("") + 127, "\u0091\u008d\u008e\u008b\u0085\u0086\u0085\u009c\u008d\u0096\u0095\u009b\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onPageFinished(webView, str);
            return;
        }
        f98416 = (f98417 + 23) % 128;
        webViewClient.onPageFinished(webView, str);
        int i3 = f98417 + 91;
        f98416 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 13 / 0;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        try {
            this.f98421.onPageStarted(webView, str, bitmap);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{22, 34, 47, 0}).intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onPageStarted(webView, str, bitmap);
            return;
        }
        int i3 = f98416 + 23;
        f98417 = i3 % 128;
        if (i3 % 2 != 0) {
            webViewClient.onPageStarted(webView, str, bitmap);
            throw null;
        }
        webViewClient.onPageStarted(webView, str, bitmap);
        int i4 = f98417 + 51;
        f98416 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        f98417 = (f98416 + 117) % 128;
        try {
            this.f98421.onReceivedClientCertRequest(webView, clientCertRequest);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 127 - (ViewConfiguration.getTapTimeout() >> 16), "\u008c\u008b\u008d\u008f\u009a\u008d\u009d\u008c\u0082\u008d\u0099\u008c\u0086\u008d\u0085\u0090\u0099\u0091\u008d\u0093\u0085\u008d\u009e\u008d\u009d\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onReceivedClientCertRequest(webView, clientCertRequest);
        } else {
            f98416 = (f98417 + 21) % 128;
            webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i3, String str, String str2) {
        int i4 = f98416 + 33;
        f98417 = i4 % 128;
        try {
            if (i4 % 2 != 0) {
                this.f98421.onReceivedError(webView, i3, str, str2);
                throw null;
            }
            this.f98421.onReceivedError(webView, i3, str, str2);
            WebViewClient webViewClient = this.f98422;
            if (webViewClient == null) {
                super.onReceivedError(webView, i3, str, str2);
                return;
            }
            int i5 = f98417 + 45;
            f98416 = i5 % 128;
            if (i5 % 2 != 0) {
                webViewClient.onReceivedError(webView, i3, str, str2);
            } else {
                webViewClient.onReceivedError(webView, i3, str, str2);
                throw null;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, Color.rgb(0, 0, 0) + 16777343, "\u0082\u0083\u0082\u0082\u0081\u0091\u008d\u0093\u0085\u008d\u009e\u008d\u009d\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        f98416 = (f98417 + 91) % 128;
        try {
            this.f98421.onReceivedError(webView, webResourceRequest, webResourceError);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\u0082\u0083\u0082\u0082\u0081\u0091\u008d\u0093\u0085\u008d\u009e\u008d\u009d\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        } else {
            webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
            f98416 = (f98417 + 29) % 128;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        f98417 = (f98416 + 25) % 128;
        try {
            this.f98421.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, TextUtils.indexOf("", "", 0, 0) + 127, "\u008c\u008b\u008d\u008f\u009a\u008d\u009d\u008e\u008c\u008f£¢\u008c\u008c¡\u0091\u008d\u0093\u0085\u008d\u009e\u008d\u009d\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } else {
            f98416 = (f98417 + 83) % 128;
            webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        int i3 = f98416 + 97;
        f98417 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                this.f98421.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                throw null;
            }
            this.f98421.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            WebViewClient webViewClient = this.f98422;
            if (webViewClient == null) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                return;
            }
            int i4 = f98417 + InterfaceC13347c3.d.b.f99513d;
            f98416 = i4 % 128;
            if (i4 % 2 != 0) {
                webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            } else {
                webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                int i5 = 98 / 0;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001", true, new int[]{224, 40, 0, 14}).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        int i3 = f98416 + 85;
        f98417 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                this.f98421.onReceivedLoginRequest(webView, str, str2, str3);
                throw null;
            }
            this.f98421.onReceivedLoginRequest(webView, str, str2, str3);
            f98416 = (f98417 + 13) % 128;
            WebViewClient webViewClient = this.f98422;
            if (webViewClient == null) {
                super.onReceivedLoginRequest(webView, str, str2, str3);
            } else {
                webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
                f98417 = (f98416 + 27) % 128;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 127 - Gravity.getAbsoluteGravity(0, 0), "\u008c\u008b\u008d\u008f\u009a\u008d\u009d\u0086\u0085\u0096\u0083\u008a\u0091\u008d\u0093\u0085\u008d\u009e\u008d\u009d\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        f98416 = (f98417 + 9) % 128;
        try {
            this.f98421.onReceivedSslError(webView, sslErrorHandler, sslError);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001", true, new int[]{142, 39, 0, 0}).intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient != null) {
            f98417 = (f98416 + BuildConfig.API_LEVEL) % 128;
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
            return;
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        int i3 = f98416 + 27;
        f98417 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        f98416 = (f98417 + 55) % 128;
        try {
            this.f98421.onRenderProcessGone(webView, renderProcessGoneDetail);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001", true, new int[]{264, 40, 69, 0}).intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            return true;
        }
        f98417 = (f98416 + InterfaceC13347c3.d.b.f99513d) % 128;
        return webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f3, float f4) {
        f98417 = (f98416 + InterfaceC13347c3.d.b.f99518i) % 128;
        try {
            this.f98421.onScaleChanged(webView, f3, f4);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 128 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), "\u0091\u008d\u0096\u0086\u0095\u008e\u0099\u008d\u0090\u0095\u009e¥\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onScaleChanged(webView, f3, f4);
        } else {
            f98417 = (f98416 + 7) % 128;
            webViewClient.onScaleChanged(webView, f3, f4);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        int i3 = f98417 + 121;
        f98416 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f98421.onTooManyRedirects(webView, message, message2);
                int i4 = 98 / 0;
            } else {
                this.f98421.onTooManyRedirects(webView, message, message2);
            }
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, 128 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "\u008b\u008c\u009e\u008d\u0082\u0085\u0091\u008d\u009d \u0086\u0095\u009f\u0083\u0083\u0088\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onTooManyRedirects(webView, message, message2);
        } else {
            f98416 = (f98417 + 59) % 128;
            webViewClient.onTooManyRedirects(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        f98416 = (f98417 + 11) % 128;
        try {
            this.f98421.onUnhandledKeyEvent(webView, keyEvent);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92689((String) null, (int[]) null, ((Process.getThreadPriority(0) + 20) >> 6) + 127, "\u008c\u0086\u008d\u0093\u0081 \u008d¤\u0091\u008d\u0090\u0091\u0086\u0095\u008e\u0086\u0094\u0086\u0083\u0084\u0082\u008d\u0086\u008d\u008c\u008b\u0085\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            super.onUnhandledKeyEvent(webView, keyEvent);
        } else {
            f98416 = (f98417 + 45) % 128;
            webViewClient.onUnhandledKeyEvent(webView, keyEvent);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        int i3 = f98416 + 7;
        f98417 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                this.f98421.shouldInterceptRequest(webView, webResourceRequest);
                throw null;
            }
            this.f98421.shouldInterceptRequest(webView, webResourceRequest);
            WebViewClient webViewClient = this.f98422;
            if (webViewClient != null) {
                f98416 = (f98417 + 15) % 128;
                return webViewClient.shouldInterceptRequest(webView, webResourceRequest);
            }
            WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
            f98416 = (f98417 + 113) % 128;
            return webResourceResponseShouldInterceptRequest;
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001", true, new int[]{56, 43, 55, 8}).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        int i3 = f98417 + 71;
        f98416 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f98421.shouldInterceptRequest(webView, str);
                throw null;
            }
            this.f98421.shouldInterceptRequest(webView, str);
            WebViewClient webViewClient = this.f98422;
            if (webViewClient == null) {
                WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, str);
                f98416 = (f98417 + 21) % 128;
                return webResourceResponseShouldInterceptRequest;
            }
            f98417 = (f98416 + 67) % 128;
            WebResourceResponse webResourceResponseShouldInterceptRequest2 = webViewClient.shouldInterceptRequest(webView, str);
            int i4 = f98417 + 67;
            f98416 = i4 % 128;
            if (i4 % 2 != 0) {
                return webResourceResponseShouldInterceptRequest2;
            }
            throw null;
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001", true, new int[]{56, 43, 55, 8}).intern(), th, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        f98416 = (f98417 + 75) % 128;
        try {
            this.f98421.shouldOverrideKeyEvent(webView, keyEvent);
        } catch (Throwable th) {
            C13262jw.m93190(m92687("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 22, 34, 0}).intern(), m92687("\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000", true, new int[]{181, 43, 44, 34}).intern(), th, false);
        }
        WebViewClient webViewClient = this.f98422;
        if (webViewClient == null) {
            return super.shouldOverrideKeyEvent(webView, keyEvent);
        }
        int i3 = f98417 + 83;
        f98416 = i3 % 128;
        if (i3 % 2 != 0) {
            return webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
        }
        boolean zShouldOverrideKeyEvent = webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
        int i4 = 84 / 0;
        return zShouldOverrideKeyEvent;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        f98417 = (f98416 + 67) % 128;
        boolean zM92693 = m92693(webView, webResourceRequest, false);
        f98416 = (f98417 + BuildConfig.API_LEVEL) % 128;
        return zM92693;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i3 = f98417 + 73;
        f98416 = i3 % 128;
        int i4 = i3 % 2;
        boolean zM92688 = m92688(webView, str, false);
        int i5 = f98416 + 31;
        f98417 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return zM92688;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
    /* JADX INFO: renamed from: ﻛ */
    public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
        f98416 = (f98417 + 69) % 128;
        int iHashCode = str.hashCode();
        byte b3 = 0;
        if (iHashCode != 368095040) {
            if (iHashCode == 381550901 && str.equals(m92689((String) null, (int[]) null, (ViewConfiguration.getTouchSlop() >> 8) + 127, "\u008c\u0086\u008d\u0085\u0090\u0099¨\u008d\u0085§\u0089\u008d¦\u0091\u008d¢¢\u0095\u0082¦\u008c\u008d\u0096").intern())) {
                f98416 = (f98417 + 91) % 128;
            } else {
                b3 = -1;
            }
        } else if (str.equals(m92687("\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001", false, new int[]{304, 18, 0, 15}).intern())) {
            f98416 = (f98417 + 65) % 128;
            b3 = 1;
        } else {
            b3 = -1;
        }
        if (b3 == 0) {
            return m92692();
        }
        if (b3 != 1) {
            return null;
        }
        return m92691();
    }
}
