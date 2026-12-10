package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.utils.AbstractC3706b;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4788o9;
import com.applovin.impl.AbstractC5140tp;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5363zq;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4420h0;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C4801om;
import com.applovin.impl.C4932s;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5171uj;
import com.applovin.impl.C5174um;
import com.applovin.impl.InterfaceC4465i8;
import com.applovin.impl.InterfaceC4870qb;
import com.applovin.impl.adview.C4133a;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.network.C5055d;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AppLovinAdServiceImpl implements AppLovinAdService, C4958a.a {

    /* JADX INFO: renamed from: a */
    private final C5018j f58061a;

    /* JADX INFO: renamed from: b */
    private final C5030n f58062b;

    /* JADX INFO: renamed from: c */
    private final Map f58063c;

    /* JADX INFO: renamed from: d */
    private final Object f58064d = new Object();

    /* JADX INFO: renamed from: e */
    private final Map f58065e = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: f */
    private final AtomicReference f58066f = new AtomicReference();

    /* JADX INFO: renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$a */
    class C4947a implements ArrayService.DirectDownloadListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4963b f58067a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Uri f58068b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC4788o9 f58069c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f58070d;

        C4947a(AbstractC4963b abstractC4963b, Uri uri, AbstractC4788o9 abstractC4788o9, Context context) {
            this.f58067a = abstractC4963b;
            this.f58068b = uri;
            this.f58069c = abstractC4788o9;
            this.f58070d = context;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDismissed() {
            AppLovinAdServiceImpl.this.f58061a.m52055e0().resumeForClick();
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDisplayed() {
            AppLovinAdServiceImpl.this.f58061a.m52055e0().pauseForClick();
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onFailure() {
            C5030n unused = AppLovinAdServiceImpl.this.f58062b;
            if (C5030n.m52216a()) {
                AppLovinAdServiceImpl.this.f58062b.m52227a("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
            }
            AppLovinAdServiceImpl.this.m51556a(this.f58067a, this.f58068b, this.f58069c, this.f58070d);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$b */
    /* JADX INFO: loaded from: classes11.dex */
    class C4948b implements ArrayService.DirectDownloadListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4133a f58072a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC4963b f58073b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AppLovinAdView f58074c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Uri f58075d;

        C4948b(C4133a c4133a, AbstractC4963b abstractC4963b, AppLovinAdView appLovinAdView, Uri uri) {
            this.f58072a = c4133a;
            this.f58073b = abstractC4963b;
            this.f58074c = appLovinAdView;
            this.f58075d = uri;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDismissed() {
            if (this.f58072a != null) {
                AppLovinAdServiceImpl.this.f58061a.m52055e0().resumeForClick();
                AbstractC4358fc.m47834a(this.f58072a.m45942e(), this.f58073b, this.f58074c);
            }
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDisplayed() {
            AppLovinAdServiceImpl.this.f58061a.m52055e0().pauseForClick();
            C4133a c4133a = this.f58072a;
            if (c4133a != null) {
                c4133a.m45952x();
                AbstractC4358fc.m47902c(this.f58072a.m45942e(), this.f58073b, this.f58074c);
            }
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onFailure() {
            C5030n unused = AppLovinAdServiceImpl.this.f58062b;
            if (C5030n.m52216a()) {
                AppLovinAdServiceImpl.this.f58062b.m52227a("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
            }
            AppLovinAdServiceImpl.this.m51557a(this.f58073b, this.f58074c, this.f58072a, this.f58075d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$c */
    /* JADX INFO: loaded from: classes5.dex */
    class C4949c implements InterfaceC4870qb {

        /* JADX INFO: renamed from: a */
        private final C4950d f58077a;

        private C4949c(C4950d c4950d) {
            this.f58077a = c4950d;
        }

        /* synthetic */ C4949c(AppLovinAdServiceImpl appLovinAdServiceImpl, C4950d c4950d, C4947a c4947a) {
            this(c4950d);
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i3) {
            failedToReceiveAdV2(new AppLovinError(i3, ""));
        }

        @Override // com.applovin.impl.InterfaceC4870qb
        public void failedToReceiveAdV2(AppLovinError appLovinError) {
            Collection collectionEmptySet = Collections.emptySet();
            synchronized (this.f58077a.f58079a) {
                try {
                    if (!this.f58077a.f58081c) {
                        collectionEmptySet = new HashSet(this.f58077a.f58082d);
                        this.f58077a.f58082d.clear();
                    }
                    C4950d c4950d = this.f58077a;
                    c4950d.f58080b = false;
                    c4950d.f58081c = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = collectionEmptySet.iterator();
            while (it.hasNext()) {
                AppLovinAdServiceImpl.this.m51568b(appLovinError, (AppLovinAdLoadListener) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$d */
    /* JADX INFO: loaded from: classes3.dex */
    private static class C4950d {

        /* JADX INFO: renamed from: a */
        final Object f58079a;

        /* JADX INFO: renamed from: b */
        boolean f58080b;

        /* JADX INFO: renamed from: c */
        boolean f58081c;

        /* JADX INFO: renamed from: d */
        final Collection f58082d;

        private C4950d() {
            this.f58079a = new Object();
            this.f58082d = new HashSet();
        }

        /* synthetic */ C4950d(C4947a c4947a) {
            this();
        }

        public String toString() {
            return "AdLoadState{, isWaitingForAd=" + this.f58080b + ", isReloadingExpiredAd=" + this.f58081c + ", pendingAdListeners=" + this.f58082d + '}';
        }
    }

    AppLovinAdServiceImpl(C5018j c5018j) {
        this.f58061a = c5018j;
        this.f58062b = c5018j.m52003I();
        HashMap map = new HashMap(6);
        this.f58063c = map;
        C4947a c4947a = null;
        map.put(C4420h0.m48371c(), new C4950d(c4947a));
        map.put(C4420h0.m48374k(), new C4950d(c4947a));
        map.put(C4420h0.m48373j(), new C4950d(c4947a));
        map.put(C4420h0.m48376m(), new C4950d(c4947a));
        map.put(C4420h0.m48369b(), new C4950d(c4947a));
        map.put(C4420h0.m48372h(), new C4950d(c4947a));
    }

    /* JADX INFO: renamed from: a */
    private C4950d m51535a(C4420h0 c4420h0) {
        C4950d c4950d;
        synchronized (this.f58064d) {
            try {
                c4950d = (C4950d) this.f58063c.get(c4420h0);
                if (c4950d == null) {
                    c4950d = new C4950d(null);
                    this.f58063c.put(c4420h0, c4950d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4950d;
    }

    /* JADX INFO: renamed from: a */
    private String m51537a(String str, long j3, int i3, String str2, boolean z2) {
        try {
            if (!StringUtils.isValidString(str)) {
                return null;
            }
            if (i3 < 0 || i3 > 100) {
                i3 = 0;
            }
            return Uri.parse(str).buildUpon().appendQueryParameter("et_s", Long.toString(j3)).appendQueryParameter("pv", Integer.toString(i3)).appendQueryParameter("vid_ts", str2).appendQueryParameter("uvs", Boolean.toString(z2)).build().toString();
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f58062b.m52228a("AppLovinAdService", "Unknown error parsing the video end url: " + str, th);
            }
            this.f58061a.m51997D().m49517a("AppLovinAdService", "buildVideoEndUrl", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m51538a(String str, long j3, long j4, List list, boolean z2, int i3) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("et_ms", Long.toString(j3)).appendQueryParameter("vs_ms", Long.toString(j4));
        if (list != null && list.size() > 0) {
            builderAppendQueryParameter.appendQueryParameter("ec_ms", list.toString());
        }
        if (i3 != C5012h.f58269i) {
            builderAppendQueryParameter.appendQueryParameter("musw_ch", Boolean.toString(z2));
            builderAppendQueryParameter.appendQueryParameter("musw_st", Boolean.toString(C5012h.m51908a(i3)));
        }
        return builderAppendQueryParameter.build().toString();
    }

    /* JADX INFO: renamed from: a */
    private List m51539a(Uri uri, String str) {
        List<String> queryParameters = uri.getQueryParameters(str);
        ArrayList arrayList = new ArrayList(queryParameters.size());
        Iterator<String> it = queryParameters.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Uri.parse(it.next()));
            } catch (Throwable th) {
                this.f58061a.m52003I();
                if (C5030n.m52216a()) {
                    this.f58061a.m52003I().m52234k("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
                }
                this.f58061a.m51997D().m49517a("AppLovinAdService", "buildDeepLinkPlusUrlList", th);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m51540a() {
        Map<String, String> mapTryToStringMap;
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking app killed during ad from previous run.");
        }
        String str = (String) this.f58061a.m52044b(C5171uj.f59647P);
        if (TextUtils.isEmpty(str)) {
            if (C5030n.m52216a()) {
                this.f58062b.m52227a("AppLovinAdService", "Couldn't get last ad data. Tracking event with empty data.");
            }
            mapTryToStringMap = null;
        } else {
            mapTryToStringMap = JsonUtils.tryToStringMap(JsonUtils.jsonObjectFromJsonString(str, new JSONObject()));
        }
        this.f58061a.m51997D().m49512a(C4540ka.f55746N, (Map) mapTryToStringMap);
        String str2 = (String) this.f58061a.m52044b(C5171uj.f59646O);
        if (str2 == null) {
            if (C5030n.m52216a()) {
                this.f58062b.m52234k("AppLovinAdService", "Unable to track app killed during ad from previous run. Missing app killed tracking URLs.");
                return;
            }
            return;
        }
        JSONObject jSONObjectJsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(str2, null);
        String string = JsonUtils.getString(jSONObjectJsonObjectFromJsonString, "app_killed_postback_url", null);
        String string2 = JsonUtils.getString(jSONObjectJsonObjectFromJsonString, "app_killed_postback_backup_url", null);
        Long l2 = (Long) this.f58061a.m52044b(C5171uj.f59645N);
        if (l2 != null) {
            string = StringUtils.appendQueryParameter(string, "imp_duration_ms", String.valueOf(l2));
            string2 = StringUtils.appendQueryParameter(string2, "imp_duration_ms", String.valueOf(l2));
        }
        m51547a(new C4932s(string, string2));
    }

    /* JADX INFO: renamed from: a */
    private void m51541a(Uri uri, AbstractC4963b abstractC4963b, AppLovinAdView appLovinAdView, C4133a c4133a, Context context) {
        if (AbstractC5140tp.m52723a(uri, context, this.f58061a)) {
            AbstractC4358fc.m47879b(c4133a.m45942e(), abstractC4963b, appLovinAdView);
        }
        c4133a.m45952x();
    }

    /* JADX INFO: renamed from: a */
    private void m51542a(Uri uri, AbstractC4963b abstractC4963b, AppLovinAdView appLovinAdView, C4133a c4133a, Context context, C5018j c5018j) {
        if (uri == null || !StringUtils.isValidString(uri.getQuery())) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("AppLovinAdService", "Failed to execute Deep Link+ command - no query parameters found");
                return;
            }
            return;
        }
        Uri uriM51565b = m51565b(uri, "primaryUrl");
        List listM51539a = m51539a(uri, "primaryTrackingUrl");
        Uri uriM51565b2 = m51565b(uri, "fallbackUrl");
        List listM51539a2 = m51539a(uri, "fallbackTrackingUrl");
        if (uriM51565b == null && uriM51565b2 == null) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("AppLovinAdService", "Failed to parse both primary and backup URLs for Deep Link+ command");
                return;
            }
            return;
        }
        if (!m51563a(uriM51565b, "primary", listM51539a, abstractC4963b, appLovinAdView, c4133a, context, c5018j)) {
            m51563a(uriM51565b2, "backup", listM51539a2, abstractC4963b, appLovinAdView, c4133a, context, c5018j);
        }
        if (c4133a != null) {
            c4133a.m45952x();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51543a(Uri uri, AbstractC4963b abstractC4963b, C4133a c4133a, final AbstractC4788o9 abstractC4788o9) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Forwarding click " + uri);
        }
        abstractC4963b.setMaxAdValue("forwarding_clicked_url", uri.toString());
        String str = this.f58061a.m52058f0().getExtraParameters().get("close_ad_on_forwarding_click_scheme");
        if (StringUtils.isValidString(str) && Boolean.parseBoolean(str)) {
            if (abstractC4788o9 != null) {
                AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.sdk.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58624b.m51546a(abstractC4788o9);
                    }
                });
            } else {
                if (c4133a == null || AbstractC5325yp.m54237a(abstractC4963b.getSize())) {
                    return;
                }
                if (C5030n.m52216a()) {
                    this.f58062b.m52227a("AppLovinAdService", "Closing ad after forwarding click");
                }
                c4133a.m45953z();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51544a(final C4420h0 c4420h0, final C4949c c4949c) {
        AppLovinAdImpl appLovinAdImplM51871e = this.f58061a.m52062h().m51871e(c4420h0);
        if (appLovinAdImplM51871e == null || appLovinAdImplM51871e.isExpired()) {
            MaxAdFormat maxAdFormatM48377d = c4420h0.m48377d();
            if (((Boolean) this.f58061a.m52027a(C5097sj.f58892Y0)).booleanValue() && maxAdFormatM48377d != null && maxAdFormatM48377d.isFullscreenAd()) {
                this.f58061a.m52059g().m51859a(c4420h0, new C5000d.a() { // from class: com.applovin.impl.sdk.r
                    @Override // com.applovin.impl.sdk.C5000d.a
                    /* JADX INFO: renamed from: a */
                    public final void mo51864a(AbstractC4963b abstractC4963b) {
                        this.f58586a.m51548a(c4949c, c4420h0, abstractC4963b);
                    }
                });
                return;
            } else {
                m51558a(new C4801om(c4420h0, c4949c, this.f58061a));
                return;
            }
        }
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Using pre-loaded ad: " + appLovinAdImplM51871e + " for " + c4420h0);
        }
        c4949c.adReceived(appLovinAdImplM51871e);
    }

    /* JADX INFO: renamed from: a */
    private void m51545a(C4420h0 c4420h0, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (c4420h0 == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        if (appLovinAdLoadListener == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        this.f58061a.m52003I();
        if (C5030n.m52216a()) {
            this.f58061a.m52003I().m52227a("AppLovinAdService", "Loading next ad of zone {" + c4420h0 + "}...");
        }
        C4950d c4950dM51535a = m51535a(c4420h0);
        synchronized (c4950dM51535a.f58079a) {
            try {
                c4950dM51535a.f58082d.add(appLovinAdLoadListener);
                if (!c4950dM51535a.f58080b) {
                    c4950dM51535a.f58080b = true;
                    m51544a(c4420h0, new C4949c(this, c4950dM51535a, null));
                } else if (C5030n.m52216a()) {
                    this.f58062b.m52227a("AppLovinAdService", "Already waiting on an ad load...");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51546a(AbstractC4788o9 abstractC4788o9) {
        if (abstractC4788o9 != null) {
            if (C5030n.m52216a()) {
                this.f58062b.m52227a("AppLovinAdService", "Dismissing ad after forwarding click");
            }
            abstractC4788o9.mo50417f();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51547a(C4932s c4932s) {
        if (StringUtils.isValidString(c4932s.m51327c())) {
            this.f58061a.m52023W().m52322e(C5055d.m52325b().m52365d(c4932s.m51327c()).m52355a(StringUtils.isValidString(c4932s.m51325a()) ? c4932s.m51325a() : null).m52356a(c4932s.m51326b()).m52357a(false).m52361b(c4932s.m51328d()).m52358a());
        } else if (C5030n.m52216a()) {
            this.f58062b.m52234k("AppLovinAdService", "Requested a postback dispatch for a null URL; nothing to do...");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51548a(final C4949c c4949c, C4420h0 c4420h0, final AbstractC4963b abstractC4963b) {
        if (abstractC4963b != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.w
                @Override // java.lang.Runnable
                public final void run() {
                    c4949c.adReceived(abstractC4963b);
                }
            });
        } else {
            m51558a(new C4801om(c4420h0, c4949c, this.f58061a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51555a(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        try {
            m51571c(appLovinError, appLovinAdLoadListener);
        } catch (Throwable th) {
            C5030n.m52220c("AppLovinAdService", "Unable to notify listener about ad load failure", th);
            StringBuilder sb = new StringBuilder();
            sb.append("notifyAdLoadFailedCallback");
            sb.append(appLovinAdLoadListener instanceof InterfaceC4870qb ? "V2" : "");
            this.f58061a.m51997D().m49517a("AppLovinAdService", sb.toString(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51556a(AbstractC4963b abstractC4963b, Uri uri, AbstractC4788o9 abstractC4788o9, Context context) {
        if (m51564a(uri.getScheme())) {
            m51543a(uri, abstractC4963b, (C4133a) null, abstractC4788o9);
        } else if (AbstractC5140tp.m52725b(uri)) {
            m51542a(uri, abstractC4963b, (AppLovinAdView) null, (C4133a) null, context, this.f58061a);
        } else {
            AbstractC5140tp.m52723a(uri, context, this.f58061a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51557a(AbstractC4963b abstractC4963b, AppLovinAdView appLovinAdView, C4133a c4133a, Uri uri) {
        Context context;
        if (!((Boolean) this.f58061a.m52027a(C5097sj.f58728B)).booleanValue() || (context = AbstractC5363zq.m54533a(appLovinAdView, this.f58061a)) == null) {
            context = appLovinAdView.getContext();
        }
        Context context2 = context;
        if (m51564a(uri.getScheme())) {
            m51543a(uri, abstractC4963b, c4133a, (AbstractC4788o9) null);
        } else if (AbstractC5140tp.m52725b(uri)) {
            m51542a(uri, abstractC4963b, appLovinAdView, c4133a, context2, this.f58061a);
        } else {
            m51541a(uri, abstractC4963b, appLovinAdView, c4133a, context2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51558a(AbstractRunnableC5321yl abstractRunnableC5321yl) {
        if (!this.f58061a.m52084s0()) {
            C5030n.m52225j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        this.f58061a.m52050c();
        this.f58061a.m52066i0().m52699a(abstractRunnableC5321yl, C5137tm.b.CORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51559a(final AppLovinAd appLovinAd, final AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.sdk.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f58591b.m51561a(appLovinAdLoadListener, appLovinAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51561a(AppLovinAdLoadListener appLovinAdLoadListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdLoadListener.adReceived(appLovinAd);
        } catch (Throwable th) {
            C5030n.m52220c("AppLovinAdService", "Unable to notify listener about a newly loaded ad", th);
            this.f58061a.m51997D().m49517a("AppLovinAdService", "notifyAdLoadedCallback", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51562a(final AppLovinAdLoadListener appLovinAdLoadListener, JSONObject jSONObject, C4420h0 c4420h0, final AbstractC4963b abstractC4963b) {
        if (abstractC4963b != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.x
                @Override // java.lang.Runnable
                public final void run() {
                    appLovinAdLoadListener.adReceived(abstractC4963b);
                }
            });
        } else {
            m51558a(new C5174um(jSONObject, c4420h0, appLovinAdLoadListener, this.f58061a));
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m51563a(Uri uri, String str, List list, AbstractC4963b abstractC4963b, AppLovinAdView appLovinAdView, C4133a c4133a, Context context, C5018j c5018j) {
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("AppLovinAdService", "Opening " + str + " URL: " + uri);
        }
        boolean zM52723a = AbstractC5140tp.m52723a(uri, context, c5018j);
        if (zM52723a) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("AppLovinAdService", "URL opened successfully, dispatching tracking URLs: " + list);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c5018j.m52024X().dispatchPostbackAsync(((Uri) it.next()).toString(), null);
            }
            if (c4133a != null) {
                AbstractC4358fc.m47879b(c4133a.m45942e(), abstractC4963b, appLovinAdView);
            }
        } else {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("AppLovinAdService", "URL failed to open");
            }
        }
        return zM52723a;
    }

    /* JADX INFO: renamed from: a */
    private boolean m51564a(String str) {
        String str2 = this.f58061a.m52058f0().getExtraParameters().get("forwarding_click_scheme");
        return StringUtils.isValidString(str2) && StringUtils.isValidString(str) && str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: b */
    private Uri m51565b(Uri uri, String str) {
        try {
            return Uri.parse(uri.getQueryParameter(str));
        } catch (Throwable th) {
            this.f58061a.m52003I();
            if (C5030n.m52216a()) {
                this.f58061a.m52003I().m52234k("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
            }
            this.f58061a.m51997D().m49517a("AppLovinAdService", "buildDeepLinkPlusUrl", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m51568b(final AppLovinError appLovinError, final AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.sdk.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f58601b.m51555a(appLovinError, appLovinAdLoadListener);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private boolean m51569b() {
        if (Build.VERSION.SDK_INT < 30) {
            return true;
        }
        Context contextM51984m = C5018j.m51984m();
        ApplicationExitInfo applicationExitInfoM42510a = AbstractC3706b.m42510a(((ActivityManager) contextM51984m.getSystemService("activity")).getHistoricalProcessExitReasons(contextM51984m.getPackageName(), 0, 1).get(0));
        return applicationExitInfoM42510a.getReason() == 10 || applicationExitInfoM42510a.getReason() == 11;
    }

    /* JADX INFO: renamed from: c */
    private void m51571c(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (appLovinAdLoadListener instanceof InterfaceC4870qb) {
            ((InterfaceC4870qb) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
    }

    public void addCustomQueryParams(Map<String, String> map) {
        this.f58065e.putAll(map);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void collectBidToken(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "collectBidToken(listener=" + appLovinBidTokenCollectionListener + ")");
        }
        this.f58061a.m52092x().m52150a(appLovinBidTokenCollectionListener);
    }

    public AppLovinAd dequeueAd(C4420h0 c4420h0) {
        AppLovinAdImpl appLovinAdImplM51868a = this.f58061a.m52062h().m51868a(c4420h0);
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Dequeued ad: " + appLovinAdImplM51868a + " for zone: " + c4420h0 + "...");
        }
        return appLovinAdImplM51868a;
    }

    public JSONObject getAndResetCustomPostBody() {
        return (JSONObject) this.f58066f.getAndSet(null);
    }

    public Map<String, String> getAndResetCustomQueryParams() {
        Map<String, String> map;
        synchronized (this.f58065e) {
            map = CollectionUtils.map(this.f58065e);
            this.f58065e.clear();
        }
        return map;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public String getBidToken() {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "getBidToken()");
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        String strM52141D = this.f58061a.m52092x().m52141D();
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        if (StringUtils.isValidString(strM52141D) && C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Successfully retrieved bid token");
        }
        return strM52141D;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
    }

    public void loadNextAd(String str, AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForAdToken(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneId(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
    }

    public void loadNextIncentivizedAd(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Loading next incentivized ad of zone {" + str + "}");
        }
        m51545a(C4420h0.m48370b(str), appLovinAdLoadListener);
    }

    public void maybeFireAppKilledWhilePlayingAdPostback() {
        Long l2;
        if (((Boolean) this.f58061a.m52027a(C5097sj.f58953g2)).booleanValue() && (l2 = (Long) this.f58061a.m52044b(C5171uj.f59644M)) != null && System.currentTimeMillis() - l2.longValue() <= ((Long) this.f58061a.m52027a(C5097sj.f58985k2)).longValue()) {
            if (((Boolean) this.f58061a.m52027a(C5097sj.f58977j2)).booleanValue() || m51569b()) {
                m51540a();
            }
        }
    }

    public void maybeSubmitPersistentPostbacks(List<C4932s> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<C4932s> it = list.iterator();
        while (it.hasNext()) {
            m51547a(it.next());
        }
    }

    @Override // com.applovin.impl.sdk.C4958a.a
    public void onAdExpired(InterfaceC4465i8 interfaceC4465i8) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) interfaceC4465i8;
        C4420h0 adZone = appLovinAdImpl.getAdZone();
        if (C5030n.m52216a()) {
            this.f58062b.m52234k("AppLovinAdService", "Ad expired for zone: " + adZone);
        }
        this.f58061a.m52062h().m51870b(appLovinAdImpl);
        if (this.f58061a.m52095y0() || !((Boolean) this.f58061a.m52027a(C5097sj.f58936e1)).booleanValue()) {
            return;
        }
        C4950d c4950dM51535a = m51535a(adZone);
        synchronized (c4950dM51535a.f58079a) {
            try {
                if (!c4950dM51535a.f58080b) {
                    this.f58061a.m52003I();
                    if (C5030n.m52216a()) {
                        this.f58061a.m52003I().m52227a("AppLovinAdService", "Reloading ad after expiration for zone {" + adZone + "}...");
                    }
                    c4950dM51535a.f58080b = true;
                    c4950dM51535a.f58081c = true;
                    m51544a(adZone, new C4949c(this, c4950dM51535a, null));
                } else if (C5030n.m52216a()) {
                    this.f58062b.m52227a("AppLovinAdService", "Cancelled expired ad reload. Already waiting on an ad load...");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setCustomPostBody(JSONObject jSONObject) {
        this.f58066f.set(jSONObject);
    }

    @NonNull
    public String toString() {
        return "AppLovinAdService{adLoadStates=" + this.f58063c + '}';
    }

    public void trackAndLaunchClick(AbstractC4963b abstractC4963b, AppLovinAdView appLovinAdView, C4133a c4133a, Uri uri, @Nullable MotionEvent motionEvent, boolean z2, @Nullable Bundle bundle) {
        if (abstractC4963b == null) {
            if (C5030n.m52216a()) {
                this.f58062b.m52230b("AppLovinAdService", "Unable to track ad view click. No ad specified");
                return;
            }
            return;
        }
        if (bundle == null || !Boolean.parseBoolean(bundle.getString("skip_click_tracking"))) {
            if (C5030n.m52216a()) {
                this.f58062b.m52227a("AppLovinAdService", "Tracking click on an ad...");
            }
            boolean z3 = bundle != null && Boolean.parseBoolean(bundle.getString("install_click"));
            maybeSubmitPersistentPostbacks(abstractC4963b.m51742b(motionEvent, z2, z3));
            if (this.f58061a.m52025Y() != null) {
                this.f58061a.m52025Y().m52429b(abstractC4963b.m51752d(motionEvent, false, z3), motionEvent);
            }
        } else if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Skipping tracking for click on an ad...");
        }
        if (appLovinAdView == null || uri == null) {
            if (C5030n.m52216a()) {
                this.f58062b.m52230b("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
            }
        } else if (abstractC4963b.isDirectDownloadEnabled()) {
            this.f58061a.m52073n().startDirectInstallOrDownloadProcess(abstractC4963b, bundle, new C4948b(c4133a, abstractC4963b, appLovinAdView, uri));
        } else {
            m51557a(abstractC4963b, appLovinAdView, c4133a, uri);
        }
    }

    public void trackAndLaunchVideoClick(AbstractC4963b abstractC4963b, Uri uri, MotionEvent motionEvent, @Nullable Bundle bundle, AbstractC4788o9 abstractC4788o9, Context context) {
        if (abstractC4963b == null) {
            if (C5030n.m52216a()) {
                this.f58062b.m52230b("AppLovinAdService", "Unable to track video click. No ad specified");
                return;
            }
            return;
        }
        if (bundle == null || !Boolean.parseBoolean(bundle.getString("skip_click_tracking"))) {
            if (C5030n.m52216a()) {
                this.f58062b.m52227a("AppLovinAdService", "Tracking VIDEO click on an ad...");
            }
            boolean z2 = bundle != null && Boolean.parseBoolean(bundle.getString("install_click"));
            maybeSubmitPersistentPostbacks(abstractC4963b.m51736a(motionEvent, z2));
            if (this.f58061a.m52025Y() != null) {
                this.f58061a.m52025Y().m52429b(abstractC4963b.m51752d(motionEvent, true, z2), motionEvent);
            }
        } else if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Skipping tracking for VIDEO click on an ad...");
        }
        if (abstractC4963b.isDirectDownloadEnabled()) {
            this.f58061a.m52073n().startDirectInstallOrDownloadProcess(abstractC4963b, bundle, new C4947a(abstractC4963b, uri, abstractC4788o9, context));
        } else {
            m51556a(abstractC4963b, uri, abstractC4788o9, context);
        }
    }

    public void trackCustomTabsNavigationAborted(AbstractC4963b abstractC4963b) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking Custom Tabs navigation aborted on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC4963b.m51788t());
    }

    public void trackCustomTabsNavigationFailed(AbstractC4963b abstractC4963b) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking Custom Tabs navigation failed on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC4963b.m51790u());
    }

    public void trackCustomTabsNavigationFinished(AbstractC4963b abstractC4963b) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking Custom Tabs navigation finished on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC4963b.m51791v());
    }

    public void trackCustomTabsNavigationStarted(AbstractC4963b abstractC4963b) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking Custom Tabs navigation started on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC4963b.m51793w());
    }

    public void trackCustomTabsTabHidden(AbstractC4963b abstractC4963b) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking Custom Tabs tab hidden on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC4963b.m51797y());
    }

    public void trackCustomTabsTabShown(AbstractC4963b abstractC4963b) {
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking Custom Tabs tab shown on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC4963b.m51799z());
    }

    public void trackFullScreenAdClosed(AbstractC4963b abstractC4963b, long j3, List<Long> list, long j4, boolean z2, int i3) {
        if (abstractC4963b == null) {
            if (C5030n.m52216a()) {
                this.f58062b.m52230b("AppLovinAdService", "Unable to track ad closed. No ad specified.");
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking ad closed...");
        }
        List<C4932s> listM51751d = abstractC4963b.m51751d();
        if (listM51751d == null || listM51751d.isEmpty()) {
            if (C5030n.m52216a()) {
                this.f58062b.m52234k("AppLovinAdService", "Unable to track ad closed for AD #" + abstractC4963b.getAdIdNumber() + ". Missing ad close tracking URL." + abstractC4963b.getAdIdNumber());
                return;
            }
            return;
        }
        for (C4932s c4932s : listM51751d) {
            String strM51538a = m51538a(c4932s.m51327c(), j3, j4, list, z2, i3);
            String strM51538a2 = m51538a(c4932s.m51325a(), j3, j4, list, z2, i3);
            if (StringUtils.isValidString(strM51538a)) {
                m51547a(new C4932s(strM51538a, strM51538a2));
            } else if (C5030n.m52216a()) {
                this.f58062b.m52230b("AppLovinAdService", "Failed to parse url: " + c4932s.m51327c());
            }
        }
    }

    public void trackImpression(AbstractC4963b abstractC4963b) {
        if (abstractC4963b == null) {
            if (C5030n.m52216a()) {
                this.f58062b.m52230b("AppLovinAdService", "Unable to track impression click. No ad specified");
            }
        } else {
            if (C5030n.m52216a()) {
                this.f58062b.m52227a("AppLovinAdService", "Tracking impression on ad...");
            }
            maybeSubmitPersistentPostbacks(abstractC4963b.mo46251F());
            if (this.f58061a.m52025Y() != null) {
                this.f58061a.m52025Y().m52428b(abstractC4963b.getPrivacySandboxImpressionAttributionUrls());
            }
        }
    }

    public void trackVideoEnd(AbstractC4963b abstractC4963b, long j3, int i3, boolean z2) {
        if (abstractC4963b == null) {
            if (C5030n.m52216a()) {
                this.f58062b.m52230b("AppLovinAdService", "Unable to track video end. No ad specified");
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            this.f58062b.m52227a("AppLovinAdService", "Tracking video end on ad...");
        }
        List<C4932s> listM51782p0 = abstractC4963b.m51782p0();
        if (listM51782p0 == null || listM51782p0.isEmpty()) {
            if (C5030n.m52216a()) {
                this.f58062b.m52234k("AppLovinAdService", "Unable to submit persistent postback for AD #" + abstractC4963b.getAdIdNumber() + ". Missing video end tracking URL.");
                return;
            }
            return;
        }
        String string = Long.toString(System.currentTimeMillis());
        for (C4932s c4932s : listM51782p0) {
            if (StringUtils.isValidString(c4932s.m51327c())) {
                String strM51537a = m51537a(c4932s.m51327c(), j3, i3, string, z2);
                String strM51537a2 = m51537a(c4932s.m51325a(), j3, i3, string, z2);
                if (strM51537a != null) {
                    m51547a(new C4932s(strM51537a, strM51537a2));
                } else if (C5030n.m52216a()) {
                    this.f58062b.m52230b("AppLovinAdService", "Failed to parse url: " + c4932s.m51327c());
                }
            } else if (C5030n.m52216a()) {
                this.f58062b.m52234k("AppLovinAdService", "Requested a postback dispatch for an empty video end URL; nothing to do...");
            }
        }
    }
}
