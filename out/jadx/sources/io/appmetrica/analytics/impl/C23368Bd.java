package io.appmetrica.analytics.impl;

import com.json.C14207w8;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Bd */
/* JADX INFO: loaded from: classes3.dex */
public final class C23368Bd {

    /* JADX INFO: renamed from: a */
    public final HashMap f162994a;

    public C23368Bd() {
        HashMap map = new HashMap();
        this.f162994a = map;
        map.put("google_aid", "g");
        map.put("huawei_oaid", "h");
        map.put("sim_info", "si");
        map.put("features_collecting", "fc");
        map.put("permissions_collecting", "pc");
        map.put("retry_policy", "rp");
        map.put("cache_control", "cc");
        map.put("auto_inapp_collecting", "aic");
        map.put(C14207w8.f104428c, "at");
        map.put("startup_update", "su");
        map.put("ssl_pinning", "sp");
        map.put("external_attribution", "exta");
    }

    /* JADX INFO: renamed from: a */
    public final String m143983a(String str) {
        return this.f162994a.containsKey(str) ? (String) this.f162994a.get(str) : str;
    }
}
