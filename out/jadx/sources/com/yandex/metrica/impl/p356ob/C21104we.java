package com.yandex.metrica.impl.p356ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.we */
/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class C21104we extends AbstractC20969re {

    /* JADX INFO: renamed from: f */
    private C21158ye f149149f;

    /* JADX INFO: renamed from: g */
    private C21158ye f149150g;

    /* JADX INFO: renamed from: h */
    private C21158ye f149151h;

    /* JADX INFO: renamed from: i */
    private C21158ye f149152i;

    /* JADX INFO: renamed from: j */
    private C21158ye f149153j;

    /* JADX INFO: renamed from: k */
    private C21158ye f149154k;

    /* JADX INFO: renamed from: l */
    private C21158ye f149155l;

    /* JADX INFO: renamed from: m */
    private C21158ye f149156m;

    /* JADX INFO: renamed from: n */
    private C21158ye f149157n;

    /* JADX INFO: renamed from: o */
    private C21158ye f149158o;

    /* JADX INFO: renamed from: p */
    static final C21158ye f149138p = new C21158ye("PREF_KEY_DEVICE_ID_", null);

    /* JADX INFO: renamed from: q */
    static final C21158ye f149139q = new C21158ye("PREF_KEY_UID_", null);

    /* JADX INFO: renamed from: r */
    private static final C21158ye f149140r = new C21158ye("PREF_KEY_HOST_URL_", null);

    /* JADX INFO: renamed from: s */
    private static final C21158ye f149141s = new C21158ye("PREF_KEY_REPORT_URL_", null);

    /* JADX INFO: renamed from: t */
    private static final C21158ye f149142t = new C21158ye("PREF_KEY_GET_AD_URL", null);

    /* JADX INFO: renamed from: u */
    private static final C21158ye f149143u = new C21158ye("PREF_KEY_REPORT_AD_URL", null);

    /* JADX INFO: renamed from: v */
    private static final C21158ye f149144v = new C21158ye("PREF_KEY_STARTUP_OBTAIN_TIME_", null);

    /* JADX INFO: renamed from: w */
    private static final C21158ye f149145w = new C21158ye("PREF_KEY_STARTUP_ENCODED_CLIDS_", null);

    /* JADX INFO: renamed from: x */
    private static final C21158ye f149146x = new C21158ye("PREF_KEY_DISTRIBUTION_REFERRER_", null);

    /* JADX INFO: renamed from: y */
    static final C21158ye f149147y = new C21158ye("STARTUP_CLIDS_MATCH_WITH_APP_CLIDS_", null);

    /* JADX INFO: renamed from: z */
    static final C21158ye f149148z = new C21158ye("PREF_KEY_PINNING_UPDATE_URL", null);

    /* JADX INFO: renamed from: A */
    private static final C21158ye f149137A = new C21158ye("PREF_KEY_EASY_COLLECTING_ENABLED_", null);

    public C21104we(Context context) {
        this(context, null);
    }

    public C21104we(Context context, String str) {
        super(context, str);
        this.f149149f = new C21158ye(f149138p.m133435b());
        this.f149150g = new C21158ye(f149139q.m133435b(), m132885c());
        this.f149151h = new C21158ye(f149140r.m133435b(), m132885c());
        this.f149152i = new C21158ye(f149141s.m133435b(), m132885c());
        this.f149153j = new C21158ye(f149142t.m133435b(), m132885c());
        this.f149154k = new C21158ye(f149143u.m133435b(), m132885c());
        this.f149155l = new C21158ye(f149144v.m133435b(), m132885c());
        this.f149156m = new C21158ye(f149145w.m133435b(), m132885c());
        this.f149157n = new C21158ye(f149146x.m133435b(), m132885c());
        this.f149158o = new C21158ye(f149137A.m133435b(), m132885c());
    }

    /* JADX INFO: renamed from: b */
    public static void m133328b(Context context) {
        C20711i.m132246a(context, "_startupserviceinfopreferences").edit().remove(f149138p.m133435b()).apply();
    }

    /* JADX INFO: renamed from: a */
    public long m133329a(long j3) {
        return this.f148572b.getLong(this.f149155l.m133433a(), j3);
    }

    /* JADX INFO: renamed from: b */
    public String m133330b(String str) {
        return this.f148572b.getString(this.f149149f.m133433a(), null);
    }

    /* JADX INFO: renamed from: c */
    public String m133331c(String str) {
        return this.f148572b.getString(this.f149156m.m133433a(), null);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20969re
    /* JADX INFO: renamed from: d */
    protected String mo132805d() {
        return "_startupserviceinfopreferences";
    }

    /* JADX INFO: renamed from: d */
    public String m133332d(String str) {
        return this.f148572b.getString(this.f149153j.m133433a(), null);
    }

    /* JADX INFO: renamed from: e */
    public String m133333e(String str) {
        return this.f148572b.getString(this.f149151h.m133433a(), null);
    }

    /* JADX INFO: renamed from: f */
    public String m133334f(String str) {
        return this.f148572b.getString(this.f149154k.m133433a(), null);
    }

    /* JADX INFO: renamed from: f */
    public void m133335f() {
        m132882a(this.f149149f.m133433a()).m132882a(this.f149150g.m133433a()).m132882a(this.f149151h.m133433a()).m132882a(this.f149152i.m133433a()).m132882a(this.f149153j.m133433a()).m132882a(this.f149154k.m133433a()).m132882a(this.f149155l.m133433a()).m132882a(this.f149158o.m133433a()).m132882a(this.f149156m.m133433a()).m132882a(this.f149157n.m133435b()).m132882a(f149147y.m133435b()).m132882a(f149148z.m133435b()).m132884b();
    }

    /* JADX INFO: renamed from: g */
    public String m133336g(String str) {
        return this.f148572b.getString(this.f149152i.m133433a(), null);
    }

    /* JADX INFO: renamed from: h */
    public String m133337h(String str) {
        return this.f148572b.getString(this.f149150g.m133433a(), null);
    }

    /* JADX INFO: renamed from: i */
    public C21104we m133338i(String str) {
        return (C21104we) m132883a(this.f149149f.m133433a(), str);
    }

    /* JADX INFO: renamed from: j */
    public C21104we m133339j(String str) {
        return (C21104we) m132883a(this.f149150g.m133433a(), str);
    }
}
