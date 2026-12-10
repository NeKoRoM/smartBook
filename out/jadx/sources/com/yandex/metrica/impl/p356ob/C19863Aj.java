package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Aj */
/* JADX INFO: loaded from: classes12.dex */
class C19863Aj {
    C19863Aj() {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20782kg.x[] m130044a(@Nullable JSONArray jSONArray) {
        Integer num;
        if (jSONArray == null) {
            return new C20782kg.x[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                Integer numM133492c = C21166ym.m133492c(jSONObject, "type");
                if (numM133492c != null) {
                    int iIntValue = numM133492c.intValue();
                    if (iIntValue == 0) {
                        num = 0;
                    } else if (iIntValue == 1) {
                        num = 1;
                    } else if (iIntValue == 2) {
                        num = 2;
                    } else if (iIntValue == 3) {
                        num = 3;
                    }
                    String strM133499e = C21166ym.m133499e(jSONObject, "value");
                    if (num == null && strM133499e != null) {
                        C20782kg.x xVar = new C20782kg.x();
                        xVar.f148077b = num.intValue();
                        xVar.f148078c = strM133499e;
                        arrayList.add(xVar);
                    }
                }
                num = null;
                String strM133499e2 = C21166ym.m133499e(jSONObject, "value");
                if (num == null) {
                }
            } catch (Throwable unused) {
            }
        }
        return (C20782kg.x[]) arrayList.toArray(new C20782kg.x[0]);
    }
}
