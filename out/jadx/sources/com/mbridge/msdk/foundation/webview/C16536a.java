package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.webview.a */
/* JADX INFO: loaded from: classes4.dex */
public class C16536a implements BrowserView.InterfaceC16533a {

    /* JADX INFO: renamed from: a */
    private static String f123699a = "a";

    /* JADX INFO: renamed from: b */
    private int f123700b;

    /* JADX INFO: renamed from: d */
    private String f123702d;

    /* JADX INFO: renamed from: e */
    private boolean f123703e;

    /* JADX INFO: renamed from: f */
    private BaseTrackingListener f123704f;

    /* JADX INFO: renamed from: g */
    private BrowserView f123705g;

    /* JADX INFO: renamed from: h */
    private CampaignEx f123706h;

    /* JADX INFO: renamed from: i */
    private C16185a f123707i;

    /* JADX INFO: renamed from: j */
    private Context f123708j;

    /* JADX INFO: renamed from: l */
    private JumpLoaderResult f123710l;

    /* JADX INFO: renamed from: o */
    private long f123713o;

    /* JADX INFO: renamed from: c */
    private boolean f123701c = true;

    /* JADX INFO: renamed from: m */
    private boolean f123711m = false;

    /* JADX INFO: renamed from: n */
    private final Runnable f123712n = new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.1
        @Override // java.lang.Runnable
        public final void run() {
            C16489af.m112967b(C16536a.f123699a, "webview js！超时上限：" + C16536a.this.f123700b + "ms");
            if (C16536a.this.f123707i != null && C16536a.this.f123710l != null) {
                C16536a.this.f123710l.setSuccess(false);
                C16536a.this.f123710l.setUrl(C16536a.this.f123702d);
                C16536a.this.f123710l.setType(2);
                C16536a.this.f123710l.setExceptionMsg("linktype 8 time out");
                C16536a.this.f123707i.m111553a(C16536a.this.f123710l, C16536a.this.f123706h, 1, false);
            }
            C16536a c16536a = C16536a.this;
            if (c16536a.m113206d(null, c16536a.f123702d) && !C16536a.this.f123711m) {
                C16536a.this.f123711m = true;
                C16536a c16536a2 = C16536a.this;
                c16536a2.m113196a(c16536a2.f123708j, C16536a.this.f123702d, C16536a.this.f123706h);
            }
            if (C16536a.this.f123704f != null) {
                C16536a.this.f123704f.onFinishRedirection(C16536a.this.f123706h, C16536a.this.f123702d);
            }
        }
    };

    /* JADX INFO: renamed from: k */
    private Handler f123709k = new Handler(Looper.getMainLooper());

    public C16536a(Context context, CampaignEx campaignEx, C16185a c16185a, BrowserView browserView, BaseTrackingListener baseTrackingListener) {
        this.f123700b = 10000;
        this.f123710l = null;
        this.f123708j = context;
        this.f123706h = campaignEx;
        this.f123705g = browserView;
        this.f123704f = baseTrackingListener;
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
        }
        this.f123707i = c16185a;
        this.f123710l = new JumpLoaderResult();
        this.f123700b = (int) c16180gM111490b.m111321ar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113196a(Context context, String str, CampaignEx campaignEx) {
        if (context == null) {
            return;
        }
        if (campaignEx != null) {
            campaignEx.getCurrentLocalRid();
        }
        try {
            int i3 = MBCommonActivity.f121682d;
            Intent intent = new Intent(context, (Class<?>) MBCommonActivity.class);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C16537b.f123722a.put(str, this.f123705g);
            if (C16493aj.a.m113012a(str)) {
                str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
            }
            intent.putExtra("url", str);
            C16489af.m112969c("url", "webview url = " + str);
            intent.setFlags(DriveFile.MODE_READ_WRITE);
            intent.putExtra("mvcommon", campaignEx);
            context.startActivity(intent);
        } catch (Exception unused) {
            C16493aj.m113004a(context, str, this.f123704f, campaignEx, new ArrayList());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m113203c() {
        this.f123709k.removeCallbacks(this.f123712n);
    }

    /* JADX INFO: renamed from: d */
    private void m113205d() {
        this.f123709k.postDelayed(this.f123712n, this.f123700b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public boolean m113206d(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            Uri uri = Uri.parse(str);
            if (!uri.getScheme().equals("http") && !uri.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) {
                if (uri.getScheme().equals("intent")) {
                    Intent uri2 = Intent.parseUri(str, 1);
                    try {
                        String str2 = uri2.getPackage();
                        if (!TextUtils.isEmpty(str2) && this.f123708j.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                            return false;
                        }
                    } catch (Throwable th) {
                        C16489af.m112967b(f123699a, th.getMessage());
                    }
                    try {
                        String stringExtra = uri2.getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            Uri uri3 = Uri.parse(str);
                            if (uri3.getScheme().equals("http") || uri3.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) {
                                return true;
                            }
                            str = stringExtra;
                        }
                    } catch (Throwable th2) {
                        C16489af.m112967b(f123699a, th2.getMessage());
                    }
                }
                if (C16191c.m111610e(this.f123708j, str)) {
                    C16489af.m112967b(f123699a, "openDeepLink");
                    return false;
                }
            }
            return true;
        } catch (Throwable th3) {
            C16489af.m112967b(f123699a, th3.getMessage());
            return true;
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m113208e(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri = Uri.parse(str);
            if (!uri.getScheme().equals("http") && !uri.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) {
                if (uri.getScheme().equals("intent")) {
                    Intent uri2 = Intent.parseUri(str, 1);
                    try {
                        String str2 = uri2.getPackage();
                        if (!TextUtils.isEmpty(str2) && this.f123708j.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                            uri2.setFlags(DriveFile.MODE_READ_ONLY);
                            this.f123708j.startActivity(uri2);
                            this.f123711m = true;
                            return true;
                        }
                        try {
                            String stringExtra = uri2.getStringExtra("browser_fallback_url");
                            if (!TextUtils.isEmpty(stringExtra)) {
                                Uri uri3 = Uri.parse(str);
                                if (!uri3.getScheme().equals("http") && !uri3.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) {
                                    str = stringExtra;
                                }
                                webView.loadUrl(stringExtra);
                                return false;
                            }
                        } catch (Throwable th) {
                            C16489af.m112967b(f123699a, th.getMessage());
                        }
                    } catch (Throwable th2) {
                        C16489af.m112967b(f123699a, th2.getMessage());
                    }
                    C16489af.m112967b(f123699a, th.getMessage());
                    return false;
                }
                if (C16191c.m111610e(this.f123708j, str)) {
                    C16489af.m112967b(f123699a, "openDeepLink");
                    this.f123711m = true;
                    return true;
                }
            }
            return false;
        } catch (Throwable th3) {
            C16489af.m112967b(f123699a, th3.getMessage());
            return false;
        }
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
    /* JADX INFO: renamed from: a */
    public final void mo111231a() {
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
    /* JADX INFO: renamed from: a */
    public final void mo111232a(WebView webView, int i3, final String str, final String str2) {
        C16489af.m112971d(f123699a, str);
        m113203c();
        C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.4
            @Override // java.lang.Runnable
            public final void run() {
                if (C16536a.this.f123704f != null) {
                    C16536a.this.f123704f.onFinishRedirection(C16536a.this.f123706h, str2);
                }
                if (C16536a.this.f123707i == null || C16536a.this.f123710l == null) {
                    return;
                }
                C16536a.this.f123710l.setSuccess(false);
                C16536a.this.f123710l.setUrl(str2);
                C16536a.this.f123710l.setType(2);
                C16536a.this.f123710l.setExceptionMsg(str);
                C16536a.this.f123707i.m111553a(C16536a.this.f123710l, C16536a.this.f123706h, 1, true);
            }
        });
        if (!m113206d(webView, str2) || this.f123711m) {
            return;
        }
        this.f123711m = true;
        m113196a(this.f123708j, str2, this.f123706h);
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
    /* JADX INFO: renamed from: a */
    public final void mo111233a(WebView webView, String str) {
        if (this.f123713o == 0) {
            this.f123713o = System.currentTimeMillis();
            if (!this.f123703e) {
                this.f123703e = true;
                m113205d();
            }
        }
        this.f123702d = str;
        this.f123701c = true;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
    /* JADX INFO: renamed from: a */
    public final void mo111234a(WebView webView, String str, Bitmap bitmap) {
        if (this.f123713o == 0) {
            this.f123713o = System.currentTimeMillis();
            if (!this.f123703e) {
                this.f123703e = true;
                m113205d();
            }
            this.f123711m = false;
        }
        this.f123702d = str;
        this.f123701c = true;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
    /* JADX INFO: renamed from: b */
    public final boolean mo111235b(WebView webView, final String str) {
        C16489af.m112967b(f123699a, "shouldOverrideUrlLoading1  " + str);
        this.f123701c = false;
        if (C16493aj.a.m113014b(str) && C16493aj.a.m113011a(this.f123708j, str, null)) {
            this.f123711m = true;
        }
        boolean zM113208e = m113208e(webView, str);
        if (zM113208e) {
            this.f123713o = 0L;
            this.f123701c = false;
            m113203c();
            C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C16536a.this.f123707i != null && C16536a.this.f123710l != null) {
                        C16536a.this.f123710l.setSuccess(true);
                        C16536a.this.f123710l.setUrl(str);
                        C16536a.this.f123710l.setType(2);
                        C16536a.this.f123707i.m111553a(C16536a.this.f123710l, C16536a.this.f123706h, 1, true);
                    }
                    if (C16536a.this.f123704f != null) {
                        C16536a.this.f123704f.onFinishRedirection(C16536a.this.f123706h, str);
                    }
                }
            });
        }
        return zM113208e;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
    /* JADX INFO: renamed from: c */
    public final void mo111236c(WebView webView, final String str) {
        C16489af.m112967b(f123699a, "onPageFinished1  " + str);
        if (this.f123701c) {
            this.f123713o = 0L;
            this.f123701c = false;
            C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (C16536a.this.f123704f != null) {
                        C16536a.this.f123704f.onFinishRedirection(C16536a.this.f123706h, str);
                    }
                    if (C16536a.this.f123707i == null || C16536a.this.f123710l == null) {
                        return;
                    }
                    C16536a.this.f123710l.setSuccess(true);
                    C16536a.this.f123710l.setUrl(str);
                    C16536a.this.f123710l.setType(2);
                    C16536a.this.f123707i.m111553a(C16536a.this.f123710l, C16536a.this.f123706h, 1, true);
                }
            });
            if (TextUtils.isEmpty(str)) {
                return;
            }
            m113203c();
            Uri uri = Uri.parse(str);
            if ((uri.getScheme().equals("http") || uri.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) && !this.f123711m) {
                this.f123711m = true;
                m113196a(this.f123708j, str, this.f123706h);
            }
        }
    }
}
