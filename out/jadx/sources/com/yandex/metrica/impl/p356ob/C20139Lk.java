package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lk */
/* JADX INFO: loaded from: classes9.dex */
public class C20139Lk {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final LinkedList<JSONObject> f145617a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19978F9 f145618b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final LinkedList<String> f145619c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20706hl f145620d;

    /* JADX INFO: renamed from: e */
    private int f145621e;

    C20139Lk(int i3, @NonNull C19978F9 c19978f9) {
        this(i3, c19978f9, new C20014Gk());
    }

    @VisibleForTesting
    C20139Lk(int i3, @NonNull C19978F9 c19978f9, @NonNull InterfaceC20706hl interfaceC20706hl) {
        this.f145617a = new LinkedList<>();
        this.f145619c = new LinkedList<>();
        this.f145621e = i3;
        this.f145618b = c19978f9;
        this.f145620d = interfaceC20706hl;
        m130720a(c19978f9);
    }

    /* JADX INFO: renamed from: a */
    private void m130720a(@NonNull C19978F9 c19978f9) {
        List<String> listM130271g = c19978f9.m130271g();
        for (int iMax = Math.max(0, listM130271g.size() - this.f145621e); iMax < listM130271g.size(); iMax++) {
            String str = listM130271g.get(iMax);
            try {
                this.f145617a.addLast(new JSONObject(str));
                this.f145619c.addLast(str);
            } catch (Throwable unused) {
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject m130721a() {
        return this.f145620d.mo130381a(new JSONArray((Collection) this.f145617a));
    }

    /* JADX INFO: renamed from: a */
    void m130722a(@NonNull JSONObject jSONObject) {
        if (this.f145617a.size() == this.f145621e) {
            this.f145617a.removeLast();
            this.f145619c.removeLast();
        }
        String string = jSONObject.toString();
        this.f145617a.addFirst(jSONObject);
        this.f145619c.addFirst(string);
        if (this.f145619c.isEmpty()) {
            return;
        }
        this.f145618b.m130248a(this.f145619c);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public List<JSONObject> m130723b() {
        return this.f145617a;
    }
}
