package com.yandex.metrica.impl.p356ob;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u8 */
/* JADX INFO: loaded from: classes4.dex */
public class C21044u8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21071v8 f148857a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21125x8 f148858b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19952E8.b f148859c;

    public C21044u8(@NonNull C21071v8 c21071v8, @NonNull C21125x8 c21125x8, @NonNull C19952E8.b bVar) {
        this.f148857a = c21071v8;
        this.f148858b = c21125x8;
        this.f148859c = bVar;
    }

    /* JADX INFO: renamed from: a */
    public C19952E8 m133098a() {
        HashMap map = new HashMap();
        map.put("binary_data", C20202O8.b.f145812a);
        return this.f148859c.m130211a("auto_inapp", this.f148857a.m133155a(), this.f148857a.m133156b(), new SparseArray<>(), new C20002G8("auto_inapp", map));
    }

    /* JADX INFO: renamed from: b */
    public C19952E8 m133099b() {
        HashMap map = new HashMap();
        map.put("preferences", C20202O8.c.f145813a);
        return this.f148859c.m130211a("client storage", this.f148857a.m133157c(), this.f148857a.m133158d(), new SparseArray<>(), new C20002G8("metrica.db", map));
    }

    /* JADX INFO: renamed from: c */
    public C19952E8 m133100c() {
        return this.f148859c.m130211a(C14170v8.h.f104162Z, this.f148857a.m133159e(), this.f148857a.m133160f(), this.f148857a.m133166l(), new C20002G8(C14170v8.h.f104162Z, this.f148858b.m133372a()));
    }

    /* JADX INFO: renamed from: d */
    public C19952E8 m133101d() {
        HashMap map = new HashMap();
        map.put("preferences", C20202O8.c.f145813a);
        return this.f148859c.m130211a("metrica_multiprocess.db", this.f148857a.m133161g(), this.f148857a.m133162h(), new SparseArray<>(), new C20002G8("metrica_multiprocess.db", map));
    }

    /* JADX INFO: renamed from: e */
    public C19952E8 m133102e() {
        HashMap map = new HashMap();
        List<String> list = C20202O8.c.f145813a;
        map.put("preferences", list);
        map.put("binary_data", C20202O8.b.f145812a);
        map.put("startup", list);
        List<String> list2 = C20202O8.a.f145807a;
        map.put("l_dat", list2);
        map.put("lbs_dat", list2);
        return this.f148859c.m130211a("metrica.db", this.f148857a.m133163i(), this.f148857a.m133164j(), this.f148857a.m133165k(), new C20002G8("metrica.db", map));
    }
}
