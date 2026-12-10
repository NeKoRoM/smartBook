package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.se */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class C20996se extends AbstractC20969re {

    /* JADX INFO: renamed from: l */
    private static final C21158ye f148626l = new C21158ye(IronSourceConstants.TYPE_UUID, null);

    /* JADX INFO: renamed from: m */
    private static final C21158ye f148627m = new C21158ye("DEVICEID_3", null);

    /* JADX INFO: renamed from: n */
    private static final C21158ye f148628n = new C21158ye("AD_URL_GET", null);

    /* JADX INFO: renamed from: o */
    private static final C21158ye f148629o = new C21158ye("AD_URL_REPORT", null);

    /* JADX INFO: renamed from: p */
    private static final C21158ye f148630p = new C21158ye("HOST_URL", null);

    /* JADX INFO: renamed from: q */
    private static final C21158ye f148631q = new C21158ye("SERVER_TIME_OFFSET", null);

    /* JADX INFO: renamed from: r */
    private static final C21158ye f148632r = new C21158ye("CLIDS", null);

    /* JADX INFO: renamed from: f */
    private C21158ye f148633f;

    /* JADX INFO: renamed from: g */
    private C21158ye f148634g;

    /* JADX INFO: renamed from: h */
    private C21158ye f148635h;

    /* JADX INFO: renamed from: i */
    private C21158ye f148636i;

    /* JADX INFO: renamed from: j */
    private C21158ye f148637j;

    /* JADX INFO: renamed from: k */
    private C21158ye f148638k;

    public C20996se(Context context) {
        super(context, null);
        this.f148633f = new C21158ye(f148626l.m133435b());
        this.f148634g = new C21158ye(f148627m.m133435b());
        this.f148635h = new C21158ye(f148628n.m133435b());
        this.f148636i = new C21158ye(f148629o.m133435b());
        new C21158ye(f148630p.m133435b());
        this.f148637j = new C21158ye(f148631q.m133435b());
        this.f148638k = new C21158ye(f148632r.m133435b());
    }

    /* JADX INFO: renamed from: a */
    public long m132918a(long j3) {
        return this.f148572b.getLong(this.f148637j.m133435b(), j3);
    }

    /* JADX INFO: renamed from: b */
    public String m132919b(String str) {
        return this.f148572b.getString(this.f148635h.m133433a(), null);
    }

    /* JADX INFO: renamed from: c */
    public String m132920c(String str) {
        return this.f148572b.getString(this.f148636i.m133433a(), null);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20969re
    /* JADX INFO: renamed from: d */
    protected String mo132805d() {
        return "_startupinfopreferences";
    }

    /* JADX INFO: renamed from: d */
    public String m132921d(String str) {
        return this.f148572b.getString(this.f148638k.m133433a(), null);
    }

    /* JADX INFO: renamed from: e */
    public String m132922e(String str) {
        return this.f148572b.getString(this.f148634g.m133433a(), null);
    }

    /* JADX INFO: renamed from: f */
    public C20996se m132923f() {
        return (C20996se) m132886e();
    }

    /* JADX INFO: renamed from: f */
    public String m132924f(String str) {
        return this.f148572b.getString(this.f148633f.m133433a(), null);
    }

    /* JADX INFO: renamed from: g */
    public Map<String, ?> m132925g() {
        return this.f148572b.getAll();
    }
}
