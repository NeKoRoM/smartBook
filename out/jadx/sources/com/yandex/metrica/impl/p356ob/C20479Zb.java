package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zb */
/* JADX INFO: loaded from: classes5.dex */
public final class C20479Zb {

    /* JADX INFO: renamed from: a */
    private final String f146907a;

    /* JADX INFO: renamed from: b */
    private final int f146908b;

    /* JADX INFO: renamed from: c */
    private final boolean f146909c;

    public C20479Zb(String str, int i3, boolean z2) {
        this.f146907a = str;
        this.f146908b = i3;
        this.f146909c = z2;
    }

    public C20479Zb(@NonNull JSONObject jSONObject) throws JSONException {
        this.f146907a = jSONObject.getString("name");
        this.f146909c = jSONObject.getBoolean("required");
        this.f146908b = jSONObject.optInt("version", -1);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m131713a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", this.f146907a).put("required", this.f146909c);
        int i3 = this.f146908b;
        if (i3 != -1) {
            jSONObjectPut.put("version", i3);
        }
        return jSONObjectPut;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20479Zb.class != obj.getClass()) {
            return false;
        }
        C20479Zb c20479Zb = (C20479Zb) obj;
        if (this.f146908b != c20479Zb.f146908b || this.f146909c != c20479Zb.f146909c) {
            return false;
        }
        String str = this.f146907a;
        String str2 = c20479Zb.f146907a;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        String str = this.f146907a;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.f146908b) * 31) + (this.f146909c ? 1 : 0);
    }
}
