package com.mbridge.msdk.foundation.same.report.p270d;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.d.e */
/* JADX INFO: loaded from: classes13.dex */
public final class C16458e {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f123407a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m112756a() {
        return this.f123407a;
    }

    /* JADX INFO: renamed from: a */
    public final void m112757a(C16458e c16458e) {
        Map<String, String> map;
        Map<String, String> map2;
        if (c16458e == null || (map = c16458e.f123407a) == null || (map2 = this.f123407a) == null) {
            return;
        }
        map2.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public final void m112758a(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            if (!(obj instanceof String)) {
                this.f123407a.put(str, obj + "");
            } else if (!TextUtils.isEmpty((String) obj)) {
                this.f123407a.put(str, (String) obj);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112759a(Map map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.f123407a.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m112760a(String str) {
        return this.f123407a.containsKey(str);
    }

    /* JADX INFO: renamed from: b */
    public final Object m112761b(String str) {
        return this.f123407a.get(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m112762c(String str) {
        if (this.f123407a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f123407a.remove(str);
    }
}
