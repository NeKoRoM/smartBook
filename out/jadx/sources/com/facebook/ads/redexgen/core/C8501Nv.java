package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nv */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8501Nv extends WebViewClient {
    public static byte[] A05;
    public InterfaceC8497Nr A00 = new InterfaceC8497Nr() { // from class: com.facebook.ads.redexgen.X.Uz
        @Override // com.facebook.ads.redexgen.core.InterfaceC8497Nr
        public final boolean A9c(String str) {
            return C8501Nv.A04(str);
        }
    };
    public WeakReference<InterfaceC8499Nt> A01 = new WeakReference<>(null);
    public final WeakReference<C9237Zs> A02;
    public final WeakReference<InterfaceC8498Ns> A03;
    public final WeakReference<C8494No> A04;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Ascii.f52483FS, Ascii.f52492US, Ascii.DC2, 8, 9, 71, Ascii.f52492US, 17, Ascii.f52483FS, 19, Ascii.SYN, 37, 42, Ascii.ESC, 37, 39, 48, 45, 50, 45, 48, 61, Ascii.f52482FF, 3, 9, Ascii.f52492US, 2, 4, 9, 67, 4, 3, Ascii.f52481EM, 8, 3, Ascii.f52481EM, 67, Ascii.f52482FF, Ascii.f52490SO, Ascii.f52481EM, 4, 2, 3, 67, 59, 36, 40, 58, 119, 120, 114, 100, 121, Ascii.DEL, 114, 56, Ascii.DEL, 120, 98, 115, 120, 98, 56, 117, 119, 98, 115, 113, 121, 100, 111, 56, 84, 68, 89, 65, 69, 87, 84, 90, 83, 117, 101, 120, 96, 100, 114, 101, 72, 113, 118, 123, 123, 117, 118, 116, 124, 72, 98, 101, 123, 51, 54, 35, 54, 97, 102, 124, 109, 102, 124, 2, 5, Ascii.ESC, 77, 87, Ascii.f52492US, Ascii.f52480CR, 10, 55, Ascii.f52488RS, 1, Ascii.f52480CR, Ascii.f52492US};
    }

    public C8501Nv(WeakReference<C9237Zs> weakReference, WeakReference<InterfaceC8498Ns> weakReference2, WeakReference<C8494No> weakReference3) {
        this.A02 = weakReference;
        this.A03 = weakReference2;
        this.A04 = weakReference3;
    }

    private void A02(String str, C9237Zs c9237Zs) {
        c9237Zs.A07().AA0(A00(11, 11, 104), AbstractC75628E.A09, new C75638F(A00(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, 5, 91) + str));
    }

    private boolean A03(WebView webView, String str) {
        Intent intent;
        String strA00 = A00(116, 8, 68);
        C9237Zs c9237Zs = this.A02.get();
        if (c9237Zs == null) {
            return false;
        }
        if ((C8937Uy.A0A && (TextUtils.isEmpty(str) || A00(0, 11, 81).equals(str))) || !this.A00.A9c(str)) {
            return true;
        }
        try {
            Uri uri = AbstractC8325L5.A00(str);
            String scheme = uri.getScheme();
            try {
                boolean zA10 = C8187Im.A10(c9237Zs);
                String strA01 = A00(48, 33, 58);
                String strA02 = A00(22, 26, 65);
                String strA03 = A00(105, 6, 36);
                if (zA10) {
                    if (!C8937Uy.A0E.contains(scheme) && !A00(101, 4, 123).equals(scheme)) {
                        if (strA03.equalsIgnoreCase(scheme)) {
                            intent = Intent.parseUri(str, 1);
                            intent.setComponent(null);
                            intent.setSelector(null);
                        } else {
                            intent = new Intent(strA02, uri);
                        }
                        intent.addCategory(strA01);
                        if (Build.VERSION.SDK_INT >= 30) {
                            intent.setFlags(268436480);
                        } else {
                            intent.setFlags(DriveFile.MODE_READ_ONLY);
                        }
                        try {
                            if (!C8312Kq.A0C(c9237Zs, intent)) {
                                A02(str, c9237Zs);
                            }
                            return true;
                        } catch (C8310Ko unused) {
                            if (strA03.equals(scheme)) {
                                String stringExtra = intent.getStringExtra(A00(81, 20, 59));
                                if (!TextUtils.isEmpty(stringExtra)) {
                                    if (!C8312Kq.A0C(c9237Zs, new Intent(strA02, AbstractC8325L5.A00(stringExtra)))) {
                                        A02(str, c9237Zs);
                                    }
                                    return true;
                                }
                            }
                            C75638F c75638f = new C75638F(A00(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, 5, 91) + str);
                            c75638f.A05(1);
                            c9237Zs.A07().AA1(A00(11, 11, 104), AbstractC75628E.A06, c75638f);
                            return true;
                        }
                    }
                    return false;
                }
                if (C8937Uy.A0A && strA03.equalsIgnoreCase(scheme)) {
                    Intent uri2 = Intent.parseUri(str, 1);
                    uri2.addCategory(strA01);
                    uri2.setComponent(null);
                    uri2.setSelector(null);
                    if (c9237Zs.getPackageManager().resolveActivity(uri2, 65536) != null && C8312Kq.A0C(c9237Zs, uri2)) {
                        webView.goBack();
                        return true;
                    }
                } else if ((C8937Uy.A0A && AbstractC8349LT.A04(str)) || !C8937Uy.A0E.contains(scheme)) {
                    return C8312Kq.A0C(c9237Zs, new Intent(strA02, uri));
                }
                return false;
            } catch (Exception e3) {
                c9237Zs.A07().AA1(strA00, AbstractC75628E.A2d, new C75638F(e3));
                c9237Zs.A0E().A99(e3.toString());
            }
        } catch (SecurityException e4) {
            c9237Zs.A07().AA1(strA00, AbstractC75628E.A2d, new C75638F(e4));
            return true;
        }
    }

    public static /* synthetic */ boolean A04(String str) {
        return true;
    }

    public final void A05(InterfaceC8497Nr interfaceC8497Nr) {
        this.A00 = interfaceC8497Nr;
    }

    public final void A06(WeakReference<InterfaceC8499Nt> weakReference) {
        this.A01 = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C8494No timingLogger = this.A04.get();
        if (timingLogger != null) {
            timingLogger.A03();
        }
        InterfaceC8498Ns interfaceC8498Ns = this.A03.get();
        if (interfaceC8498Ns != null) {
            interfaceC8498Ns.ACw(str);
        }
        InterfaceC8499Nt interfaceC8499Nt = this.A01.get();
        if (interfaceC8499Nt != null) {
            interfaceC8499Nt.ABL(webView.canGoBack());
            interfaceC8499Nt.AC0(webView.canGoForward());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC8498Ns listener = this.A03.get();
        if (listener != null) {
            listener.ACy(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i3, String str, String str2) {
        super.onReceivedError(webView, i3, str, str2);
        C9237Zs c9237Zs = this.A02.get();
        if (c9237Zs != null) {
            StringBuilder sb = new StringBuilder();
            String strA00 = A00(0, 0, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR);
            String errorMessage = AbstractC8349LT.A01(i3, sb.append(strA00).append(str).toString(), strA00 + str2);
            c9237Zs.A0E().A96(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        C9237Zs c9237Zs = this.A02.get();
        if (c9237Zs != null) {
            int errorCode = webResourceError.getErrorCode();
            StringBuilder sb = new StringBuilder();
            String strA00 = A00(0, 0, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR);
            String errorMessage = AbstractC8349LT.A01(errorCode, sb.append(strA00).append((Object) webResourceError.getDescription()).toString(), strA00 + webResourceRequest.getUrl());
            c9237Zs.A0E().A96(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C9237Zs context = this.A02.get();
        if (context != null) {
            context.A0E().A97();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        C9237Zs context = this.A02.get();
        if (context != null) {
            context.A0E().A98();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC8504Ny.A02(AbstractC75628E.A2e);
        InterfaceC8498Ns listener = this.A03.get();
        if (listener != null) {
            listener.ADL();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return A03(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return A03(webView, str);
    }
}
