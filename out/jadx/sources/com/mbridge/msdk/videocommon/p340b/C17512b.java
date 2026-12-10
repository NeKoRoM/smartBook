package com.mbridge.msdk.videocommon.p340b;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.b.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17512b {

    /* JADX INFO: renamed from: a */
    private int f127063a;

    /* JADX INFO: renamed from: b */
    private int f127064b;

    /* JADX INFO: renamed from: c */
    private C17511a f127065c;

    public C17512b(int i3, int i4, C17511a c17511a) {
        this.f127063a = i3;
        this.f127064b = i4;
        this.f127065c = c17511a;
    }

    /* JADX INFO: renamed from: a */
    public static List<C17512b> m115744a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    int iOptInt = jSONObjectOptJSONObject.optInt("id");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("timeout");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params");
                    arrayList.add(new C17512b(iOptInt, iOptInt2, jSONObjectOptJSONObject2 != null ? C17511a.m115743a(jSONObjectOptJSONObject2) : null));
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m115745a() {
        return this.f127063a;
    }

    /* JADX INFO: renamed from: b */
    public final int m115746b() {
        return this.f127064b;
    }
}
