package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.sr */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC5105sr {

    /* JADX INFO: renamed from: a */
    private static WebView f59119a;

    /* JADX INFO: renamed from: b */
    private static String f59120b;

    /* JADX INFO: renamed from: e */
    private static int f59123e;

    /* JADX INFO: renamed from: f */
    private static String f59124f;

    /* JADX INFO: renamed from: g */
    private static String f59125g;

    /* JADX INFO: renamed from: c */
    private static final Object f59121c = new Object();

    /* JADX INFO: renamed from: d */
    private static final AtomicBoolean f59122d = new AtomicBoolean();

    /* JADX INFO: renamed from: h */
    private static final AtomicBoolean f59126h = new AtomicBoolean();

    static {
        if (m52537e()) {
            f59120b = (String) C5208vj.m53195a(C5171uj.f59642K, "", C5018j.m51984m());
            return;
        }
        f59120b = "";
        C5208vj.m53201b(C5171uj.f59642K, (Object) null, C5018j.m51984m());
        C5208vj.m53201b(C5171uj.f59643L, (Object) null, C5018j.m51984m());
    }

    /* JADX INFO: renamed from: a */
    public static String m52528a() {
        String str;
        synchronized (f59121c) {
            str = f59120b;
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static void m52529a(final C5018j c5018j) {
        if (f59122d.getAndSet(true)) {
            return;
        }
        if (((Boolean) c5018j.m52027a(C5097sj.f58924c4)).booleanValue() && m52537e()) {
            return;
        }
        if (AbstractC5340z3.m54350d()) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.v50
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC5105sr.m52535d(c5018j);
                }
            });
        } else {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.w50
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC5105sr.m52536e(c5018j);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m52530b() {
        return f59125g;
    }

    /* JADX INFO: renamed from: b */
    public static void m52531b(C5018j c5018j) {
        if (f59126h.getAndSet(true)) {
            return;
        }
        PackageInfo packageInfoM52532c = m52532c(c5018j);
        if (packageInfoM52532c != null) {
            f59123e = packageInfoM52532c.versionCode;
            f59124f = packageInfoM52532c.versionName;
            f59125g = packageInfoM52532c.packageName;
        } else {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("WebViewDataCollector", "Failed to get WebView package info");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static PackageInfo m52532c(C5018j c5018j) {
        PackageManager packageManager = C5018j.m51984m().getPackageManager();
        if (AbstractC5340z3.m54355i()) {
            return WebView.getCurrentWebViewPackage();
        }
        Iterator it = c5018j.m52049c(C5097sj.f59035q4).iterator();
        while (it.hasNext()) {
            try {
                return packageManager.getPackageInfo((String) it.next(), 0);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m52533c() {
        return f59124f;
    }

    /* JADX INFO: renamed from: d */
    public static int m52534d() {
        return f59123e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m52535d(C5018j c5018j) {
        try {
            synchronized (f59121c) {
                try {
                    f59120b = WebSettings.getDefaultUserAgent(C5018j.m51984m());
                    C5208vj.m53201b(C5171uj.f59642K, f59120b, C5018j.m51984m());
                    C5208vj.m53201b(C5171uj.f59643L, Build.VERSION.RELEASE, C5018j.m51984m());
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("WebViewDataCollector", "Failed to collect user agent", th2);
            }
            c5018j.m51997D().m49517a("WebViewDataCollector", "collectUserAgent", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Bottom block not found for handler: all -> 0x002d */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m52536e(C5018j c5018j) {
        m52538f(c5018j);
        synchronized (f59121c) {
            try {
                f59120b = f59119a.getSettings().getUserAgentString();
                C5208vj.m53201b(C5171uj.f59642K, f59120b, C5018j.m51984m());
                C5208vj.m53201b(C5171uj.f59643L, Build.VERSION.RELEASE, C5018j.m51984m());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m52537e() {
        boolean zEquals;
        synchronized (f59121c) {
            zEquals = Build.VERSION.RELEASE.equals((String) C5208vj.m53195a(C5171uj.f59643L, "", C5018j.m51984m()));
        }
        return zEquals;
    }

    /* JADX INFO: renamed from: f */
    public static void m52538f(C5018j c5018j) {
    }
}
