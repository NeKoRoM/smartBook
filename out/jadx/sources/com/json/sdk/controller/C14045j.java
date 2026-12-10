package com.json.sdk.controller;

import com.json.C13474fc;
import com.json.C13548hc;
import com.json.C13582i9;
import com.json.C13840nj;
import com.json.C13877oj;
import com.json.C13984rf;
import com.json.C14325zf;
import com.json.InterfaceC13559hn;
import com.json.InterfaceC13803mj;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.IronSourceStorageUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.j */
/* JADX INFO: loaded from: classes10.dex */
class C14045j {

    /* JADX INFO: renamed from: a */
    private final String f103204a;

    /* JADX INFO: renamed from: b */
    private final C13548hc f103205b;

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.j$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements InterfaceC13559hn {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13877oj f103206a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C13840nj f103207b;

        a(C13877oj c13877oj, C13840nj c13840nj) {
            this.f103206a = c13877oj;
            this.f103207b = c13840nj;
        }

        @Override // com.json.InterfaceC13559hn
        /* JADX INFO: renamed from: a */
        public void mo93775a(C14325zf c14325zf) {
            try {
                C13877oj c13877oj = this.f103206a;
                C13840nj c13840nj = this.f103207b;
                c13877oj.m97263b(c13840nj, C14045j.this.m98002a(c13840nj, c14325zf.m99142a()));
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @Override // com.json.InterfaceC13559hn
        /* JADX INFO: renamed from: a */
        public void mo93776a(C14325zf c14325zf, C13984rf c13984rf) {
            try {
                C13877oj c13877oj = this.f103206a;
                C13840nj c13840nj = this.f103207b;
                c13877oj.m97262a(c13840nj, C14045j.this.m98001a(c13840nj, c13984rf.m97735b()));
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
    }

    C14045j(String str, C13548hc c13548hc) {
        this.f103204a = str;
        this.f103205b = c13548hc;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC13559hn m97998a(C13840nj c13840nj, C13877oj c13877oj) {
        return new a(c13877oj, c13840nj);
    }

    /* JADX INFO: renamed from: a */
    private C14325zf m97999a(JSONObject jSONObject, String str) throws Exception {
        if (jSONObject.has(C13474fc.c.f100192d)) {
            return new C14325zf(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, jSONObject.getString(C13474fc.c.f100192d)));
        }
        throw new Exception(C13474fc.a.f100176b);
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m98000a(C13840nj c13840nj, long j3) {
        try {
            return c13840nj.m97118e().put("result", j3);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public JSONObject m98001a(C13840nj c13840nj, String str) {
        try {
            return c13840nj.m97118e().put("errMsg", str);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public JSONObject m98002a(C13840nj c13840nj, JSONObject jSONObject) {
        try {
            return c13840nj.m97118e().put("result", jSONObject);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: b */
    private C14325zf m98005b(JSONObject jSONObject, String str) throws Exception {
        if (!jSONObject.has(C13474fc.c.f100191c) || !jSONObject.has(C13474fc.c.f100190b)) {
            throw new Exception(C13474fc.a.f100175a);
        }
        String string = jSONObject.getString(C13474fc.c.f100191c);
        return new C14325zf(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, string), jSONObject.getString(C13474fc.c.f100190b));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    void m98006a(JSONObject jSONObject, InterfaceC13803mj interfaceC13803mj) {
        byte b3;
        JSONObject jSONObjectM99142a;
        JSONObject jSONObjectM98002a;
        C13840nj c13840nj = new C13840nj(jSONObject);
        C13877oj c13877oj = new C13877oj(interfaceC13803mj);
        try {
            String strM97115b = c13840nj.m97115b();
            JSONObject jSONObjectM97116c = c13840nj.m97116c();
            C14325zf c14325zfM98005b = m98005b(jSONObjectM97116c, this.f103204a);
            IronSourceStorageUtils.ensurePathSafety(c14325zfM98005b, this.f103204a);
            switch (strM97115b.hashCode()) {
                case -2073025383:
                    if (!strM97115b.equals(C13474fc.b.f100183a)) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case -1137024519:
                    if (!strM97115b.equals(C13474fc.b.f100185c)) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case -318115535:
                    if (!strM97115b.equals(C13474fc.b.f100187e)) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case 537556755:
                    if (!strM97115b.equals(C13474fc.b.f100188f)) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case 1764172231:
                    if (!strM97115b.equals(C13474fc.b.f100184b)) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 1953259713:
                    if (!strM97115b.equals(C13474fc.b.f100186d)) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                this.f103205b.m95146a(c14325zfM98005b, jSONObjectM97116c.optString(C13474fc.c.f100189a), jSONObjectM97116c.optInt("connectionTimeout"), jSONObjectM97116c.optInt("readTimeout"), m97998a(c13840nj, c13877oj));
                return;
            }
            if (b3 == 1) {
                this.f103205b.m95145a(c14325zfM98005b);
                jSONObjectM99142a = c14325zfM98005b.m99142a();
            } else if (b3 == 2) {
                this.f103205b.m95148b(c14325zfM98005b);
                jSONObjectM99142a = c14325zfM98005b.m99142a();
            } else {
                if (b3 != 3) {
                    if (b3 == 4) {
                        jSONObjectM98002a = m98000a(c13840nj, this.f103205b.m95150d(c14325zfM98005b));
                    } else {
                        if (b3 != 5) {
                            return;
                        }
                        this.f103205b.m95147a(c14325zfM98005b, jSONObjectM97116c.optJSONObject(C13474fc.c.f100195g));
                        jSONObjectM99142a = c14325zfM98005b.m99142a();
                    }
                    c13877oj.m97263b(c13840nj, jSONObjectM98002a);
                }
                jSONObjectM99142a = this.f103205b.m95149c(c14325zfM98005b);
            }
            jSONObjectM98002a = m98002a(c13840nj, jSONObjectM99142a);
            c13877oj.m97263b(c13840nj, jSONObjectM98002a);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            c13877oj.m97262a(c13840nj, m98001a(c13840nj, e3.getMessage()));
        }
    }
}
