package com.yandex.metrica.impl.p356ob;

import androidx.annotation.WorkerThread;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pg */
/* JADX INFO: loaded from: classes14.dex */
public final class C20235Pg implements C20210Og.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C20210Og.b f145919a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pg$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a implements InterfaceC20434Xg {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20434Xg
        @WorkerThread
        /* JADX INFO: renamed from: a */
        public void mo130963a(@Nullable C19985Fg c19985Fg) {
            C20210Og c20210Og = C20210Og.this;
            C20210Og.m130879a(c20210Og, c19985Fg, C20210Og.m130881c(c20210Og));
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20434Xg
        @WorkerThread
        /* JADX INFO: renamed from: a */
        public void mo130964a(@NotNull Throwable th) {
            C20210Og c20210Og = C20210Og.this;
            C20210Og.m130879a(c20210Og, null, C20210Og.m130881c(c20210Og));
        }
    }

    C20235Pg(C20210Og.b bVar) {
        this.f145919a = bVar;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20210Og.a
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo130884a() {
        C20210Og.this.f145835g.m130523a(new a());
    }
}
