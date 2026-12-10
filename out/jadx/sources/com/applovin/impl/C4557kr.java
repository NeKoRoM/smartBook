package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.kr */
/* JADX INFO: loaded from: classes12.dex */
public class C4557kr {

    /* JADX INFO: renamed from: a */
    private final String f55906a;

    /* JADX INFO: renamed from: b */
    private final String f55907b;

    /* JADX INFO: renamed from: c */
    private final List f55908c;

    public C4557kr(JSONObject jSONObject) {
        this.f55906a = JsonUtils.getString(jSONObject, "user_type", "all");
        this.f55907b = JsonUtils.getString(jSONObject, CommonUrlParts.DEVICE_TYPE, "all");
        this.f55908c = JsonUtils.getStringList(jSONObject, "segments", null);
    }

    /* JADX INFO: renamed from: a */
    public String m49335a() {
        return this.f55906a;
    }

    /* JADX INFO: renamed from: b */
    public String m49336b() {
        return this.f55907b;
    }

    /* JADX INFO: renamed from: c */
    public List m49337c() {
        return this.f55908c;
    }
}
