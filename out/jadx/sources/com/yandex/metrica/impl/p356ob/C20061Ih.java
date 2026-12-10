package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ih */
/* JADX INFO: loaded from: classes9.dex */
public class C20061Ih {
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<C20036Hh> m130524a(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = new C21166ym.a(str).optJSONArray("sdk_list");
            if (jSONArrayOptJSONArray != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i3);
                    String strOptString = jSONObject.optString("name");
                    if (!TextUtils.isEmpty(strOptString)) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("classes");
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                try {
                                    String strOptString2 = jSONArrayOptJSONArray2.getJSONObject(i4).optString("name");
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        arrayList2.add(strOptString2);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        if (!C20345U2.m131423b(arrayList2)) {
                            arrayList.add(new C20036Hh(strOptString, arrayList2));
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return arrayList;
    }
}
