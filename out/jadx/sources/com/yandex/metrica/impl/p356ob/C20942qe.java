package com.yandex.metrica.impl.p356ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qe */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class C20942qe extends AbstractC20969re {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f148498j = 0;

    /* JADX INFO: renamed from: f */
    private final C21158ye f148499f;

    /* JADX INFO: renamed from: g */
    private final C21158ye f148500g;

    /* JADX INFO: renamed from: h */
    private final C21158ye f148501h;

    /* JADX INFO: renamed from: i */
    private final C21158ye f148502i;

    public C20942qe(Context context, String str) {
        super(context, str);
        this.f148499f = new C21158ye("init_event_pref_key", m132885c());
        this.f148500g = new C21158ye("init_event_pref_key");
        this.f148501h = new C21158ye("first_event_pref_key", m132885c());
        this.f148502i = new C21158ye("fitst_event_description_key", m132885c());
    }

    /* JADX INFO: renamed from: a */
    private void m132802a(C21158ye c21158ye) {
        this.f148572b.edit().remove(c21158ye.m133433a()).apply();
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public String m132803b(String str) {
        return this.f148572b.getString(this.f148500g.m133433a(), null);
    }

    /* JADX INFO: renamed from: c */
    public String m132804c(String str) {
        return this.f148572b.getString(this.f148501h.m133433a(), null);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20969re
    /* JADX INFO: renamed from: d */
    protected String mo132805d() {
        return "_initpreferences";
    }

    /* JADX INFO: renamed from: d */
    public String m132806d(String str) {
        return this.f148572b.getString(this.f148499f.m133433a(), null);
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public void m132807f() {
        m132802a(this.f148500g);
    }

    /* JADX INFO: renamed from: g */
    public void m132808g() {
        m132802a(this.f148502i);
    }

    /* JADX INFO: renamed from: h */
    public void m132809h() {
        m132802a(this.f148501h);
    }

    /* JADX INFO: renamed from: i */
    public void m132810i() {
        m132802a(this.f148499f);
    }

    /* JADX INFO: renamed from: j */
    public void m132811j() {
        m132883a(this.f148499f.m133433a(), "DONE").m132884b();
    }
}
