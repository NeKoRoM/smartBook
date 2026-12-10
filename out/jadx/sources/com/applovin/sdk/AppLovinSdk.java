package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC5351ze;
import com.applovin.impl.C5115t0;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxSegmentCollection;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public final class AppLovinSdk {
    private static final String TAG = "AppLovinSdk";
    private static AppLovinSdk instance;
    private final C5018j coreSdk;
    public static final String VERSION = getVersion();
    public static final int VERSION_CODE = getVersionCode();
    private static final Object instanceLock = new Object();
    private static final Map<String, AppLovinSdk> sdkInstances = new HashMap(1);
    private static final Object sdkInstancesLock = new Object();

    /* JADX INFO: loaded from: classes12.dex */
    public interface SdkInitializationListener {
        void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration);
    }

    /* JADX INFO: renamed from: com.applovin.sdk.AppLovinSdk$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static class C5386a extends AppLovinSdkSettings {
        C5386a(Context context) {
            super(context);
        }
    }

    private AppLovinSdk(C5018j c5018j) {
        this.coreSdk = c5018j;
    }

    public static AppLovinSdk getInstance(Context context) {
        AppLovinSdk appLovinSdk;
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (C5115t0.m52541a(context).m52543a("applovin.sdk.key", (String) null) != null) {
            return getInstance(new C5386a(context), context);
        }
        synchronized (instanceLock) {
            try {
                if (instance == null) {
                    C5018j c5018j = new C5018j(context);
                    AppLovinSdk appLovinSdk2 = new AppLovinSdk(c5018j);
                    c5018j.m52035a(appLovinSdk2);
                    instance = appLovinSdk2;
                }
                appLovinSdk = instance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return appLovinSdk;
    }

    @Deprecated
    public static AppLovinSdk getInstance(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        if (context != null) {
            return getInstance(C5115t0.m52541a(context).m52543a("applovin.sdk.key", ""), appLovinSdkSettings, context);
        }
        throw new IllegalArgumentException("No context specified");
    }

    @Deprecated
    public static AppLovinSdk getInstance(String str, AppLovinSdkSettings appLovinSdkSettings, Context context) {
        AppLovinSdk appLovinSdk;
        if (appLovinSdkSettings == null) {
            throw new IllegalArgumentException("No userSettings specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        synchronized (instanceLock) {
            try {
                AppLovinSdk appLovinSdk2 = instance;
                if (appLovinSdk2 != null && str.equals(appLovinSdk2.getSdkKey())) {
                    return instance;
                }
                synchronized (sdkInstancesLock) {
                    try {
                        Map<String, AppLovinSdk> map = sdkInstances;
                        if (map.containsKey(str)) {
                            appLovinSdk = map.get(str);
                        } else {
                            if (!TextUtils.isEmpty(str)) {
                                String str2 = File.separator;
                                if (str.contains(str2)) {
                                    C5030n.m52223h(TAG, "\n**************************************************\nINVALID SDK KEY: " + str + "\n**************************************************\n");
                                    if (!map.isEmpty()) {
                                        return map.values().iterator().next();
                                    }
                                    str = str.replace(str2, "");
                                }
                            }
                            C5018j c5018j = new C5018j(context);
                            c5018j.m52037a(str, appLovinSdkSettings);
                            AppLovinSdk appLovinSdk3 = new AppLovinSdk(c5018j);
                            c5018j.m52035a(appLovinSdk3);
                            appLovinSdkSettings.attachAppLovinSdk(c5018j);
                            map.put(str, appLovinSdk3);
                            appLovinSdk = appLovinSdk3;
                        }
                        return appLovinSdk;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static Collection<AppLovinSdk> getInstances() {
        Collection<AppLovinSdk> collectionValues;
        AppLovinSdk appLovinSdk = instance;
        if (appLovinSdk != null) {
            return Arrays.asList(appLovinSdk);
        }
        synchronized (sdkInstancesLock) {
            collectionValues = sdkInstances.values();
        }
        return collectionValues;
    }

    private static String getVersion() {
        return "13.0.1";
    }

    private static int getVersionCode() {
        return 13000199;
    }

    @Deprecated
    public static void initializeSdk(Context context) {
        initializeSdk(context, null);
    }

    @Deprecated
    public static void initializeSdk(Context context, SdkInitializationListener sdkInitializationListener) {
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        AppLovinSdk appLovinSdk = getInstance(context);
        if (appLovinSdk != null) {
            appLovinSdk.initializeSdk(sdkInitializationListener);
        } else {
            C5030n.m52223h(TAG, "Unable to initialize AppLovin SDK: SDK object not created");
        }
    }

    private void reinitialize(Boolean bool, Boolean bool2) {
        if (this.coreSdk.m52093x0().get() || this.coreSdk.m52088u0()) {
            this.coreSdk.m52010O0();
        }
        this.coreSdk.m52007L0();
        if (bool != null) {
            this.coreSdk.m52003I();
            if (C5030n.m52216a()) {
                this.coreSdk.m52003I().m52231d(TAG, "Toggled 'huc' to " + bool);
            }
            getEventService().trackEvent("huc", CollectionUtils.map("value", bool.toString()));
        }
        if (bool2 != null) {
            this.coreSdk.m52003I();
            if (C5030n.m52216a()) {
                this.coreSdk.m52003I().m52231d(TAG, "Toggled 'dns' to " + bool2);
            }
            getEventService().trackEvent("dns", CollectionUtils.map("value", bool2.toString()));
        }
    }

    static void reinitializeAll(Boolean bool, Boolean bool2) {
        synchronized (sdkInstancesLock) {
            try {
                Iterator<AppLovinSdk> it = getInstances().iterator();
                while (it.hasNext()) {
                    it.next().reinitialize(bool, bool2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C5018j m54599a() {
        return this.coreSdk;
    }

    public AppLovinAdService getAdService() {
        return this.coreSdk.m52067j();
    }

    public List<MaxMediatedNetworkInfo> getAvailableMediatedNetworks() {
        JSONArray jSONArrayM54461a = AbstractC5351ze.m54461a(this.coreSdk);
        ArrayList arrayList = new ArrayList(jSONArrayM54461a.length());
        for (int i3 = 0; i3 < jSONArrayM54461a.length(); i3++) {
            arrayList.add(new MaxMediatedNetworkInfoImpl(JsonUtils.getJSONObject(jSONArrayM54461a, i3, (JSONObject) null)));
        }
        return arrayList;
    }

    public AppLovinCmpService getCmpService() {
        return this.coreSdk.m52077p();
    }

    public AppLovinSdkConfiguration getConfiguration() {
        return this.coreSdk.m52083s();
    }

    public AppLovinEventService getEventService() {
        return this.coreSdk.m52096z();
    }

    public String getMediationProvider() {
        return this.coreSdk.m52009N();
    }

    @Deprecated
    public AppLovinPostbackService getPostbackService() {
        return this.coreSdk.m52024X();
    }

    public String getSdkKey() {
        return this.coreSdk.m52043a0();
    }

    public MaxSegmentCollection getSegmentCollection() {
        return this.coreSdk.m52048b0();
    }

    public AppLovinSdkSettings getSettings() {
        return this.coreSdk.m52058f0();
    }

    @Deprecated
    public String getUserIdentifier() {
        return this.coreSdk.m52074n0();
    }

    public void initialize(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration, @Nullable SdkInitializationListener sdkInitializationListener) {
        this.coreSdk.m52036a(appLovinSdkInitializationConfiguration, sdkInitializationListener);
    }

    @Deprecated
    public void initializeSdk() {
    }

    @Deprecated
    public void initializeSdk(SdkInitializationListener sdkInitializationListener) {
        this.coreSdk.m52034a(sdkInitializationListener);
    }

    public boolean isInitialized() {
        return this.coreSdk.m52084s0();
    }

    @Deprecated
    public void setMediationProvider(String str) {
        this.coreSdk.m52057f(str);
    }

    @Deprecated
    public void setPluginVersion(String str) {
        this.coreSdk.m52060g(str);
    }

    @Deprecated
    public void setUserIdentifier(String str) {
        this.coreSdk.m52063h(str);
    }

    public void showCreativeDebugger() {
        this.coreSdk.m52017S0();
    }

    public void showMediationDebugger() {
        this.coreSdk.m52019T0();
    }

    public void showMediationDebugger(@Nullable Map<String, List<?>> map) {
        this.coreSdk.m52039a(map);
    }

    public String toString() {
        return "AppLovinSdk{sdkKey='" + getSdkKey() + "', isInitialized=" + isInitialized() + ", isFirstSession=" + this.coreSdk.m52086t0() + '}';
    }
}
