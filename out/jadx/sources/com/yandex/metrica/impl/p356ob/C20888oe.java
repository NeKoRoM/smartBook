package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oe */
/* JADX INFO: loaded from: classes13.dex */
public class C20888oe {

    /* JADX INFO: renamed from: a */
    private Context f148335a;

    public C20888oe(Context context) {
        this.f148335a = context;
    }

    /* JADX INFO: renamed from: a */
    private List<String> m132730a(Map<String, ?> map, String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : map.keySet()) {
            if (str2.startsWith(str)) {
                arrayList.add(str2.replace(str, ""));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m132731a(InterfaceC21179z8 interfaceC21179z8, String str) {
        C20078J9 c20078j9 = new C20078J9(interfaceC21179z8, str);
        C21104we c21104we = new C21104we(this.f148335a, str);
        String strM133337h = c21104we.m133337h(null);
        if (!TextUtils.isEmpty(strM133337h)) {
            c20078j9.m130612n(strM133337h);
        }
        String strM133331c = c21104we.m133331c(null);
        if (!TextUtils.isEmpty(strM133331c)) {
            c20078j9.m130607i(strM133331c);
        }
        String strM133332d = c21104we.m133332d(null);
        if (!TextUtils.isEmpty(strM133332d)) {
            c20078j9.m130608j(strM133332d);
        }
        String strM133334f = c21104we.m133334f(null);
        if (!TextUtils.isEmpty(strM133334f)) {
            c20078j9.m130610l(strM133334f);
        }
        String strM133333e = c21104we.m133333e(null);
        if (!TextUtils.isEmpty(strM133333e)) {
            c20078j9.m130609k(strM133333e);
        }
        long jM133329a = c21104we.m133329a(-1L);
        if (jM133329a != -1) {
            c20078j9.m130600b(jM133329a);
        }
        String strM133336g = c21104we.m133336g(null);
        if (!TextUtils.isEmpty(strM133336g)) {
            c20078j9.m130611m(strM133336g);
        }
        c20078j9.m130433c();
        c21104we.m133335f();
    }

    /* JADX INFO: renamed from: a */
    public void m132732a() {
        SharedPreferences sharedPreferencesM132246a = C20711i.m132246a(this.f148335a, "_bidoptpreferences");
        if (sharedPreferencesM132246a.getAll().size() > 0) {
            C21158ye c21158ye = C21104we.f149138p;
            String string = sharedPreferencesM132246a.getString(c21158ye.m133435b(), null);
            C21104we c21104we = new C21104we(this.f148335a, null);
            if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(c21104we.m133330b((String) null))) {
                c21104we.m133338i(string).m132884b();
                sharedPreferencesM132246a.edit().remove(c21158ye.m133435b()).apply();
            }
            Map<String, ?> all = sharedPreferencesM132246a.getAll();
            if (all.size() > 0) {
                for (String str : (ArrayList) m132730a(all, C21104we.f149139q.m133435b())) {
                    String string2 = sharedPreferencesM132246a.getString(new C21158ye(C21104we.f149139q.m133435b(), str).m133433a(), null);
                    C21104we c21104we2 = new C21104we(this.f148335a, str);
                    if (!TextUtils.isEmpty(string2) && TextUtils.isEmpty(c21104we2.m133337h(null))) {
                        c21104we2.m133339j(string2).m132884b();
                    }
                }
            }
            sharedPreferencesM132246a.edit().clear().apply();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m132733b() {
        InterfaceC21179z8 interfaceC21179z8M131011p = C20254Qa.m130989a(this.f148335a).m131011p();
        SharedPreferences sharedPreferencesM132246a = C20711i.m132246a(this.f148335a, "_startupserviceinfopreferences");
        C20078J9 c20078j9 = new C20078J9(interfaceC21179z8M131011p, null);
        C21158ye c21158ye = C21104we.f149138p;
        String string = sharedPreferencesM132246a.getString(c21158ye.m133435b(), null);
        if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(c20078j9.m130603f().f146166b)) {
            c20078j9.m130606h(string).m130433c();
            sharedPreferencesM132246a.edit().remove(c21158ye.m133435b()).apply();
        }
        C20078J9 c20078j10 = new C20078J9(interfaceC21179z8M131011p, this.f148335a.getPackageName());
        boolean z2 = sharedPreferencesM132246a.getBoolean(C21104we.f149147y.m133435b(), false);
        if (z2) {
            c20078j10.m130599a(z2).m130433c();
        }
        m132731a(interfaceC21179z8M131011p, this.f148335a.getPackageName());
        Iterator it = ((ArrayList) m132730a(sharedPreferencesM132246a.getAll(), C21104we.f149139q.m133435b())).iterator();
        while (it.hasNext()) {
            m132731a(interfaceC21179z8M131011p, (String) it.next());
        }
    }
}
