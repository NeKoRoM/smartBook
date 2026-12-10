package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.common.util.BiConsumer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public class ConfigGetParameterHandler {

    /* JADX INFO: renamed from: e */
    public static final Charset f91954e = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: f */
    static final Pattern f91955f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);

    /* JADX INFO: renamed from: g */
    static final Pattern f91956g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    /* JADX INFO: renamed from: a */
    private final Set f91957a = new HashSet();

    /* JADX INFO: renamed from: b */
    private final Executor f91958b;

    /* JADX INFO: renamed from: c */
    private final ConfigCacheClient f91959c;

    /* JADX INFO: renamed from: d */
    private final ConfigCacheClient f91960d;

    public ConfigGetParameterHandler(Executor executor, ConfigCacheClient configCacheClient, ConfigCacheClient configCacheClient2) {
        this.f91958b = executor;
        this.f91959c = configCacheClient;
        this.f91960d = configCacheClient2;
    }

    /* JADX INFO: renamed from: c */
    private void m86550c(final String str, final ConfigContainer configContainer) {
        if (configContainer == null) {
            return;
        }
        synchronized (this.f91957a) {
            try {
                for (final BiConsumer biConsumer : this.f91957a) {
                    this.f91958b.execute(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            biConsumer.accept(str, configContainer);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static ConfigContainer m86551f(ConfigCacheClient configCacheClient) {
        return configCacheClient.m86474f();
    }

    /* JADX INFO: renamed from: g */
    private static Set m86552g(ConfigCacheClient configCacheClient) {
        HashSet hashSet = new HashSet();
        ConfigContainer configContainerM86551f = m86551f(configCacheClient);
        if (configContainerM86551f == null) {
            return hashSet;
        }
        Iterator<String> itKeys = configContainerM86551f.m86486g().keys();
        while (itKeys.hasNext()) {
            hashSet.add(itKeys.next());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: i */
    private static Long m86553i(ConfigCacheClient configCacheClient, String str) {
        ConfigContainer configContainerM86551f = m86551f(configCacheClient);
        if (configContainerM86551f == null) {
            return null;
        }
        try {
            return Long.valueOf(configContainerM86551f.m86486g().getLong(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    private static String m86554k(ConfigCacheClient configCacheClient, String str) {
        ConfigContainer configContainerM86551f = m86551f(configCacheClient);
        if (configContainerM86551f == null) {
            return null;
        }
        try {
            return configContainerM86551f.m86486g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private static void m86556n(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    /* JADX INFO: renamed from: b */
    public void m86557b(BiConsumer biConsumer) {
        synchronized (this.f91957a) {
            this.f91957a.add(biConsumer);
        }
    }

    /* JADX INFO: renamed from: d */
    public Map m86558d() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(m86552g(this.f91959c));
        hashSet.addAll(m86552g(this.f91960d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, m86562l(str));
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public boolean m86559e(String str) {
        String strM86554k = m86554k(this.f91959c, str);
        if (strM86554k != null) {
            if (f91955f.matcher(strM86554k).matches()) {
                m86550c(str, m86551f(this.f91959c));
                return true;
            }
            if (f91956g.matcher(strM86554k).matches()) {
                m86550c(str, m86551f(this.f91959c));
                return false;
            }
        }
        String strM86554k2 = m86554k(this.f91960d, str);
        if (strM86554k2 != null) {
            if (f91955f.matcher(strM86554k2).matches()) {
                return true;
            }
            if (f91956g.matcher(strM86554k2).matches()) {
                return false;
            }
        }
        m86556n(str, "Boolean");
        return false;
    }

    /* JADX INFO: renamed from: h */
    public long m86560h(String str) {
        Long lM86553i = m86553i(this.f91959c, str);
        if (lM86553i != null) {
            m86550c(str, m86551f(this.f91959c));
            return lM86553i.longValue();
        }
        Long lM86553i2 = m86553i(this.f91960d, str);
        if (lM86553i2 != null) {
            return lM86553i2.longValue();
        }
        m86556n(str, "Long");
        return 0L;
    }

    /* JADX INFO: renamed from: j */
    public String m86561j(String str) {
        String strM86554k = m86554k(this.f91959c, str);
        if (strM86554k != null) {
            m86550c(str, m86551f(this.f91959c));
            return strM86554k;
        }
        String strM86554k2 = m86554k(this.f91960d, str);
        if (strM86554k2 != null) {
            return strM86554k2;
        }
        m86556n(str, "String");
        return "";
    }

    /* JADX INFO: renamed from: l */
    public FirebaseRemoteConfigValue m86562l(String str) {
        String strM86554k = m86554k(this.f91959c, str);
        if (strM86554k != null) {
            m86550c(str, m86551f(this.f91959c));
            return new FirebaseRemoteConfigValueImpl(strM86554k, 2);
        }
        String strM86554k2 = m86554k(this.f91960d, str);
        if (strM86554k2 != null) {
            return new FirebaseRemoteConfigValueImpl(strM86554k2, 1);
        }
        m86556n(str, "FirebaseRemoteConfigValue");
        return new FirebaseRemoteConfigValueImpl("", 0);
    }
}
