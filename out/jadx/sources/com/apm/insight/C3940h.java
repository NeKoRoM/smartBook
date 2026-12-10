package com.apm.insight;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.entity.C3927b;
import com.apm.insight.p032j.C3949b;
import com.apm.insight.p033k.C3963k;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.runtime.C4014d;
import com.json.C12918ad;
import com.json.C14107tj;
import com.json.C14170v8;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.h */
/* JADX INFO: loaded from: classes6.dex */
public class C3940h {

    /* JADX INFO: renamed from: b */
    protected static MonitorCrash f52097b;

    /* JADX INFO: renamed from: c */
    protected static volatile ConcurrentHashMap<String, C3940h> f52098c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    protected MonitorCrash f52099a;

    private C3940h(MonitorCrash monitorCrash) {
        this.f52099a = monitorCrash;
        C3927b.m44622a(this);
        C3949b.m44780d();
        C3963k.m44885e();
    }

    /* JADX INFO: renamed from: a */
    static C3940h m44699a(String str) {
        return f52098c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public static Object m44700a() {
        return f52097b;
    }

    /* JADX INFO: renamed from: a */
    static void m44702a(Context context, final MonitorCrash monitorCrash) {
        f52097b = monitorCrash;
        C3940h c3940h = new C3940h(monitorCrash);
        final C4014d c4014dM44736a = C3944i.m44736a();
        Npth.init(context, new ICommonParams() { // from class: com.apm.insight.h.1
            @Override // com.apm.insight.ICommonParams
            public Map<String, Object> getCommonParams() {
                return C3976k.m44979b(C3940h.this.m44706e());
            }

            @Override // com.apm.insight.ICommonParams
            public String getDeviceId() {
                return TextUtils.isEmpty(monitorCrash.mConfig.mDeviceId) ? c4014dM44736a.m45320d() : monitorCrash.mConfig.mDeviceId;
            }

            @Override // com.apm.insight.ICommonParams
            public List<String> getPatchInfo() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public Map<String, Integer> getPluginInfo() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public String getSessionId() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public long getUserId() {
                return 0L;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    static void m44703a(MonitorCrash monitorCrash) {
        C3940h c3940h = new C3940h(monitorCrash);
        if (monitorCrash == null || monitorCrash.mConfig == null) {
            return;
        }
        f52098c.put(monitorCrash.mConfig.mAid, c3940h);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private JSONObject m44704b(CrashType crashType) {
        Map<? extends String, ? extends String> userData;
        AttachUserData attachUserData = this.f52099a.mCustomData;
        if (attachUserData == null || (userData = attachUserData.getUserData(crashType)) == null) {
            return null;
        }
        return new JSONObject(userData);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    private JSONObject m44705c(CrashType crashType) {
        return new JSONObject(this.f52099a.mTagMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* JADX INFO: renamed from: e */
    public JSONObject m44706e() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f52099a.mConfig.mPackageName == null) {
                Context contextM44756g = C3944i.m44756g();
                PackageInfo packageInfo = contextM44756g.getPackageManager().getPackageInfo(contextM44756g.getPackageName(), 128);
                if (packageInfo != null) {
                    MonitorCrash.Config config = this.f52099a.mConfig;
                    if (config.mVersionInt == -1) {
                        config.mVersionInt = packageInfo.versionCode;
                    }
                    if (config.mVersionStr == null) {
                        config.mVersionStr = packageInfo.versionName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(this.f52099a.mConfig.mDeviceId) || "0".equals(this.f52099a.mConfig.mDeviceId)) {
            this.f52099a.mConfig.mDeviceId = C3944i.m44749c().m45455a();
        }
        try {
            jSONObject.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, String.valueOf(this.f52099a.mConfig.mAid));
            jSONObject.put("update_version_code", this.f52099a.mConfig.mVersionInt);
            jSONObject.put("version_code", this.f52099a.mConfig.mVersionInt);
            jSONObject.put("app_version", this.f52099a.mConfig.mVersionStr);
            jSONObject.put("channel", this.f52099a.mConfig.mChannel);
            jSONObject.put("package", C3976k.m44973a(this.f52099a.mConfig.mPackageName));
            jSONObject.put("device_id", this.f52099a.mConfig.mDeviceId);
            jSONObject.put("user_id", this.f52099a.mConfig.mUID);
            jSONObject.put("ssid", this.f52099a.mConfig.mSSID);
            jSONObject.put(C12918ad.f95495y, C14170v8.f103965d);
            jSONObject.put("so_list", C3976k.m44973a(this.f52099a.mConfig.mSoList));
            jSONObject.put("thread_list", C3976k.m44973a(this.f52099a.mConfig.mThreadList));
            jSONObject.put("single_upload", m44716d() ? 1 : 0);
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public JSONArray m44707a(StackTraceElement[] stackTraceElementArr, Throwable th) {
        return m44708a(stackTraceElementArr, th, null);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public JSONArray m44708a(StackTraceElement[] stackTraceElementArr, Throwable th, String str) {
        String[] strArr = this.f52099a.mConfig.mPackageName;
        if (strArr == null) {
            return new JSONArray().put(new C3986u.a(0, stackTraceElementArr.length).m45097a());
        }
        if (th == null || stackTraceElementArr == null) {
            return null;
        }
        JSONArray jSONArrayM45079a = C3986u.m45079a(stackTraceElementArr, strArr);
        if (str != null && this.f52099a.mConfig.mThreadList != null && C3976k.m44975a(jSONArrayM45079a)) {
            for (String str2 : this.f52099a.mConfig.mThreadList) {
                if (TextUtils.equals(str2, str)) {
                    jSONArrayM45079a.put(new C3986u.a(0, stackTraceElementArr.length).m45097a());
                }
            }
        }
        return jSONArrayM45079a;
    }

    /* JADX INFO: renamed from: a */
    public JSONArray m44709a(String[] strArr) {
        return this.f52099a.config().mPackageName == null ? new JSONArray().put(new C3986u.a(0, strArr.length).m45097a()) : C3986u.m45080a(strArr, this.f52099a.mConfig.mPackageName);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m44710a(CrashType crashType) {
        return m44711a(crashType, (JSONArray) null);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m44711a(CrashType crashType, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", m44706e());
            if (crashType != null) {
                jSONObject.put("custom", m44704b(crashType));
                jSONObject.put("filters", m44705c(crashType));
            }
            jSONObject.put("line_num", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44712a(Object obj) {
        return this.f52099a == obj;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44713a(String str, String str2) {
        if (this.f52099a.config().mPackageName == null) {
            return true;
        }
        return C3927b.m44624a(str, C3976k.m44973a(this.f52099a.mConfig.mSoList), str2, C3976k.m44973a(this.f52099a.mConfig.mThreadList));
    }

    /* JADX INFO: renamed from: b */
    public String m44714b() {
        return this.f52099a.mConfig.mAid;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m44715c() {
        return m44706e();
    }

    /* JADX INFO: renamed from: d */
    public boolean m44716d() {
        return false;
    }
}
