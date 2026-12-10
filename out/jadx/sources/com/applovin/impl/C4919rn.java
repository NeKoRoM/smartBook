package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.rn */
/* JADX INFO: loaded from: classes11.dex */
public class C4919rn {

    /* JADX INFO: renamed from: a */
    private final a f57854a;

    /* JADX INFO: renamed from: b */
    private final Integer f57855b;

    /* JADX INFO: renamed from: c */
    private final String f57856c;

    /* JADX INFO: renamed from: d */
    private final String f57857d;

    /* JADX INFO: renamed from: e */
    private Boolean f57858e;

    /* JADX INFO: renamed from: com.applovin.impl.rn$a */
    /* JADX INFO: loaded from: classes3.dex */
    public enum a {
        TCF_VENDOR,
        ATP_NETWORK,
        OTHER;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static a m51311b(int i3) {
            if (i3 != 0) {
                return i3 != 1 ? OTHER : ATP_NETWORK;
            }
            return TCF_VENDOR;
        }
    }

    public C4919rn(JSONObject jSONObject, String str) {
        this.f57857d = str;
        this.f57854a = a.m51311b(JsonUtils.getInt(jSONObject, "type", a.OTHER.ordinal()));
        this.f57855b = JsonUtils.getInteger(jSONObject, "id", null);
        this.f57856c = JsonUtils.getString(jSONObject, "name", null);
    }

    /* JADX INFO: renamed from: a */
    public Boolean m51302a() {
        return this.f57858e;
    }

    /* JADX INFO: renamed from: a */
    public void m51303a(Boolean bool) {
        this.f57858e = bool;
    }

    /* JADX INFO: renamed from: b */
    public String m51304b() {
        return this.f57857d;
    }

    /* JADX INFO: renamed from: c */
    public String m51305c() {
        return this.f57856c;
    }

    /* JADX INFO: renamed from: d */
    public Integer m51306d() {
        return this.f57855b;
    }

    /* JADX INFO: renamed from: e */
    public String m51307e() {
        Boolean bool = this.f57858e;
        return "\n" + this.f57857d + " - " + (bool != null ? String.valueOf(bool) : AbstractC4123a4.m45764b().m45769a(C5018j.m51984m()));
    }

    /* JADX INFO: renamed from: f */
    public a m51308f() {
        return this.f57854a;
    }
}
