package com.yandex.metrica.impl.p356ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ve */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class C21077ve extends AbstractC20969re {

    /* JADX INFO: renamed from: g */
    private static final C21158ye f148970g = new C21158ye("PREF_KEY_OFFSET", null);

    /* JADX INFO: renamed from: f */
    private C21158ye f148971f;

    public C21077ve(Context context, String str) {
        super(context, str);
        this.f148971f = new C21158ye(f148970g.m133435b(), null);
    }

    /* JADX INFO: renamed from: a */
    public long m133169a(int i3) {
        return this.f148572b.getLong(this.f148971f.m133433a(), i3);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20969re
    /* JADX INFO: renamed from: d */
    protected String mo132805d() {
        return "_servertimeoffset";
    }

    /* JADX INFO: renamed from: f */
    public void m133170f() {
        m132882a(this.f148971f.m133433a()).m132884b();
    }
}
