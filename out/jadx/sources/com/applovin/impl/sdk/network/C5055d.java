package com.applovin.impl.sdk.network;

import com.applovin.impl.AbstractC5207vi;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.network.d */
/* JADX INFO: loaded from: classes7.dex */
public class C5055d {

    /* JADX INFO: renamed from: a */
    private String f58523a;

    /* JADX INFO: renamed from: b */
    private String f58524b;

    /* JADX INFO: renamed from: c */
    private String f58525c;

    /* JADX INFO: renamed from: d */
    private String f58526d;

    /* JADX INFO: renamed from: e */
    private Map f58527e;

    /* JADX INFO: renamed from: f */
    private Map f58528f;

    /* JADX INFO: renamed from: g */
    private Map f58529g;

    /* JADX INFO: renamed from: h */
    private AbstractC5207vi.a f58530h;

    /* JADX INFO: renamed from: i */
    private boolean f58531i;

    /* JADX INFO: renamed from: j */
    private boolean f58532j;

    /* JADX INFO: renamed from: k */
    private boolean f58533k;

    /* JADX INFO: renamed from: l */
    private boolean f58534l;

    /* JADX INFO: renamed from: m */
    private String f58535m;

    /* JADX INFO: renamed from: n */
    private int f58536n;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.d$b */
    /* JADX INFO: loaded from: classes.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        private String f58537a;

        /* JADX INFO: renamed from: b */
        private String f58538b;

        /* JADX INFO: renamed from: c */
        private String f58539c;

        /* JADX INFO: renamed from: d */
        private String f58540d;

        /* JADX INFO: renamed from: e */
        private Map f58541e;

        /* JADX INFO: renamed from: f */
        private Map f58542f;

        /* JADX INFO: renamed from: g */
        private Map f58543g;

        /* JADX INFO: renamed from: h */
        private AbstractC5207vi.a f58544h;

        /* JADX INFO: renamed from: i */
        private boolean f58545i;

        /* JADX INFO: renamed from: j */
        private boolean f58546j;

        /* JADX INFO: renamed from: k */
        private boolean f58547k;

        /* JADX INFO: renamed from: l */
        private boolean f58548l;

        /* JADX INFO: renamed from: a */
        public b m52354a(AbstractC5207vi.a aVar) {
            this.f58544h = aVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m52355a(String str) {
            this.f58540d = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m52356a(Map map) {
            this.f58542f = map;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m52357a(boolean z2) {
            this.f58545i = z2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C5055d m52358a() {
            return new C5055d(this);
        }

        /* JADX INFO: renamed from: b */
        public b m52359b(String str) {
            this.f58537a = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m52360b(Map map) {
            this.f58541e = map;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m52361b(boolean z2) {
            this.f58548l = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m52362c(String str) {
            this.f58538b = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m52363c(Map map) {
            this.f58543g = map;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m52364c(boolean z2) {
            this.f58546j = z2;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m52365d(String str) {
            this.f58539c = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m52366d(boolean z2) {
            this.f58547k = z2;
            return this;
        }
    }

    private C5055d(b bVar) {
        this.f58523a = UUID.randomUUID().toString();
        this.f58524b = bVar.f58538b;
        this.f58525c = bVar.f58539c;
        this.f58526d = bVar.f58540d;
        this.f58527e = bVar.f58541e;
        this.f58528f = bVar.f58542f;
        this.f58529g = bVar.f58543g;
        this.f58530h = bVar.f58544h;
        this.f58531i = bVar.f58545i;
        this.f58532j = bVar.f58546j;
        this.f58533k = bVar.f58547k;
        this.f58534l = bVar.f58548l;
        this.f58535m = bVar.f58537a;
        this.f58536n = 0;
    }

    C5055d(JSONObject jSONObject, C5018j c5018j) throws JSONException {
        String string = JsonUtils.getString(jSONObject, "uniqueId", UUID.randomUUID().toString());
        String string2 = JsonUtils.getString(jSONObject, "communicatorRequestId", "");
        String string3 = JsonUtils.getString(jSONObject, "httpMethod", "");
        String string4 = jSONObject.getString("targetUrl");
        String string5 = JsonUtils.getString(jSONObject, "backupUrl", "");
        int i3 = jSONObject.getInt("attemptNumber");
        Map mapSynchronizedMap = JsonUtils.valueExists(jSONObject, "parameters") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("parameters"))) : new HashMap();
        Map mapSynchronizedMap2 = JsonUtils.valueExists(jSONObject, "httpHeaders") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("httpHeaders"))) : new HashMap();
        Map mapSynchronizedMap3 = JsonUtils.valueExists(jSONObject, "requestBody") ? Collections.synchronizedMap(JsonUtils.toStringObjectMap(jSONObject.getJSONObject("requestBody"))) : new HashMap();
        this.f58523a = string;
        this.f58524b = string3;
        this.f58535m = string2;
        this.f58525c = string4;
        this.f58526d = string5;
        this.f58527e = mapSynchronizedMap;
        this.f58528f = mapSynchronizedMap2;
        this.f58529g = mapSynchronizedMap3;
        this.f58530h = AbstractC5207vi.a.m53191a(jSONObject.optInt("encodingType", AbstractC5207vi.a.DEFAULT.m53193b()));
        this.f58531i = jSONObject.optBoolean("isEncodingEnabled", false);
        this.f58532j = jSONObject.optBoolean("gzipBodyEncoding", false);
        this.f58533k = jSONObject.optBoolean("isAllowedPreInitEvent", false);
        this.f58534l = jSONObject.optBoolean("shouldFireInWebView", false);
        this.f58536n = i3;
    }

    /* JADX INFO: renamed from: b */
    public static b m52325b() {
        return new b();
    }

    /* JADX INFO: renamed from: a */
    void m52326a() {
        Map map = CollectionUtils.map(this.f58527e);
        map.put("postback_ts", String.valueOf(System.currentTimeMillis()));
        this.f58527e = map;
    }

    /* JADX INFO: renamed from: c */
    int m52327c() {
        return this.f58536n;
    }

    /* JADX INFO: renamed from: d */
    String m52328d() {
        return this.f58526d;
    }

    /* JADX INFO: renamed from: e */
    String m52329e() {
        return this.f58535m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f58523a.equals(((C5055d) obj).f58523a);
    }

    /* JADX INFO: renamed from: f */
    AbstractC5207vi.a m52330f() {
        return this.f58530h;
    }

    /* JADX INFO: renamed from: g */
    Map m52331g() {
        return this.f58528f;
    }

    /* JADX INFO: renamed from: h */
    String m52332h() {
        return this.f58524b;
    }

    public int hashCode() {
        return this.f58523a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    Map m52333i() {
        return this.f58527e;
    }

    /* JADX INFO: renamed from: j */
    Map m52334j() {
        return this.f58529g;
    }

    /* JADX INFO: renamed from: k */
    String m52335k() {
        return this.f58525c;
    }

    /* JADX INFO: renamed from: l */
    void m52336l() {
        this.f58536n++;
    }

    /* JADX INFO: renamed from: m */
    public boolean m52337m() {
        return this.f58533k;
    }

    /* JADX INFO: renamed from: n */
    boolean m52338n() {
        return this.f58531i;
    }

    /* JADX INFO: renamed from: o */
    boolean m52339o() {
        return this.f58532j;
    }

    /* JADX INFO: renamed from: p */
    boolean m52340p() {
        return this.f58534l;
    }

    /* JADX INFO: renamed from: q */
    JSONObject m52341q() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uniqueId", this.f58523a);
        jSONObject.put("communicatorRequestId", this.f58535m);
        jSONObject.put("httpMethod", this.f58524b);
        jSONObject.put("targetUrl", this.f58525c);
        jSONObject.put("backupUrl", this.f58526d);
        jSONObject.put("encodingType", this.f58530h);
        jSONObject.put("isEncodingEnabled", this.f58531i);
        jSONObject.put("gzipBodyEncoding", this.f58532j);
        jSONObject.put("isAllowedPreInitEvent", this.f58533k);
        jSONObject.put("attemptNumber", this.f58536n);
        if (this.f58527e != null) {
            jSONObject.put("parameters", new JSONObject(this.f58527e));
        }
        if (this.f58528f != null) {
            jSONObject.put("httpHeaders", new JSONObject(this.f58528f));
        }
        if (this.f58529g != null) {
            jSONObject.put("requestBody", new JSONObject(this.f58529g));
        }
        return jSONObject;
    }

    public String toString() {
        return "PostbackRequest{uniqueId='" + this.f58523a + "', communicatorRequestId='" + this.f58535m + "', httpMethod='" + this.f58524b + "', targetUrl='" + this.f58525c + "', backupUrl='" + this.f58526d + "', attemptNumber=" + this.f58536n + ", isEncodingEnabled=" + this.f58531i + ", isGzipBodyEncoding=" + this.f58532j + ", isAllowedPreInitEvent=" + this.f58533k + ", shouldFireInWebView=" + this.f58534l + '}';
    }
}
