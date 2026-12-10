package com.yandex.metrica.impl.p356ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ue */
/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public class C21050ue extends AbstractC20969re {

    /* JADX INFO: renamed from: h */
    private static final C21158ye f148869h = new C21158ye("SERVICE_API_LEVEL", null);

    /* JADX INFO: renamed from: i */
    private static final C21158ye f148870i = new C21158ye("CLIENT_API_LEVEL", null);

    /* JADX INFO: renamed from: f */
    private C21158ye f148871f;

    /* JADX INFO: renamed from: g */
    private C21158ye f148872g;

    public C21050ue(Context context) {
        super(context, null);
        this.f148871f = new C21158ye(f148869h.m133435b());
        this.f148872g = new C21158ye(f148870i.m133435b());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20969re
    /* JADX INFO: renamed from: d */
    protected String mo132805d() {
        return "_migrationpreferences";
    }

    /* JADX INFO: renamed from: f */
    public int m133113f() {
        return this.f148572b.getInt(this.f148871f.m133433a(), -1);
    }

    /* JADX INFO: renamed from: g */
    public C21050ue m133114g() {
        m132882a(this.f148872g.m133433a());
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public C21050ue m133115h() {
        m132882a(this.f148871f.m133433a());
        return this;
    }
}
