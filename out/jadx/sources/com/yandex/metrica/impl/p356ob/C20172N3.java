package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.N3 */
/* JADX INFO: loaded from: classes9.dex */
public final class C20172N3 implements InterfaceC20604e0<Map<String, ? extends String>> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20604e0, kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        String asString = ((ContentValues) obj).getAsString("clids");
        HashMap<String, String> mapM133497d = C21166ym.m133497d(asString);
        if (C21166ym.m133498d(mapM133497d)) {
            return mapM133497d;
        }
        C19871B2.m130089b("Passed clids (" + asString + ") are invalid.", new Object[0]);
        return null;
    }
}
