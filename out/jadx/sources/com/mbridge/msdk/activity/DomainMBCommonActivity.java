package com.mbridge.msdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.foundation.tools.C16503at;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.C16537b;
import com.unity3d.services.core.network.model.HttpRequest;

/* JADX INFO: loaded from: classes10.dex */
public class DomainMBCommonActivity extends Activity {

    /* JADX INFO: renamed from: a */
    String f121673a = "";

    /* JADX INFO: renamed from: b */
    private final BrowserView.InterfaceC16533a f121674b = new BrowserView.InterfaceC16533a() { // from class: com.mbridge.msdk.activity.DomainMBCommonActivity.1
        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
        /* JADX INFO: renamed from: a */
        public final void mo111231a() {
            DomainMBCommonActivity.this.finish();
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
        /* JADX INFO: renamed from: a */
        public final void mo111232a(WebView webView, int i3, String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
        /* JADX INFO: renamed from: a */
        public final void mo111233a(WebView webView, String str) {
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
        /* JADX INFO: renamed from: a */
        public final void mo111234a(WebView webView, String str, Bitmap bitmap) {
            C16489af.m112967b("MBCommonActivity", "onPageStarted  " + str);
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
        /* JADX INFO: renamed from: b */
        public final boolean mo111235b(WebView webView, String str) {
            C16489af.m112967b("MBCommonActivity", "shouldOverrideUrlLoading  " + str);
            if (C16493aj.a.m113014b(str) && C16493aj.a.m113011a(DomainMBCommonActivity.this, str, null)) {
                DomainMBCommonActivity.this.finish();
            }
            return DomainMBCommonActivity.this.m111229a(webView, str);
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC16533a
        /* JADX INFO: renamed from: c */
        public final void mo111236c(WebView webView, String str) {
            C16489af.m112967b("MBCommonActivity", "onPageFinished  " + str);
        }
    };
    protected BrowserView browserView;

    /* JADX INFO: renamed from: c */
    private CampaignEx f121675c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m111229a(WebView webView, String str) {
        Intent uri;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri2 = Uri.parse(str);
            if (!uri2.getScheme().equals("http") && !uri2.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) {
                if (uri2.getScheme().equals("intent") || (uri2.getScheme().equals("android-app") && Build.VERSION.SDK_INT >= 22)) {
                    if (uri2.getScheme().equals("intent")) {
                        uri = Intent.parseUri(str, 1);
                    } else {
                        uri = (!uri2.getScheme().equals("android-app") || Build.VERSION.SDK_INT < 22) ? null : Intent.parseUri(str, 2);
                    }
                    if (uri != null) {
                        uri.setComponent(null);
                        uri.setSelector(null);
                    }
                    try {
                        String str2 = uri.getPackage();
                        if (!TextUtils.isEmpty(str2) && getPackageManager().getLaunchIntentForPackage(str2) != null) {
                            uri.setFlags(DriveFile.MODE_READ_ONLY);
                            startActivityForResult(uri, 0);
                            finish();
                            return true;
                        }
                        try {
                            String stringExtra = uri.getStringExtra("browser_fallback_url");
                            if (!TextUtils.isEmpty(stringExtra)) {
                                Uri uri3 = Uri.parse(str);
                                if (!uri3.getScheme().equals("http") && !uri3.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) {
                                    str = stringExtra;
                                }
                                webView.loadUrl(stringExtra);
                                return false;
                            }
                        } catch (Throwable th) {
                            C16489af.m112967b("MBCommonActivity", th.getMessage());
                        }
                    } catch (Throwable th2) {
                        C16489af.m112967b("MBCommonActivity", th2.getMessage());
                    }
                    C16489af.m112967b("MBCommonActivity", th.getMessage());
                    return false;
                }
                if (C16191c.m111610e(this, str)) {
                    C16489af.m112967b("MBCommonActivity", "openDeepLink");
                    finish();
                    return true;
                }
                if (!TextUtils.isEmpty(str)) {
                    return !(str.startsWith("http") || str.startsWith(HttpRequest.DEFAULT_SCHEME));
                }
            }
            return false;
        } catch (Throwable th3) {
            C16489af.m112967b("MBCommonActivity", th3.getMessage());
            return false;
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            C16489af.m112967b("MBCommonActivity", th.getMessage());
        }
        if (C16315c.m112030m().m111984c() == null) {
            C16315c.m112030m().m111982b(getApplicationContext());
        }
        C16315c.m112030m().m111973a(this);
        String stringExtra = getIntent().getStringExtra("url");
        this.f121673a = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            Toast.makeText(this, "Error: no data", 0).show();
            return;
        }
        this.f121675c = (CampaignEx) getIntent().getSerializableExtra("mvcommon");
        if (C16537b.f123722a.containsKey(this.f121673a)) {
            BrowserView browserView = C16537b.f123722a.get(this.f121673a);
            this.browserView = browserView;
            if (browserView != null) {
                browserView.setListener(this.f121674b);
            }
        } else {
            BrowserView browserView2 = new BrowserView(this, this.f121675c);
            this.browserView = browserView2;
            browserView2.setListener(this.f121674b);
            this.browserView.loadUrl(this.f121673a);
        }
        BrowserView browserView3 = this.browserView;
        if (browserView3 != null) {
            C16503at.m113117a(browserView3);
            setContentView(this.browserView);
        }
    }
}
