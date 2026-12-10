package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.o6 */
/* JADX INFO: loaded from: classes13.dex */
public class C4785o6 {

    /* JADX INFO: renamed from: a */
    private final String f57088a;

    /* JADX INFO: renamed from: b */
    private final String f57089b;

    /* JADX INFO: renamed from: c */
    private final boolean f57090c;

    C4785o6(JSONObject jSONObject, C5018j c5018j) {
        this.f57088a = JsonUtils.getString(jSONObject, "name", "");
        this.f57089b = JsonUtils.getString(jSONObject, "description", "");
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        if (list != null) {
            this.f57090c = AbstractC5325yp.m54241a(list);
        } else {
            this.f57090c = AbstractC5325yp.m54238a(JsonUtils.getString(jSONObject, "existence_class", ""));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50373a(String str, String str2, String str3) {
        if (str == null) {
            return true;
        }
        if (str2 == null || AbstractC5325yp.m54196a(str2, str) != 1) {
            return str3 == null || AbstractC5325yp.m54196a(str3, str) != -1;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public String m50374a() {
        return this.f57089b;
    }

    /* JADX INFO: renamed from: b */
    public String m50375b() {
        return this.f57088a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m50376c() {
        return this.f57090c;
    }
}
