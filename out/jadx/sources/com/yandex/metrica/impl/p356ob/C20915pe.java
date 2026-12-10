package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pe */
/* JADX INFO: loaded from: classes11.dex */
public class C20915pe {

    /* JADX INFO: renamed from: b */
    public static final Map<String, String> f148406b = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: a */
    private C20942qe f148407a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pe$a */
    class a extends HashMap<String, String> {
        a() {
            put("20799a27-fa80-4b36-b2db-0f8141f24180", "13");
            put("01528cc0-dd34-494d-9218-24af1317e1ee", "17233");
            put("4e610cd2-753f-4bfc-9b05-772ce8905c5e", "21952");
            put("67bb016b-be40-4c08-a190-96a3f3b503d3", "22675");
            put("e4250327-8d3c-4d35-b9e8-3c1720a64b91", "22678");
            put("6c5f504e-8928-47b5-bfb5-73af8d8bf4b4", "30404");
            put("7d962ba4-a392-449a-a02d-6c5be5613928", "30407");
        }
    }

    public C20915pe(C20942qe c20942qe) {
        this.f148407a = c20942qe;
    }

    /* JADX INFO: renamed from: a */
    public void m132772a() {
        if (this.f148407a.m132803b(null) != null) {
            this.f148407a.m132811j();
            this.f148407a.m132807f();
        }
    }

    /* JADX INFO: renamed from: a */
    void m132773a(String str) {
        if (str != null) {
            C20942qe c20942qe = this.f148407a;
            c20942qe.getClass();
            c20942qe.f148572b.edit().remove(new C21158ye("init_event_pref_key", str).m133433a()).apply();
            this.f148407a.m132811j();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m132774b() {
        Map<String, ?> all = this.f148407a.f148572b.getAll();
        for (String str : f148406b.values()) {
            int i3 = C20942qe.f148498j;
            all.remove(new C21158ye("init_event_pref_key", str).m133433a());
        }
        LinkedList linkedList = new LinkedList();
        for (String str2 : all.keySet()) {
            try {
                int i4 = C20942qe.f148498j;
                linkedList.add(Integer.valueOf(Integer.parseInt(str2.replace("init_event_pref_key", ""))));
            } catch (Throwable unused) {
            }
        }
        m132773a(linkedList.size() == 1 ? ((Integer) linkedList.getFirst()).toString() : null);
    }

    /* JADX INFO: renamed from: c */
    public void m132775c() {
        String str = f148406b.get(this.f148407a.f148571a);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, ?> all = this.f148407a.f148572b.getAll();
        int i3 = C20942qe.f148498j;
        if ("DONE".equals(all.get(new C21158ye("init_event_pref_key", str).m133433a()))) {
            m132773a(str);
        }
    }
}
