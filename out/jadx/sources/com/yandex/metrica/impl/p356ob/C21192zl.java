package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zl */
/* JADX INFO: loaded from: classes5.dex */
class C21192zl {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20841ml f149399a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20139Lk f149400b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19978F9 f149401c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private volatile C20065Il f149402d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20680gm f149403e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20039Hk.b f149404f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20064Ik f149405g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zl$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a implements InterfaceC20841ml {
        a(C21192zl c21192zl) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20841ml
        public void onError(@NonNull String str) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20841ml
        public void onResult(@NonNull JSONObject jSONObject) {
        }
    }

    C21192zl(@Nullable C20065Il c20065Il, @NonNull C20139Lk c20139Lk, @NonNull C19978F9 c19978f9, @NonNull C20680gm c20680gm, @NonNull C20064Ik c20064Ik) {
        this(c20065Il, c20139Lk, c19978f9, c20680gm, c20064Ik, new C20039Hk.b());
    }

    @VisibleForTesting
    C21192zl(@Nullable C20065Il c20065Il, @NonNull C20139Lk c20139Lk, @NonNull C19978F9 c19978f9, @NonNull C20680gm c20680gm, @NonNull C20064Ik c20064Ik, @NonNull C20039Hk.b bVar) {
        this.f149399a = new a(this);
        this.f149402d = c20065Il;
        this.f149400b = c20139Lk;
        this.f149401c = c19978f9;
        this.f149403e = c20680gm;
        this.f149404f = bVar;
        this.f149405g = c20064Ik;
    }

    /* JADX INFO: renamed from: a */
    private void m133540a(@NonNull Activity activity, long j3, @NonNull C20065Il c20065Il, @NonNull C20543bm c20543bm) {
        C20680gm c20680gm = this.f149403e;
        C20039Hk.b bVar = this.f149404f;
        C20139Lk c20139Lk = this.f149400b;
        C19978F9 c19978f9 = this.f149401c;
        InterfaceC20841ml interfaceC20841ml = this.f149399a;
        bVar.getClass();
        c20680gm.m132197a(activity, j3, c20065Il, c20543bm, Collections.singletonList(new C20039Hk(c20139Lk, c19978f9, false, interfaceC20841ml, new C20039Hk.a())));
    }

    /* JADX INFO: renamed from: a */
    void m133541a(@NonNull Activity activity) {
        C20065Il c20065Il = this.f149402d;
        if (this.f149405g.m130542a(activity, c20065Il) == EnumC21165yl.OK) {
            C20543bm c20543bm = c20065Il.f145410e;
            m133540a(activity, c20543bm.f147109d, c20065Il, c20543bm);
        }
    }

    /* JADX INFO: renamed from: a */
    void m133542a(@NonNull C20065Il c20065Il) {
        this.f149402d = c20065Il;
    }

    /* JADX INFO: renamed from: b */
    void m133543b(@NonNull Activity activity) {
        C20065Il c20065Il = this.f149402d;
        if (this.f149405g.m130542a(activity, c20065Il) == EnumC21165yl.OK) {
            m133540a(activity, 0L, c20065Il, c20065Il.f145410e);
        }
    }
}
