package com.apm.insight.runtime;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.ICommonParams;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3986u;
import com.json.C14107tj;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.apm.insight.runtime.d */
/* JADX INFO: loaded from: classes13.dex */
public class C4014d {

    /* JADX INFO: renamed from: a */
    private Context f52374a;

    /* JADX INFO: renamed from: b */
    private ICommonParams f52375b;

    /* JADX INFO: renamed from: c */
    private ICommonParams f52376c;

    public C4014d(@NonNull Context context, @NonNull ICommonParams iCommonParams) {
        this(context, iCommonParams, null);
    }

    public C4014d(@NonNull Context context, @NonNull ICommonParams iCommonParams, C4014d c4014d) {
        this.f52374a = context;
        this.f52375b = iCommonParams;
        this.f52376c = c4014d == null ? null : c4014d.f52375b;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m45315a(Map<String, Object> map, String str) {
        Object obj;
        if (map == null || (obj = map.get(str)) == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45316a(Map<String, Object> map) {
        return map == null || map.isEmpty() || !((map.containsKey("app_version") || map.containsKey("version_name")) && map.containsKey("version_code") && map.containsKey("update_version_code"));
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m45317a() {
        Map<String, Object> mapM45318b = m45318b();
        if (m45315a(mapM45318b, C14107tj.SESSION_HISTORY_KEY_AD_ID) == null) {
            mapM45318b.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, 4444);
        }
        return mapM45318b;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public Map<String, Object> m45318b() {
        Map<String, Object> map;
        Throwable th;
        Map<String, Object> map2;
        try {
            ICommonParams iCommonParams = this.f52376c;
            map2 = iCommonParams != null ? iCommonParams.getCommonParams() : new HashMap<>();
            try {
                map2.putAll(this.f52375b.getCommonParams());
                th = null;
            } catch (Throwable th2) {
                map = map2;
                th = th2;
                Map<String, Object> map3 = map;
                th = th;
                map2 = map3;
            }
        } catch (Throwable th3) {
            th = th3;
            map = null;
        }
        if (map2 == null) {
            map2 = new HashMap<>(4);
            if (th != null) {
                try {
                    map2.put("err_info", C3986u.m45074a(th));
                } catch (Throwable unused) {
                }
            }
        }
        if (m45316a(map2)) {
            try {
                PackageInfo packageInfo = this.f52374a.getPackageManager().getPackageInfo(this.f52374a.getPackageName(), 128);
                map2.put("version_name", packageInfo.versionName);
                map2.put("version_code", Integer.valueOf(packageInfo.versionCode));
                if (map2.get("update_version_code") == null) {
                    Bundle bundle = packageInfo.applicationInfo.metaData;
                    Object obj = bundle != null ? bundle.get("UPDATE_VERSION_CODE") : null;
                    if (obj == null) {
                        obj = map2.get("version_code");
                    }
                    map2.put("update_version_code", obj);
                }
            } catch (Throwable unused2) {
                map2.put("version_name", C3966a.m44903d(this.f52374a));
                map2.put("version_code", Integer.valueOf(C3966a.m44904e(this.f52374a)));
                if (map2.get("update_version_code") == null) {
                    map2.put("update_version_code", map2.get("version_code"));
                }
            }
        } else {
            try {
                String str = this.f52374a.getPackageManager().getPackageInfo(this.f52374a.getPackageName(), 128).versionName;
                String str2 = (String) Class.forName(this.f52374a.getPackageName() + ".BuildConfig").getDeclaredField("VERSION_NAME").get(null);
                if (str != null && !str.equals(str2)) {
                    map2.put("manifest_version", str);
                }
            } catch (Throwable unused3) {
            }
        }
        return map2;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public ICommonParams m45319c() {
        return this.f52375b;
    }

    /* JADX INFO: renamed from: d */
    public String m45320d() {
        try {
            return this.f52375b.getDeviceId();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public String m45321e() {
        try {
            return String.valueOf(this.f52375b.getCommonParams().get(C14107tj.SESSION_HISTORY_KEY_AD_ID));
        } catch (Throwable unused) {
            return "4444";
        }
    }

    /* JADX INFO: renamed from: f */
    public long m45322f() {
        try {
            return this.f52375b.getUserId();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
