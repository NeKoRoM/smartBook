package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.adview.C4133a;
import com.applovin.impl.adview.C4139b;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5055d;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.C14128u3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.tp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5140tp {

    /* JADX INFO: renamed from: com.applovin.impl.tp$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a extends AbstractC4815p {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f59301a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4133a f59302b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C5018j f59303c;

        a(String str, C4133a c4133a, C5018j c5018j) {
            this.f59301a = str;
            this.f59302b = c4133a;
            this.f59303c = c5018j;
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof AppLovinWebViewActivity) {
                ((AppLovinWebViewActivity) activity).loadUrl(this.f59301a, null);
                AbstractC4358fc.m47902c(this.f59302b.m45942e(), this.f59302b.m45945i(), this.f59302b.m45947k());
            }
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof AppLovinWebViewActivity) {
                AbstractC4358fc.m47834a(this.f59302b.m45942e(), this.f59302b.m45945i(), this.f59302b.m45947k());
                this.f59303c.m52054e().m50755b(this);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m52718a(Uri uri) {
        Bundle bundle = new Bundle();
        for (String str : uri.getQueryParameterNames()) {
            bundle.putString(str, uri.getQueryParameter(str));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public static Boolean m52719a(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            boolean z2 = true;
            packageManager.getPackageInfo("com.android.vending", 1);
            int applicationEnabledSetting = packageManager.getApplicationEnabledSetting("com.android.vending");
            if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3) {
                z2 = false;
            }
            return Boolean.valueOf(z2);
        } catch (PackageManager.NameNotFoundException unused) {
            return Boolean.TRUE;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m52720a(Uri uri, C4133a c4133a, C5018j c5018j) {
        C4139b c4139bM45943g = c4133a.m45943g();
        String queryParameter = uri.getQueryParameter(C13832nb.f102296q);
        if (TextUtils.isEmpty(queryParameter)) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("UriUtils", "Could not find url to load from query in original uri");
                return;
            }
            return;
        }
        String queryParameter2 = uri.getQueryParameter("load_type");
        if (C14128u3.f103862e.equalsIgnoreCase(queryParameter2)) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("UriUtils", "Loading new page externally: " + queryParameter);
            }
            m52722a(queryParameter, c4133a, c5018j);
            return;
        }
        if ("internal".equalsIgnoreCase(queryParameter2)) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("UriUtils", "Loading new page in WebView: " + queryParameter);
            }
            c4139bM45943g.loadUrl(queryParameter);
            String queryParameter3 = uri.getQueryParameter("bg_color");
            if (StringUtils.isValidString(queryParameter3)) {
                c4139bM45943g.setBackgroundColor(Color.parseColor(queryParameter3));
                return;
            }
            return;
        }
        if ("in_app".equalsIgnoreCase(queryParameter2)) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("UriUtils", "Loading new page in slide-up webview: " + queryParameter);
            }
            c5018j.m52054e().m50753a(new a(queryParameter, c4133a, c5018j));
            Intent intent = new Intent(C5018j.m51984m(), (Class<?>) AppLovinWebViewActivity.class);
            intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, c5018j.m52043a0());
            intent.setFlags(DriveFile.MODE_READ_ONLY);
            C5018j.m51984m().startActivity(intent);
            return;
        }
        if (!"in_app_v2".equalsIgnoreCase(queryParameter2)) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("UriUtils", "Could not find load type in original uri");
                return;
            }
            return;
        }
        c4133a.m45930a(c4133a.m45945i(), c4133a.m45947k(), (Uri) null, c4139bM45943g.getAndClearLastClickEvent(), (Bundle) null);
        if (c4133a.m45946j() != null) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("UriUtils", "Loading new page in Custom Tabs: " + queryParameter);
            }
            c5018j.m52091w().m46779a(queryParameter, c4133a, c5018j.m52072m0());
            return;
        }
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("UriUtils", "Custom Tabs not supported, loading new page externally: " + queryParameter);
        }
        m52722a(queryParameter, c4133a, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static void m52721a(Uri uri, AbstractC4963b abstractC4963b, C5018j c5018j) {
        String queryParameter = uri.getQueryParameter(C13832nb.f102296q);
        if (URLUtil.isValidUrl(queryParameter)) {
            c5018j.m52023W().m52322e(C5055d.m52325b().m52365d(StringUtils.appendQueryParameter(queryParameter, "clcode", abstractC4963b.getClCode())).m52357a(false).m52361b(Boolean.parseBoolean(uri.getQueryParameter("fire_from_webview"))).m52358a());
            return;
        }
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52230b("UriUtils", "Could not find postback url to fire from query in original uri: " + uri);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m52722a(String str, C4133a c4133a, C5018j c5018j) {
        m52723a(Uri.parse(str), c4133a.m45943g().getContext(), c5018j);
        AbstractC4358fc.m47879b(c4133a.m45942e(), c4133a.m45945i(), c4133a.m45947k());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52723a(Uri uri, Context context, C5018j c5018j) {
        boolean z2 = false;
        if (uri == null) {
            return false;
        }
        try {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52231d("UriUtils", "Opening URI: " + uri);
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!(context instanceof Activity)) {
                intent.setFlags(DriveFile.MODE_READ_ONLY);
            }
            if ("market".equals(intent.getScheme()) || "play.google.com".equals(uri.getHost())) {
                Boolean boolM52719a = m52719a(context);
                if (((Boolean) c5018j.m52027a(C5097sj.f58989k6)).booleanValue() && (boolM52719a == null || boolM52719a.booleanValue())) {
                    intent.setPackage(null);
                } else {
                    intent.setPackage("com.android.vending");
                }
            }
            c5018j.m52055e0().pauseForClick();
            context.startActivity(intent);
            z2 = true;
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("UriUtils", "Unable to open \"" + uri + "\".", th);
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", uri.toString());
            if ("play.google.com".equals(uri.getHost())) {
                CollectionUtils.putStringIfValid("details", (String) c5018j.m52092x().m52144H().get("ps_version"), mapHashMap);
            }
            c5018j.m51997D().m49518a("UriUtils", "openUri", th, mapHashMap);
        }
        if (!z2) {
            c5018j.m52055e0().resumeForClick();
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public static void m52724b(Uri uri, AbstractC4963b abstractC4963b, C5018j c5018j) {
        String strEmptyIfNull = StringUtils.emptyIfNull(uri.getQueryParameter("error"));
        String strEmptyIfNull2 = StringUtils.emptyIfNull(uri.getQueryParameter("exception"));
        String strEmptyIfNull3 = StringUtils.emptyIfNull(uri.getQueryParameter("details"));
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", strEmptyIfNull);
        CollectionUtils.putStringIfValid("top_main_method", strEmptyIfNull2, mapHashMap);
        CollectionUtils.putStringIfValid("details", strEmptyIfNull3, mapHashMap);
        if (abstractC4963b != null) {
            mapHashMap.putAll(C4577la.m49484a(abstractC4963b, true, c5018j));
        }
        c5018j.m51997D().m49512a(C4540ka.f55760b0, (Map) mapHashMap);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m52725b(Uri uri) {
        return uri != null && "applovin".equalsIgnoreCase(uri.getScheme()) && "com.applovin.sdk".equalsIgnoreCase(uri.getHost()) && "/adservice/deeplink".equals(uri.getPath());
    }
}
