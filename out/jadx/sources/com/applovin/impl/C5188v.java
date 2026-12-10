package com.applovin.impl;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import io.appmetrica.analytics.BuildConfig;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.v */
/* JADX INFO: loaded from: classes2.dex */
public class C5188v implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: a */
    private final C5018j f59776a;

    /* JADX INFO: renamed from: b */
    private final Object f59777b = new Object();

    /* JADX INFO: renamed from: c */
    private final LinkedHashMap f59778c = new a();

    /* JADX INFO: renamed from: d */
    private final Set f59779d = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: com.applovin.impl.v$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends LinkedHashMap {
        a() {
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > 16;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.v$b */
    /* JADX INFO: loaded from: classes14.dex */
    public interface b {
        void onCreativeIdGenerated(String str, String str2);
    }

    public C5188v(C5018j c5018j) {
        this.f59776a = c5018j;
        if (StringUtils.isValidString(m53074b())) {
            AppLovinCommunicator.getInstance(C5018j.m51984m()).subscribe(this, "safedk_ad_info");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m53071a() {
        return m53075b("getSdkKey");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53072a(b bVar, String str, String str2) {
        this.f59776a.m52003I();
        if (C5030n.m52216a()) {
            this.f59776a.m52003I().m52227a("AdReviewManager", "Notifying Ad Review creative id generated for listener: " + bVar);
        }
        bVar.onCreativeIdGenerated(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static String m53074b() {
        return m53075b(MobileAdsBridge.versionMethodName);
    }

    /* JADX INFO: renamed from: b */
    private static String m53075b(String str) {
        Class<?> cls;
        try {
            try {
                cls = Class.forName("com.applovin.quality.AppLovinQualityService");
            } catch (Throwable unused) {
                cls = Class.forName("com.safedk.android.SafeDK");
            }
            return (String) cls.getMethod(str, null).invoke(null, null);
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public Bundle m53076a(String str) {
        Bundle bundle;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f59777b) {
            bundle = (Bundle) this.f59778c.get(str);
        }
        this.f59776a.m52003I();
        if (C5030n.m52216a()) {
            this.f59776a.m52003I().m52227a("AdReviewManager", "Retrieved ad info (" + bundle + ") for serve id: " + str);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public void m53077a(b bVar) {
        this.f59779d.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public void m53078b(b bVar) {
        this.f59779d.remove(bVar);
    }

    /* JADX INFO: renamed from: c */
    public void m53079c(String str) {
        this.f59776a.m52003I();
        if (C5030n.m52216a()) {
            this.f59776a.m52003I().m52227a("AdReviewManager", "Removing ad info for serve id: " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f59777b) {
            this.f59778c.remove(str);
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return C5188v.class.getSimpleName();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("safedk_ad_info".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle bundle = appLovinCommunicatorMessage.getMessageData().getBundle(BuildConfig.SDK_BUILD_FLAVOR);
            if (bundle == null) {
                this.f59776a.m52003I();
                if (C5030n.m52216a()) {
                    this.f59776a.m52003I().m52234k("AdReviewManager", "Received SafeDK ad info without public data");
                    return;
                }
                return;
            }
            Bundle bundle2 = appLovinCommunicatorMessage.getMessageData().getBundle("private");
            if (bundle2 == null) {
                this.f59776a.m52003I();
                if (C5030n.m52216a()) {
                    this.f59776a.m52003I().m52234k("AdReviewManager", "Received SafeDK ad info without private data");
                    return;
                }
                return;
            }
            if (MaxAdFormat.formatFromString(bundle2.getString("ad_format")) == null) {
                this.f59776a.m52003I();
                if (C5030n.m52216a()) {
                    this.f59776a.m52003I().m52234k("AdReviewManager", "Received SafeDK ad info without ad format");
                    return;
                }
                return;
            }
            final String string = bundle2.getString("id");
            if (TextUtils.isEmpty(string)) {
                this.f59776a.m52003I();
                if (C5030n.m52216a()) {
                    this.f59776a.m52003I().m52234k("AdReviewManager", "Received SafeDK ad info without serve id");
                    return;
                }
                return;
            }
            synchronized (this.f59777b) {
                try {
                    this.f59776a.m52003I();
                    if (C5030n.m52216a()) {
                        this.f59776a.m52003I().m52227a("AdReviewManager", "Storing current SafeDK ad info for serve id: " + string + ", public data: " + bundle);
                    }
                    this.f59778c.put(string, bundle);
                } catch (Throwable th) {
                    throw th;
                }
            }
            final String string2 = bundle.getString("ad_review_creative_id");
            this.f59776a.m52003I();
            if (C5030n.m52216a()) {
                this.f59776a.m52003I().m52227a("AdReviewManager", "Received SafeDK ad info with Ad Review creative id: " + string2);
            }
            if (!StringUtils.isValidString(string2) || this.f59779d.isEmpty()) {
                return;
            }
            HashSet<b> hashSet = new HashSet(this.f59779d);
            this.f59776a.m52003I();
            if (C5030n.m52216a()) {
                this.f59776a.m52003I().m52227a("AdReviewManager", "Notifying listeners: " + this.f59779d);
            }
            for (final b bVar : hashSet) {
                this.f59776a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f59776a, "creativeIdGenerated", new Runnable() { // from class: com.applovin.impl.o70
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57093b.m53072a(bVar, string, string2);
                    }
                }), C5137tm.b.OTHER);
            }
        }
    }
}
