package com.json;

import com.json.mediationsdk.logger.IronLog;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.ironsource.kb */
/* JADX INFO: loaded from: classes13.dex */
public class C13657kb {

    /* JADX INFO: renamed from: e */
    static final String f100948e = "euid";

    /* JADX INFO: renamed from: f */
    static final String f100949f = "esat";

    /* JADX INFO: renamed from: g */
    static final String f100950g = "esfr";

    /* JADX INFO: renamed from: h */
    static final int f100951h = 1;

    /* JADX INFO: renamed from: a */
    private int f100952a;

    /* JADX INFO: renamed from: b */
    private long f100953b;

    /* JADX INFO: renamed from: c */
    private int f100954c;

    /* JADX INFO: renamed from: d */
    private final JSONObject f100955d;

    public C13657kb(int i3, long j3, String str) throws JSONException {
        this(i3, j3, new JSONObject(str));
    }

    public C13657kb(int i3, long j3, JSONObject jSONObject) {
        this.f100954c = 1;
        this.f100952a = i3;
        this.f100953b = j3;
        jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
        this.f100955d = jSONObject;
        if (!jSONObject.has(f100948e)) {
            m95695a(f100948e, UUID.randomUUID().toString());
        }
        if (jSONObject.has(f100949f)) {
            this.f100954c = jSONObject.optInt(f100949f, 1);
        } else {
            m95695a(f100949f, Integer.valueOf(this.f100954c));
        }
    }

    public C13657kb(int i3, JSONObject jSONObject) {
        this(i3, new InterfaceC13655k9.a().mo95675a(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public String m95692a() {
        return this.f100955d.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m95693a(int i3) {
        this.f100952a = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m95694a(String str) {
        m95695a(f100950g, str);
        int i3 = this.f100954c + 1;
        this.f100954c = i3;
        m95695a(f100949f, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public void m95695a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            this.f100955d.put(str, obj);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m95696b() {
        return this.f100955d;
    }

    /* JADX INFO: renamed from: c */
    public int m95697c() {
        return this.f100952a;
    }

    /* JADX INFO: renamed from: d */
    public long m95698d() {
        return this.f100953b;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C13657kb c13657kb = (C13657kb) obj;
        return this.f100952a == c13657kb.f100952a && this.f100953b == c13657kb.f100953b && this.f100954c == c13657kb.f100954c && C28435sj.m98243a(this.f100955d, c13657kb.f100955d);
    }

    public int hashCode() {
        return (((((this.f100952a * 31) + AbstractC3742q.m42684a(this.f100953b)) * 31) + this.f100955d.toString().hashCode()) * 31) + this.f100954c;
    }

    @NotNull
    public String toString() {
        return ("{\"eventId\":" + m95697c() + ",\"timestamp\":" + m95698d() + StringUtils.COMMA + m95692a().substring(1) + "}").replace(StringUtils.COMMA, "\n");
    }
}
