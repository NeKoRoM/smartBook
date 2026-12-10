package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yh */
/* JADX INFO: loaded from: classes4.dex */
public class C21161yh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C20253Q9 f149289a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private C19961Eh f149290b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C20191Nm f149291c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private C20011Gh f149292d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private a f149293e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yh$a */
    /* JADX INFO: loaded from: classes14.dex */
    interface a {
    }

    public C21161yh(@NonNull C20253Q9 c20253q9, @NonNull a aVar) {
        this(c20253q9, aVar, new C20191Nm(), new C20011Gh(c20253q9));
    }

    @VisibleForTesting
    C21161yh(@NonNull C20253Q9 c20253q9, @NonNull a aVar, @NonNull C20191Nm c20191Nm, @NonNull C20011Gh c20011Gh) {
        this.f149289a = c20253q9;
        this.f149290b = (C19961Eh) c20253q9.m130988b();
        this.f149291c = c20191Nm;
        this.f149292d = c20011Gh;
        this.f149293e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m133460a() {
        C19961Eh c19961Eh = this.f149290b;
        List<C20036Hh> list = c19961Eh.f145075a;
        String str = c19961Eh.f145076b;
        this.f149291c.getClass();
        C19961Eh c19961Eh2 = new C19961Eh(list, str, System.currentTimeMillis(), true, true);
        this.f149289a.m130987a(c19961Eh2);
        this.f149290b = c19961Eh2;
        C19886Bh c19886Bh = (C19886Bh) this.f149293e;
        c19886Bh.f144893a.m130184b();
        c19886Bh.f144893a.f144997h = false;
    }

    /* JADX INFO: renamed from: a */
    public void m133461a(@NonNull C19961Eh c19961Eh) {
        this.f149289a.m130987a(c19961Eh);
        this.f149290b = c19961Eh;
        this.f149292d.m130377a();
        C19886Bh c19886Bh = (C19886Bh) this.f149293e;
        c19886Bh.f144893a.m130184b();
        c19886Bh.f144893a.f144997h = false;
    }
}
