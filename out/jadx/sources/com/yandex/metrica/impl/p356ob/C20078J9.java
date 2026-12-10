package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J9 */
/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class C20078J9 extends AbstractC20028H9 {

    /* JADX INFO: renamed from: c */
    private C21158ye f145483c;

    /* JADX INFO: renamed from: d */
    private C21158ye f145484d;

    /* JADX INFO: renamed from: e */
    private C21158ye f145485e;

    /* JADX INFO: renamed from: f */
    private C21158ye f145486f;

    /* JADX INFO: renamed from: g */
    private C21158ye f145487g;

    /* JADX INFO: renamed from: h */
    @Deprecated
    private C21158ye f145488h;

    /* JADX INFO: renamed from: i */
    private C21158ye f145489i;

    /* JADX INFO: renamed from: j */
    @Deprecated
    private C21158ye f145490j;

    /* JADX INFO: renamed from: k */
    private C21158ye f145491k;

    /* JADX INFO: renamed from: l */
    private C21158ye f145492l;

    /* JADX INFO: renamed from: m */
    private C21158ye f145493m;

    /* JADX INFO: renamed from: n */
    private C21158ye f145494n;

    /* JADX INFO: renamed from: o */
    private C21158ye f145495o;

    /* JADX INFO: renamed from: p */
    private C21158ye f145496p;

    /* JADX INFO: renamed from: q */
    private C21158ye f145497q;

    /* JADX INFO: renamed from: r */
    private C21158ye f145498r;

    /* JADX INFO: renamed from: s */
    private C21158ye f145499s;

    /* JADX INFO: renamed from: t */
    private C21158ye f145500t;

    /* JADX INFO: renamed from: u */
    private C21158ye f145501u;

    /* JADX INFO: renamed from: v */
    private C21158ye f145502v;

    /* JADX INFO: renamed from: w */
    static final C21158ye f145479w = new C21158ye("PREF_KEY_UID_", null);

    /* JADX INFO: renamed from: x */
    private static final C21158ye f145480x = new C21158ye("PREF_KEY_HOST_URL_", null);

    /* JADX INFO: renamed from: y */
    private static final C21158ye f145481y = new C21158ye("PREF_KEY_HOST_URLS_FROM_STARTUP", null);

    /* JADX INFO: renamed from: z */
    private static final C21158ye f145482z = new C21158ye("PREF_KEY_HOST_URLS_FROM_CLIENT", null);

    /* JADX INFO: renamed from: A */
    @Deprecated
    private static final C21158ye f145462A = new C21158ye("PREF_KEY_REPORT_URL_", null);

    /* JADX INFO: renamed from: B */
    private static final C21158ye f145463B = new C21158ye("PREF_KEY_REPORT_URLS_", null);

    /* JADX INFO: renamed from: C */
    @Deprecated
    private static final C21158ye f145464C = new C21158ye("PREF_L_URL", null);

    /* JADX INFO: renamed from: D */
    private static final C21158ye f145465D = new C21158ye("PREF_L_URLS", null);

    /* JADX INFO: renamed from: E */
    private static final C21158ye f145466E = new C21158ye("PREF_KEY_GET_AD_URL", null);

    /* JADX INFO: renamed from: F */
    private static final C21158ye f145467F = new C21158ye("PREF_KEY_REPORT_AD_URL", null);

    /* JADX INFO: renamed from: G */
    private static final C21158ye f145468G = new C21158ye("PREF_KEY_STARTUP_OBTAIN_TIME_", null);

    /* JADX INFO: renamed from: H */
    private static final C21158ye f145469H = new C21158ye("PREF_KEY_STARTUP_ENCODED_CLIDS_", null);

    /* JADX INFO: renamed from: I */
    static final C21158ye f145470I = new C21158ye("PREF_KEY_DEVICE_ID_", null);

    /* JADX INFO: renamed from: J */
    private static final C21158ye f145471J = new C21158ye("STARTUP_CLIDS_MATCH_WITH_APP_CLIDS_", null);

    /* JADX INFO: renamed from: K */
    @Deprecated
    private static final C21158ye f145472K = new C21158ye("PREF_KEY_PINNING_UPDATE_URL", null);

    /* JADX INFO: renamed from: L */
    private static final C21158ye f145473L = new C21158ye("PREF_KEY_EASY_COLLECTING_ENABLED_", null);

    /* JADX INFO: renamed from: M */
    private static final C21158ye f145474M = new C21158ye("PREF_KEY_COLLECTING_PACKAGE_INFO_ENABLED_", null);

    /* JADX INFO: renamed from: N */
    private static final C21158ye f145475N = new C21158ye("PREF_KEY_PERMISSIONS_COLLECTING_ENABLED_", null);

    /* JADX INFO: renamed from: O */
    private static final C21158ye f145476O = new C21158ye("PREF_KEY_FEATURES_COLLECTING_ENABLED_", null);

    /* JADX INFO: renamed from: P */
    private static final C21158ye f145477P = new C21158ye("SOCKET_CONFIG_", null);

    /* JADX INFO: renamed from: Q */
    private static final C21158ye f145478Q = new C21158ye("LAST_STARTUP_REQUEST_CLIDS", null);

    public C20078J9(InterfaceC21179z8 interfaceC21179z8, String str) {
        super(interfaceC21179z8, str);
        this.f145483c = new C21158ye(f145470I.m133435b());
        this.f145484d = m130432c(f145479w.m133435b());
        this.f145485e = m130432c(f145480x.m133435b());
        this.f145486f = m130432c(f145481y.m133435b());
        this.f145487g = m130432c(f145482z.m133435b());
        this.f145488h = m130432c(f145462A.m133435b());
        this.f145489i = m130432c(f145463B.m133435b());
        this.f145490j = m130432c(f145464C.m133435b());
        this.f145491k = m130432c(f145465D.m133435b());
        this.f145492l = m130432c(f145466E.m133435b());
        this.f145493m = m130432c(f145467F.m133435b());
        this.f145494n = m130432c(f145468G.m133435b());
        this.f145495o = m130432c(f145469H.m133435b());
        this.f145496p = m130432c(f145471J.m133435b());
        this.f145497q = m130432c(f145473L.m133435b());
        this.f145498r = m130432c(f145474M.m133435b());
        this.f145499s = m130432c(f145475N.m133435b());
        this.f145500t = m130432c(f145476O.m133435b());
        this.f145502v = m130432c(f145478Q.m133435b());
        this.f145501u = m130432c(f145477P.m133435b());
    }

    /* JADX INFO: renamed from: a */
    public C20078J9 m130598a(List<String> list) {
        return (C20078J9) m130428b(this.f145491k.m133433a(), C21166ym.m133493c(list));
    }

    /* JADX INFO: renamed from: a */
    public C20078J9 m130599a(boolean z2) {
        return (C20078J9) m130430b(this.f145496p.m133433a(), z2);
    }

    /* JADX INFO: renamed from: b */
    public C20078J9 m130600b(long j3) {
        return (C20078J9) m130427b(this.f145494n.m133433a(), j3);
    }

    /* JADX INFO: renamed from: b */
    public C20078J9 m130601b(List<String> list) {
        return (C20078J9) m130428b(this.f145489i.m133433a(), C21166ym.m133493c(list));
    }

    /* JADX INFO: renamed from: e */
    public void m130602e() {
        m130436e(f145472K.m133433a());
        m130436e(this.f145483c.m133433a());
        m130436e(this.f145492l.m133433a());
        m130436e(this.f145498r.m133433a());
        m130436e(this.f145497q.m133433a());
        m130436e(this.f145495o.m133433a());
        m130436e(this.f145500t.m133433a());
        m130436e(this.f145485e.m133433a());
        m130436e(this.f145487g.m133433a());
        m130436e(this.f145486f.m133433a());
        m130436e(this.f145502v.m133433a());
        m130436e(this.f145490j.m133433a());
        m130436e(this.f145491k.m133433a());
        m130436e(this.f145494n.m133433a());
        m130436e(this.f145499s.m133433a());
        m130436e(this.f145493m.m133433a());
        m130436e(this.f145488h.m133433a());
        m130436e(this.f145489i.m133433a());
        m130436e(this.f145501u.m133433a());
        m130436e(this.f145496p.m133433a());
        m130436e(this.f145484d.m133433a());
        m130436e(m130432c(new C21158ye("PREF_KEY_DISTRIBUTION_REFERRER_", null).m133435b()).m133433a());
        m130433c();
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: f */
    public C20286Ri m130603f() {
        C20286Ri.b bVar;
        C20286Ri.b bVar2;
        C19962Ei c19962Ei;
        C20286Ri.b bVarM131251j = new C20286Ri.b(new C21000si(new C21000si.a().m132971d(m130425a(this.f145497q.m133433a(), C21000si.b.f148717b)).m132980m(m130425a(this.f145498r.m133433a(), C21000si.b.f148718c)).m132981n(m130425a(this.f145499s.m133433a(), C21000si.b.f148719d)).m132973f(m130425a(this.f145500t.m133433a(), C21000si.b.f148720e)))).m131254l(m130434d(this.f145484d.m133433a())).m131237c(C21166ym.m133495c(m130434d(this.f145486f.m133433a()))).m131232b(C21166ym.m133495c(m130434d(this.f145487g.m133433a()))).m131243f(m130434d(this.f145495o.m133433a())).m131250i(C21166ym.m133495c(m130434d(this.f145489i.m133433a()))).m131242e(C21166ym.m133495c(m130434d(this.f145491k.m133433a()))).m131245g(m130434d(this.f145492l.m133433a())).m131251j(m130434d(this.f145493m.m133433a()));
        String strM130434d = m130434d(this.f145501u.m133433a());
        try {
            if (TextUtils.isEmpty(strM130434d)) {
                bVar2 = bVarM131251j;
                c19962Ei = null;
            } else {
                JSONObject jSONObject = new JSONObject(strM130434d);
                C20782kg.p pVar = new C20782kg.p();
                long j3 = jSONObject.getLong("seconds_to_live");
                String string = jSONObject.getString("token");
                JSONArray jSONArray = jSONObject.getJSONArray("ports");
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    arrayList.add(Integer.valueOf(jSONArray.getInt(i3)));
                }
                bVar = bVarM131251j;
                try {
                    c19962Ei = new C19962Ei(j3, string, arrayList, new ArrayList(), jSONObject.getLong("first_delay_seconds"), jSONObject.getInt("launch_delay_seconds"), jSONObject.optLong("open_event_interval_seconds", pVar.f148040h), pVar.f148041i, pVar.f148042j, pVar.f148043k);
                    bVar2 = bVar;
                } catch (Throwable unused) {
                    bVar2 = bVar;
                    c19962Ei = null;
                }
            }
        } catch (Throwable unused2) {
            bVar = bVarM131251j;
        }
        return bVar2.m131211a(c19962Ei).m131249i(m130434d(this.f145502v.m133433a())).m131238c(m130425a(this.f145496p.m133433a(), true)).m131234c(m130422a(this.f145494n.m133433a(), -1L)).m131228a();
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public String m130604f(String str) {
        return m130423a(this.f145490j.m133433a(), (String) null);
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public String m130605g(String str) {
        return m130423a(this.f145488h.m133433a(), (String) null);
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public C20078J9 m130606h(String str) {
        return (C20078J9) m130428b(this.f145483c.m133433a(), str);
    }

    /* JADX INFO: renamed from: i */
    public C20078J9 m130607i(String str) {
        return (C20078J9) m130428b(this.f145495o.m133433a(), str);
    }

    /* JADX INFO: renamed from: j */
    public C20078J9 m130608j(String str) {
        return (C20078J9) m130428b(this.f145492l.m133433a(), str);
    }

    /* JADX INFO: renamed from: k */
    public C20078J9 m130609k(String str) {
        return (C20078J9) m130428b(this.f145485e.m133433a(), str);
    }

    /* JADX INFO: renamed from: l */
    public C20078J9 m130610l(String str) {
        return (C20078J9) m130428b(this.f145493m.m133433a(), str);
    }

    @Deprecated
    /* JADX INFO: renamed from: m */
    public C20078J9 m130611m(String str) {
        return (C20078J9) m130428b(this.f145488h.m133433a(), str);
    }

    /* JADX INFO: renamed from: n */
    public C20078J9 m130612n(String str) {
        return (C20078J9) m130428b(this.f145484d.m133433a(), str);
    }
}
