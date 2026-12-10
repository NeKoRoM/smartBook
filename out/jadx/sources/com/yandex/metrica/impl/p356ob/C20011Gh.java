package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gh */
/* JADX INFO: loaded from: classes4.dex */
public class C20011Gh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20253Q9 f145275a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19986Fh f145276b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20393W0 f145277c;

    public C20011Gh(@NonNull C20253Q9 c20253q9) {
        this(c20253q9, new C19986Fh(), C20211Oh.m130885a());
    }

    public C20011Gh(@NonNull C20253Q9 c20253q9, @NonNull C19986Fh c19986Fh, @NonNull InterfaceC20393W0 interfaceC20393W0) {
        this.f145275a = c20253q9;
        this.f145276b = c19986Fh;
        this.f145277c = interfaceC20393W0;
    }

    /* JADX INFO: renamed from: a */
    public void m130377a() {
        InterfaceC20393W0 interfaceC20393W0 = this.f145277c;
        C19986Fh c19986Fh = this.f145276b;
        List<C20036Hh> list = ((C19961Eh) this.f145275a.m130988b()).f145075a;
        c19986Fh.getClass();
        ArrayList<C20036Hh> arrayList = new ArrayList();
        for (C20036Hh c20036Hh : list) {
            ArrayList arrayList2 = new ArrayList(c20036Hh.f145323b.size());
            for (String str : c20036Hh.f145323b) {
                if (C19871B2.m130085a(str)) {
                    arrayList2.add(str);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new C20036Hh(c20036Hh.f145322a, arrayList2));
            }
        }
        JSONObject jSONObject = new JSONObject();
        for (C20036Hh c20036Hh2 : arrayList) {
            try {
                jSONObject.put(c20036Hh2.f145322a, new JSONObject().put("classes", new JSONArray((Collection) c20036Hh2.f145323b)));
            } catch (Throwable unused) {
            }
        }
        interfaceC20393W0.reportEvent("sdk_list", jSONObject.toString());
    }
}
