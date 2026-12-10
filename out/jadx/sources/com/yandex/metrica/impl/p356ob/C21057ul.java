package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ul */
/* JADX INFO: loaded from: classes14.dex */
class C21057ul {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20389Vl.a f148919a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20139Lk f148920b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19978F9 f148921c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private volatile C20065Il f148922d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20680gm f148923e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20039Hk.b f148924f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20064Ik f148925g;

    @VisibleForTesting
    C21057ul(@Nullable C20065Il c20065Il, @NonNull C20139Lk c20139Lk, @NonNull C19978F9 c19978f9, @NonNull C20389Vl.a aVar, @NonNull C20680gm c20680gm, @NonNull C20064Ik c20064Ik, @NonNull C20039Hk.b bVar) {
        this.f148922d = c20065Il;
        this.f148920b = c20139Lk;
        this.f148921c = c19978f9;
        this.f148919a = aVar;
        this.f148923e = c20680gm;
        this.f148925g = c20064Ik;
        this.f148924f = bVar;
    }

    C21057ul(@Nullable C20065Il c20065Il, @NonNull C20139Lk c20139Lk, @NonNull C19978F9 c19978f9, @NonNull C20680gm c20680gm, @NonNull C20064Ik c20064Ik) {
        this(c20065Il, c20139Lk, c19978f9, new C20389Vl.a(), c20680gm, c20064Ik, new C20039Hk.b());
    }

    /* JADX INFO: renamed from: a */
    void m133131a(@Nullable Activity activity, @NonNull InterfaceC20215Ol interfaceC20215Ol, boolean z2) {
        String str;
        this.f148919a.getClass();
        C20389Vl c20389Vl = new C20389Vl(interfaceC20215Ol, new C20364Ul(z2));
        C20065Il c20065Il = this.f148922d;
        if ((!z2 && !this.f148920b.m130723b().isEmpty()) || activity == null) {
            c20389Vl.onResult(this.f148920b.m130721a());
            return;
        }
        c20389Vl.m131553a(true);
        EnumC21165yl enumC21165ylM130542a = this.f148925g.m130542a(activity, c20065Il);
        if (enumC21165ylM130542a != EnumC21165yl.OK) {
            int iOrdinal = enumC21165ylM130542a.ordinal();
            if (iOrdinal == 1) {
                str = String.format("no %s_config", "ui_access");
            } else if (iOrdinal == 2) {
                str = String.format("no %s_config", "ui_parsing");
            } else if (iOrdinal == 3) {
                str = String.format("feature %s disabled", "ui_parsing");
            } else if (iOrdinal != 4) {
                str = iOrdinal != 5 ? "parsing ui context is forbidden for some reason" : "parsing ui context is forbidden by app for activity";
            } else {
                str = "parsing ui context is forbidden by app for application";
            }
            interfaceC20215Ol.onError(str);
            return;
        }
        if (!c20065Il.f145408c) {
            interfaceC20215Ol.onError(String.format("feature %s disabled", "ui_collecting_for_bridge"));
            return;
        }
        if (c20065Il.f145412g == null) {
            interfaceC20215Ol.onError(String.format("no %s_config", "ui_collecting_for_bridge"));
            return;
        }
        C20680gm c20680gm = this.f148923e;
        C20543bm c20543bm = c20065Il.f145410e;
        C20039Hk.b bVar = this.f148924f;
        C20139Lk c20139Lk = this.f148920b;
        C19978F9 c19978f9 = this.f148921c;
        bVar.getClass();
        c20680gm.m132197a(activity, 0L, c20065Il, c20543bm, Collections.singletonList(new C20039Hk(c20139Lk, c19978f9, z2, c20389Vl, new C20039Hk.a())));
    }

    /* JADX INFO: renamed from: a */
    void m133132a(@NonNull C20065Il c20065Il) {
        this.f148922d = c20065Il;
    }
}
