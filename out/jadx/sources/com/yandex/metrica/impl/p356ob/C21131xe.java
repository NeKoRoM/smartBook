package com.yandex.metrica.impl.p356ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xe */
/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class C21131xe extends AbstractC20969re {

    /* JADX INFO: renamed from: f */
    private C21158ye f149206f;

    public C21131xe(Context context, String str) {
        super(context, null);
        this.f149206f = new C21158ye("LOCATION_TRACKING_ENABLED");
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20969re
    /* JADX INFO: renamed from: d */
    protected String mo132805d() {
        return "_serviceproviderspreferences";
    }

    /* JADX INFO: renamed from: f */
    public boolean m133378f() {
        return this.f148572b.getBoolean(this.f149206f.m133433a(), false);
    }

    /* JADX INFO: renamed from: g */
    public void m133379g() {
        m132882a(this.f149206f.m133433a()).m132884b();
    }
}
