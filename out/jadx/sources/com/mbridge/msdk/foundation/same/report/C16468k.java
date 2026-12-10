package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C16468k {

    /* JADX INFO: renamed from: a */
    private final Map<String, String> f123441a;

    /* JADX INFO: renamed from: b */
    private final String f123442b;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.k$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final Map<String, String> f123443a = new HashMap();

        /* JADX INFO: renamed from: b */
        private final String f123444b;

        public a(String str) {
            this.f123444b = str;
        }

        /* JADX INFO: renamed from: a */
        public final C16468k m112841a() {
            return new C16468k(this);
        }
    }

    private C16468k(a aVar) {
        this.f123442b = aVar.f123444b;
        this.f123441a = aVar.f123443a;
    }

    /* JADX INFO: renamed from: a */
    private void m112836a(Map<String, String> map, JSONObject jSONObject) {
        if (map == null || map.isEmpty() || jSONObject == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                jSONObject.put(str, m112837b(map.get(str)));
            }
        } catch (Exception e3) {
            C16489af.m112967b("SameCommonReporter", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    private String m112837b(String str) {
        try {
            return URLEncoder.encode(str, C13832nb.f102272N);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112838a(String str) {
        if (TextUtils.isEmpty(this.f123442b)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, this.f123442b);
            m112836a(this.f123441a, jSONObject);
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b("SameCommonReporter", th.getMessage());
        }
    }
}
