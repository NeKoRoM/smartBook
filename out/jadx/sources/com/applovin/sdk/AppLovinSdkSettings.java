package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4424h4;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5021k;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinSdkSettings {

    /* JADX INFO: renamed from: a */
    private boolean f61076a;

    /* JADX INFO: renamed from: b */
    private boolean f61077b;

    /* JADX INFO: renamed from: f */
    private String f61081f;

    /* JADX INFO: renamed from: g */
    private String f61082g;

    /* JADX INFO: renamed from: k */
    private final AppLovinTermsAndPrivacyPolicyFlowSettings f61086k;

    /* JADX INFO: renamed from: l */
    private C5018j f61087l;

    /* JADX INFO: renamed from: m */
    private String f61088m;

    /* JADX INFO: renamed from: e */
    private boolean f61080e = true;
    private final Map<String, Object> localSettings = new HashMap();

    /* JADX INFO: renamed from: h */
    private List f61083h = Collections.emptyList();

    /* JADX INFO: renamed from: i */
    private List f61084i = Collections.emptyList();

    /* JADX INFO: renamed from: j */
    private final Map f61085j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: c */
    private boolean f61078c = true;

    /* JADX INFO: renamed from: d */
    private boolean f61079d = true;

    public AppLovinSdkSettings(Context context) {
        this.f61088m = "";
        if (context == null) {
            C5030n.m52223h("AppLovinSdkSettings", "context cannot be null. Please provide a valid context.");
        }
        Context contextM54266d = AbstractC5325yp.m54266d(context);
        this.f61076a = AbstractC5325yp.m54286k(contextM54266d);
        this.f61086k = C4424h4.m48412a(contextM54266d);
        this.f61088m = contextM54266d.getPackageName();
        m54602a(contextM54266d);
    }

    /* JADX INFO: renamed from: a */
    private void m54602a(Context context) {
        int identifier = context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName());
        if (identifier == 0) {
            return;
        }
        String strM54204a = AbstractC5325yp.m54204a(identifier, context, (C5018j) null);
        this.f61085j.putAll(JsonUtils.tryToStringMap(StringUtils.isValidString(strM54204a) ? JsonUtils.jsonObjectFromJsonString(strM54204a, new JSONObject()) : new JSONObject()));
    }

    public void attachAppLovinSdk(C5018j c5018j) {
        this.f61087l = c5018j;
        if (StringUtils.isValidString(this.f61081f)) {
            c5018j.m52070k0().m53591a(Arrays.asList(this.f61081f.split(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA)));
            this.f61081f = null;
        }
        if (this.f61082g != null) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("AppLovinSdkSettings", "Setting user id: " + this.f61082g);
            }
            c5018j.m52076o0().m53603a(this.f61082g);
            this.f61082g = null;
        }
    }

    public Map<String, String> getExtraParameters() {
        Map<String, String> map;
        synchronized (this.f61085j) {
            map = CollectionUtils.map(this.f61085j);
        }
        return map;
    }

    @Deprecated
    public List<String> getInitializationAdUnitIds() {
        return this.f61084i;
    }

    public AppLovinTermsAndPrivacyPolicyFlowSettings getTermsAndPrivacyPolicyFlowSettings() {
        return this.f61086k;
    }

    @Deprecated
    public List<String> getTestDeviceAdvertisingIds() {
        return this.f61083h;
    }

    @Nullable
    public String getUserIdentifier() {
        C5018j c5018j = this.f61087l;
        return c5018j == null ? this.f61082g : c5018j.m52076o0().m53605c();
    }

    public boolean isCreativeDebuggerEnabled() {
        return this.f61078c;
    }

    @Deprecated
    public boolean isExceptionHandlerEnabled() {
        return this.f61079d;
    }

    public boolean isMuted() {
        return this.f61077b;
    }

    public boolean isVerboseLoggingEnabled() {
        return this.f61076a;
    }

    public void setCreativeDebuggerEnabled(boolean z2) {
        C5030n.m52221e("AppLovinSdkSettings", "setCreativeDebuggerEnabled(creativeDebuggerEnabled=" + z2 + ")");
        if (this.f61078c == z2) {
            return;
        }
        this.f61078c = z2;
        C5018j c5018j = this.f61087l;
        if (c5018j == null) {
            return;
        }
        if (z2) {
            c5018j.m52089v().m53707l();
        } else {
            c5018j.m52089v().m53706k();
        }
    }

    @Deprecated
    public void setExceptionHandlerEnabled(boolean z2) {
        C5030n.m52221e("AppLovinSdkSettings", "setExceptionHandlerEnabled(exceptionHandlerEnabled=" + z2 + ")");
        this.f61079d = z2;
    }

    public void setExtraParameter(String str, @Nullable String str2) {
        C5030n.m52221e("AppLovinSdkSettings", "setExtraParameter(key=" + str + ", value=" + str2 + ")");
        if (TextUtils.isEmpty(str)) {
            C5030n.m52223h("AppLovinSdkSettings", "Failed to set extra parameter for null or empty key: " + str);
            return;
        }
        String strTrim = str2 != null ? str2.trim() : null;
        if ("test_mode_network".equalsIgnoreCase(str)) {
            if (this.f61087l == null) {
                this.f61081f = strTrim;
            } else if (StringUtils.isValidString(strTrim)) {
                this.f61087l.m52070k0().m53591a(Arrays.asList(strTrim.split(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA)));
            } else {
                this.f61087l.m52070k0().m53590a((String) null);
            }
        } else if ("fan".equals(str) || "esc".equals(str)) {
            if (!this.f61088m.startsWith("com.unity.")) {
                return;
            }
        } else if ("disable_all_logs".equals(str)) {
            C5030n.m52215a(Boolean.parseBoolean(strTrim));
        } else if ("package_name_override".equals(str)) {
            C5021k.m52116b(strTrim);
        }
        this.f61085j.put(str, strTrim);
    }

    @Deprecated
    public void setInitializationAdUnitIds(List<String> list) {
        C5030n.m52221e("AppLovinSdkSettings", "setInitializationAdUnitIds(initializationAdUnitIds=" + list + ")");
        if (list == null) {
            this.f61084i = Collections.emptyList();
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (StringUtils.isValidString(str) && str.length() > 0) {
                if (str.length() == 16) {
                    arrayList.add(str);
                } else {
                    C5030n.m52223h("AppLovinSdkSettings", "Unable to set initialization ad unit id (" + str + ") - please make sure it is in the format of XXXXXXXXXXXXXXXX");
                }
            }
        }
        this.f61084i = arrayList;
    }

    public void setMuted(boolean z2) {
        C5030n.m52221e("AppLovinSdkSettings", "setMuted(muted=" + z2 + ")");
        this.f61077b = z2;
    }

    public void setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(boolean z2) {
        C5030n.m52221e("AppLovinSdkSettings", "setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(shouldFailAdDisplayIfDontKeepActivitiesIsEnabled=" + z2 + ")");
        this.f61080e = z2;
    }

    @Deprecated
    public void setTestDeviceAdvertisingIds(List<String> list) {
        C5030n.m52221e("AppLovinSdkSettings", "setTestDeviceAdvertisingIds(testDeviceAdvertisingIds=" + list + ")");
        if (list == null) {
            this.f61083h = Collections.emptyList();
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (str == null || str.length() != 36) {
                C5030n.m52223h("AppLovinSdkSettings", "Unable to set test device advertising id (" + str + ") - please make sure it is in the format of xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx");
            } else {
                arrayList.add(str);
            }
        }
        this.f61083h = arrayList;
    }

    public void setUserIdentifier(String str) {
        C5030n.m52221e("AppLovinSdkSettings", "setUserIdentifier(userIdentifier=" + str + ")");
        if (StringUtils.isValidString(str) && str.length() > AbstractC5325yp.m54244b(8)) {
            C5030n.m52223h("AppLovinSdk", "Provided user id longer than supported (" + str.length() + " bytes, " + AbstractC5325yp.m54244b(8) + " maximum)");
        }
        C5018j c5018j = this.f61087l;
        if (c5018j == null) {
            this.f61082g = str;
            return;
        }
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            this.f61087l.m52003I().m52227a("AppLovinSdkSettings", "Setting user id: " + str);
        }
        this.f61087l.m52076o0().m53603a(str);
    }

    public void setVerboseLogging(boolean z2) {
        C5030n.m52221e("AppLovinSdkSettings", "setVerboseLogging(isVerboseLoggingEnabled=" + z2 + ")");
        if (!AbstractC5325yp.m54285k()) {
            this.f61076a = z2;
            return;
        }
        C5030n.m52223h("AppLovinSdkSettings", "Ignoring setting of verbose logging - it is configured from Android manifest already.");
        if (AbstractC5325yp.m54286k(null) != z2) {
            C5030n.m52223h("AppLovinSdkSettings", "Attempted to programmatically set verbose logging flag to value different from value configured in Android Manifest.");
        }
    }

    public boolean shouldFailAdDisplayIfDontKeepActivitiesIsEnabled() {
        return this.f61080e;
    }

    @NonNull
    public String toString() {
        return "AppLovinSdkSettings{isVerboseLoggingEnabled=" + this.f61076a + ", muted=" + this.f61077b + ", testDeviceAdvertisingIds=" + this.f61083h.toString() + ", initializationAdUnitIds=" + this.f61084i.toString() + ", creativeDebuggerEnabled=" + this.f61078c + ", exceptionHandlerEnabled=" + this.f61079d + '}';
    }
}
