package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ee */
/* JADX INFO: loaded from: classes9.dex */
public final class C19958Ee implements InterfaceC20604e0<C20133Le> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20604e0, kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        ContentValues contentValues = (ContentValues) obj;
        String asString = contentValues.getAsString("tracking_id");
        C20133Le c20133Le = null;
        if (TextUtils.isEmpty(asString)) {
            C19871B2.m130089b("Tracking id is empty", new Object[0]);
        } else {
            try {
                String asString2 = contentValues.getAsString("additional_params");
                if (TextUtils.isEmpty(asString2)) {
                    C19871B2.m130089b("No additional params", new Object[0]);
                } else {
                    JSONObject jSONObject = new JSONObject(asString2);
                    if (jSONObject.length() == 0) {
                        C19871B2.m130089b("Additional params are empty", new Object[0]);
                    } else {
                        C19871B2.m130083a("Successfully parsed preload info. Tracking id = %s, additionalParams = %s", asString, jSONObject);
                        c20133Le = new C20133Le(asString, jSONObject, true, false, EnumC19944E0.RETAIL);
                    }
                }
            } catch (Throwable th) {
                C19871B2.m130084a(th, "Could not parse additional parameters", new Object[0]);
            }
        }
        return c20133Le;
    }
}
