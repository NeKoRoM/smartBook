package com.yandex.metrica.impl.p356ob;

import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Og */
/* JADX INFO: loaded from: classes9.dex */
public final class C20210Og {

    /* JADX INFO: renamed from: a */
    private final Lazy f145829a = LazyKt.m150666b(new c());

    /* JADX INFO: renamed from: b */
    private final Lazy f145830b = LazyKt.m150666b(new b());

    /* JADX INFO: renamed from: c */
    private final Lazy f145831c = LazyKt.m150666b(new d());

    /* JADX INFO: renamed from: d */
    private final List<C19985Fg> f145832d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final C20359Ug f145833e;

    /* JADX INFO: renamed from: f */
    private final C20459Yg f145834f;

    /* JADX INFO: renamed from: g */
    private final C20060Ig f145835g;

    /* JADX INFO: renamed from: h */
    private final C20484Zg f145836h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Og$a */
    interface a {
        @WorkerThread
        /* JADX INFO: renamed from: a */
        void mo130884a();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Og$b */
    /* JADX INFO: loaded from: classes14.dex */
    static final class b extends Lambda implements Function0<C20235Pg> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return new C20235Pg(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Og$c */
    static final class c extends Lambda implements Function0<C20260Qg> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return new C20260Qg(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Og$d */
    /* JADX INFO: loaded from: classes11.dex */
    static final class d extends Lambda implements Function0<C20284Rg> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return new C20284Rg(this);
        }
    }

    @VisibleForTesting
    public C20210Og(@NotNull C20359Ug c20359Ug, @NotNull C20459Yg c20459Yg, @NotNull C20060Ig c20060Ig, @NotNull C20484Zg c20484Zg) {
        this.f145833e = c20359Ug;
        this.f145834f = c20459Yg;
        this.f145835g = c20060Ig;
        this.f145836h = c20484Zg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m130877a() {
        List<C19985Fg> list = this.f145832d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.f145836h.m131728b((C19985Fg) obj)) {
                arrayList.add(obj);
            }
        }
        this.f145833e.m131452a(this.f145836h.m131726a(CollectionsKt.m151142r0(arrayList)));
    }

    /* JADX INFO: renamed from: a */
    public static final void m130879a(C20210Og c20210Og, C19985Fg c19985Fg, a aVar) {
        c20210Og.f145832d.add(c19985Fg);
        if (c20210Og.f145836h.m131727a(c19985Fg)) {
            c20210Og.f145833e.m131452a(c19985Fg);
        } else {
            aVar.mo130884a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final a m130880b(C20210Og c20210Og) {
        return (a) c20210Og.f145830b.getValue();
    }

    /* JADX INFO: renamed from: c */
    public static final a m130881c(C20210Og c20210Og) {
        return (a) c20210Og.f145829a.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m130883b() {
        this.f145834f.m131685a((InterfaceC20434Xg) this.f145831c.getValue());
    }
}
