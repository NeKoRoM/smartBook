package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.O9 */
/* JADX INFO: loaded from: classes13.dex */
public final class C23679O9 {

    /* JADX INFO: renamed from: a */
    public final String f163648a;

    /* JADX INFO: renamed from: b */
    public final int f163649b;

    /* JADX INFO: renamed from: c */
    public final boolean f163650c;

    public C23679O9(String str, int i3, boolean z2) {
        this.f163648a = str;
        this.f163649b = i3;
        this.f163650c = z2;
    }

    public C23679O9(JSONObject jSONObject) {
        this.f163648a = jSONObject.getString("name");
        this.f163650c = jSONObject.getBoolean("required");
        this.f163649b = jSONObject.optInt("version", -1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C23679O9.class != obj.getClass()) {
            return false;
        }
        C23679O9 c23679o9 = (C23679O9) obj;
        if (this.f163649b != c23679o9.f163649b || this.f163650c != c23679o9.f163650c) {
            return false;
        }
        String str = this.f163648a;
        String str2 = c23679o9.f163648a;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public final int hashCode() {
        String str = this.f163648a;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.f163649b) * 31) + (this.f163650c ? 1 : 0);
    }
}
