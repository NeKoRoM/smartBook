package com.json.sdk.controller;

import com.json.C13581i8;
import com.json.C13582i9;
import com.json.C13617j8;
import com.json.C13636jr;
import com.json.C13659kd;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.SDKUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class FeaturesManager {

    /* JADX INFO: renamed from: c */
    private static volatile FeaturesManager f103011c = null;

    /* JADX INFO: renamed from: d */
    private static final String f103012d = "debugMode";

    /* JADX INFO: renamed from: a */
    private Map<String, ?> f103013a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<String> f103014b = new C14024a();

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.FeaturesManager$a */
    /* JADX INFO: loaded from: classes3.dex */
    class C14024a extends ArrayList<String> {
        C14024a() {
            add(C14170v8.d.f104048f);
            add(C14170v8.d.f104047e);
            add(C14170v8.d.f104049g);
            add(C14170v8.d.f104050h);
            add(C14170v8.d.f104051i);
            add(C14170v8.d.f104052j);
            add(C14170v8.d.f104053k);
            add(C14170v8.d.f104054l);
            add(C14170v8.d.f104055m);
        }
    }

    private FeaturesManager() {
        if (f103011c != null) {
            throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
        }
        this.f103013a = new HashMap();
    }

    public static FeaturesManager getInstance() {
        if (f103011c == null) {
            synchronized (FeaturesManager.class) {
                try {
                    if (f103011c == null) {
                        f103011c = new FeaturesManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f103011c;
    }

    /* JADX INFO: renamed from: a */
    ArrayList<String> m97865a() {
        return new ArrayList<>(this.f103014b);
    }

    public JSONObject getDataManagerConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return networkConfiguration.has(C14170v8.a.f103988c) ? networkConfiguration.optJSONObject(C14170v8.a.f103988c) : new JSONObject();
    }

    public int getDebugMode() {
        Integer num = 0;
        try {
            if (this.f103013a.containsKey("debugMode")) {
                num = (Integer) this.f103013a.get("debugMode");
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public C13581i8 getFeatureFlagCatchUrlError() {
        return new C13581i8(SDKUtils.getNetworkConfiguration().optJSONObject(C13581i8.a.FLAG_NAME));
    }

    public C13617j8 getFeatureFlagClickCheck() {
        return new C13617j8(SDKUtils.getNetworkConfiguration());
    }

    public C13659kd getFeatureFlagHealthCheck() {
        return new C13659kd(SDKUtils.getNetworkConfiguration().optJSONObject(C14170v8.a.f104002q));
    }

    public int getInitRecoverTrials() {
        JSONObject jSONObjectOptJSONObject = SDKUtils.getNetworkConfiguration().optJSONObject(C14170v8.a.f103990e);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optInt(C14170v8.a.f103989d, 0);
        }
        return 0;
    }

    public C13636jr getSessionHistoryConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return new C13636jr(networkConfiguration.has(C14170v8.a.f104003r) ? networkConfiguration.optJSONObject(C14170v8.a.f104003r) : new JSONObject());
    }

    public void updateDebugConfigurations(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f103013a = map;
    }
}
