package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.te */
/* JADX INFO: loaded from: classes2.dex */
public final class C24473te {

    /* JADX INFO: renamed from: a */
    public final String f165768a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f165769b;

    /* JADX INFO: renamed from: c */
    public final EnumC23701P7 f165770c;

    public C24473te(String str, JSONObject jSONObject, EnumC23701P7 enumC23701P7) {
        this.f165768a = str;
        this.f165769b = jSONObject;
        this.f165770c = enumC23701P7;
    }

    public final String toString() {
        return "Candidate{trackingId='" + this.f165768a + "', additionalParams=" + this.f165769b + ", source=" + this.f165770c + '}';
    }
}
