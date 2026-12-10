package com.google.firebase.crashlytics.internal.settings;

import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.network.HttpGetRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.network.HttpResponse;
import com.json.C13467f5;
import com.json.C13832nb;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
class DefaultSettingsSpiCall implements SettingsSpiCall {

    /* JADX INFO: renamed from: a */
    private final String f89875a;

    /* JADX INFO: renamed from: b */
    private final HttpRequestFactory f89876b;

    /* JADX INFO: renamed from: c */
    private final Logger f89877c;

    public DefaultSettingsSpiCall(String str, HttpRequestFactory httpRequestFactory) {
        this(str, httpRequestFactory, Logger.m82701f());
    }

    DefaultSettingsSpiCall(String str, HttpRequestFactory httpRequestFactory, Logger logger) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f89877c = logger;
        this.f89876b = httpRequestFactory;
        this.f89875a = str;
    }

    /* JADX INFO: renamed from: b */
    private HttpGetRequest m83631b(HttpGetRequest httpGetRequest, SettingsRequest settingsRequest) {
        m83632c(httpGetRequest, "X-CRASHLYTICS-GOOGLE-APP-ID", settingsRequest.f89907a);
        m83632c(httpGetRequest, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        m83632c(httpGetRequest, "X-CRASHLYTICS-API-CLIENT-VERSION", CrashlyticsCore.m82863m());
        m83632c(httpGetRequest, "Accept", C13832nb.f102270L);
        m83632c(httpGetRequest, "X-CRASHLYTICS-DEVICE-MODEL", settingsRequest.f89908b);
        m83632c(httpGetRequest, "X-CRASHLYTICS-OS-BUILD-VERSION", settingsRequest.f89909c);
        m83632c(httpGetRequest, "X-CRASHLYTICS-OS-DISPLAY-VERSION", settingsRequest.f89910d);
        m83632c(httpGetRequest, "X-CRASHLYTICS-INSTALLATION-ID", settingsRequest.f89911e.mo82944a().mo82729c());
        return httpGetRequest;
    }

    /* JADX INFO: renamed from: c */
    private void m83632c(HttpGetRequest httpGetRequest, String str, String str2) {
        if (str2 != null) {
            httpGetRequest.m83542d(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    private JSONObject m83633e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e3) {
            this.f89877c.m82711l("Failed to parse settings JSON from " + this.f89875a, e3);
            this.f89877c.m82710k("Settings response " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private Map m83634f(SettingsRequest settingsRequest) {
        HashMap map = new HashMap();
        map.put("build_version", settingsRequest.f89914h);
        map.put("display_version", settingsRequest.f89913g);
        map.put("source", Integer.toString(settingsRequest.f89915i));
        String str = settingsRequest.f89912f;
        if (!TextUtils.isEmpty(str)) {
            map.put(C13467f5.f100128o, str);
        }
        return map;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsSpiCall
    /* JADX INFO: renamed from: a */
    public JSONObject mo83635a(SettingsRequest settingsRequest, boolean z2) {
        CrashlyticsWorkers.m83011d();
        if (!z2) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map mapM83634f = m83634f(settingsRequest);
            HttpGetRequest httpGetRequestM83631b = m83631b(m83636d(mapM83634f), settingsRequest);
            this.f89877c.m82702b("Requesting settings from " + this.f89875a);
            this.f89877c.m82708i("Settings query params were: " + mapM83634f);
            return m83637g(httpGetRequestM83631b.m83541c());
        } catch (IOException e3) {
            this.f89877c.m82705e("Settings request failed.", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    protected HttpGetRequest m83636d(Map map) {
        return this.f89876b.m83543a(this.f89875a, map).m83542d("User-Agent", "Crashlytics Android SDK/" + CrashlyticsCore.m82863m()).m83542d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    /* JADX INFO: renamed from: g */
    JSONObject m83637g(HttpResponse httpResponse) {
        int iM83545b = httpResponse.m83545b();
        this.f89877c.m82708i("Settings response code was: " + iM83545b);
        if (m83638h(iM83545b)) {
            return m83633e(httpResponse.m83544a());
        }
        this.f89877c.m82704d("Settings request failed; (status: " + iM83545b + ") from " + this.f89875a);
        return null;
    }

    /* JADX INFO: renamed from: h */
    boolean m83638h(int i3) {
        return i3 == 200 || i3 == 201 || i3 == 202 || i3 == 203;
    }
}
