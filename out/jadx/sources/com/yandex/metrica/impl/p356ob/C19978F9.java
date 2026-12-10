package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.F9 */
/* JADX INFO: loaded from: classes5.dex */
public class C19978F9 extends AbstractC20028H9 {

    /* JADX INFO: renamed from: A */
    static final C21158ye f145140A;

    /* JADX INFO: renamed from: B */
    static final C21158ye f145141B;

    /* JADX INFO: renamed from: C */
    static final C21158ye f145142C;

    /* JADX INFO: renamed from: D */
    static final C21158ye f145143D;

    /* JADX INFO: renamed from: E */
    static final C21158ye f145144E;

    /* JADX INFO: renamed from: F */
    static final C21158ye f145145F;

    /* JADX INFO: renamed from: G */
    static final C21158ye f145146G;

    /* JADX INFO: renamed from: c */
    @Deprecated
    static final C21158ye f145147c = new C21158ye(IronSourceConstants.TYPE_UUID, null);

    /* JADX INFO: renamed from: d */
    static final C21158ye f145148d = new C21158ye("UUID_RESULT", null);

    /* JADX INFO: renamed from: e */
    @Deprecated
    static final C21158ye f145149e = new C21158ye("DEVICE_ID", null);

    /* JADX INFO: renamed from: f */
    static final C21158ye f145150f = new C21158ye("DEVICE_ID_RESULT", null);

    /* JADX INFO: renamed from: g */
    @Deprecated
    static final C21158ye f145151g = new C21158ye("DEVICE_ID_HASH", null);

    /* JADX INFO: renamed from: h */
    static final C21158ye f145152h = new C21158ye("DEVICE_ID_HASH_RESULT", null);

    /* JADX INFO: renamed from: i */
    @Deprecated
    static final C21158ye f145153i = new C21158ye("AD_URL_GET", null);

    /* JADX INFO: renamed from: j */
    static final C21158ye f145154j = new C21158ye("AD_URL_GET_RESULT", null);

    /* JADX INFO: renamed from: k */
    @Deprecated
    static final C21158ye f145155k = new C21158ye("AD_URL_REPORT", null);

    /* JADX INFO: renamed from: l */
    static final C21158ye f145156l = new C21158ye("AD_URL_REPORT_RESULT", null);

    /* JADX INFO: renamed from: m */
    static final C21158ye f145157m = new C21158ye("CUSTOM_HOSTS", null);

    /* JADX INFO: renamed from: n */
    static final C21158ye f145158n = new C21158ye("SERVER_TIME_OFFSET", null);

    /* JADX INFO: renamed from: o */
    @Deprecated
    static final C21158ye f145159o = new C21158ye("CLIDS", null);

    /* JADX INFO: renamed from: p */
    static final C21158ye f145160p = new C21158ye("RESPONSE_CLIDS_RESULT", null);

    /* JADX INFO: renamed from: q */
    static final C21158ye f145161q = new C21158ye("CUSTOM_SDK_HOSTS", null);

    /* JADX INFO: renamed from: r */
    static final C21158ye f145162r = new C21158ye("CLIENT_CLIDS", null);

    /* JADX INFO: renamed from: s */
    static final C21158ye f145163s = new C21158ye("DEFERRED_DEEP_LINK_WAS_CHECKED", null);

    /* JADX INFO: renamed from: t */
    static final C21158ye f145164t;

    /* JADX INFO: renamed from: u */
    static final C21158ye f145165u;

    /* JADX INFO: renamed from: v */
    static final C21158ye f145166v;

    /* JADX INFO: renamed from: w */
    static final C21158ye f145167w;

    /* JADX INFO: renamed from: x */
    static final C21158ye f145168x;

    /* JADX INFO: renamed from: y */
    static final C21158ye f145169y;

    /* JADX INFO: renamed from: z */
    static final C21158ye f145170z;

    static {
        new C21158ye("DEPRECATED_NATIVE_CRASHES_CHECKED", null);
        f145164t = new C21158ye("API_LEVEL", null);
        f145165u = new C21158ye("ADS_REQUESTED_CONTEXT", null);
        f145166v = new C21158ye("CONTEXT_HISTORY", null);
        f145167w = new C21158ye("ACCESS_CONFIG", null);
        f145168x = new C21158ye("DIAGNOSTICS_CONFIGS_HOLDER", null);
        f145169y = new C21158ye("NEXT_STARTUP_TIME", null);
        f145170z = new C21158ye("LAST_UI_CONTEXT_ID", null);
        f145140A = new C21158ye(IronSourceConstants.TYPE_GAID, null);
        f145141B = new C21158ye("HOAID", null);
        f145142C = new C21158ye("YANDEX_ADV_ID", null);
        f145143D = new C21158ye("CLIENT_CLIDS_CHANGED_AFTER_LAST_IDENTIFIERS_UPDATE", null);
        f145144E = new C21158ye("SCREEN_INFO", null);
        f145145F = new C21158ye("SCREEN_SIZE_CHECKED_BY_DEPRECATED", null);
        f145146G = new C21158ye("FEATURES", null);
    }

    public C19978F9(InterfaceC21179z8 interfaceC21179z8) {
        super(interfaceC21179z8);
    }

    /* JADX INFO: renamed from: a */
    private C19978F9 m130242a(@NonNull String str, @Nullable C20659g1 c20659g1) {
        String string;
        if (c20659g1 != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ID", c20659g1.f147420a).put("STATUS", c20659g1.f147421b.m131992a()).put("ERROR_EXPLANATION", c20659g1.f147422c);
                } catch (Throwable unused) {
                }
                string = jSONObject.toString();
            } catch (Throwable unused2) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            m130428b(str, string);
        }
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    private C20659g1 m130243h(@NonNull String str) {
        C20659g1 c20659g1;
        try {
            String strM130423a = m130423a(str, (String) null);
            if (strM130423a != null) {
                JSONObject jSONObject = new JSONObject(strM130423a);
                c20659g1 = new C20659g1(C21166ym.m133499e(jSONObject, "ID"), EnumC20605e1.m131991a(C21166ym.m133499e(jSONObject, "STATUS")), C21166ym.m133499e(jSONObject, "ERROR_EXPLANATION"));
            } else {
                c20659g1 = null;
            }
        } catch (Throwable unused) {
        }
        return c20659g1 == null ? new C20659g1(null, EnumC20605e1.UNKNOWN, "no identifier in preferences") : c20659g1;
    }

    /* JADX INFO: renamed from: a */
    public C19978F9 m130244a(@Nullable C20065Il c20065Il) {
        String string;
        if (c20065Il != null) {
            try {
                string = C21166ym.m133476a(c20065Il).toString();
            } catch (Throwable unused) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            m130428b(f145167w.m133433a(), string);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C19978F9 m130245a(@NonNull C20428Xa c20428Xa) {
        return (C19978F9) m130428b(f145168x.m133433a(), C21166ym.m133480a(c20428Xa).toString());
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C19978F9 m130246a(@Nullable C20659g1 c20659g1) {
        return m130242a(f145154j.m133433a(), c20659g1);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C19978F9 m130247a(@NonNull C21135xi c21135xi) {
        String strM133433a = f145146G.m133433a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("libSslEnabled", c21135xi.m133388b()).put("STATUS", c21135xi.m133389c().m131992a()).putOpt("ERROR_EXPLANATION", c21135xi.m133387a());
        } catch (Throwable unused) {
        }
        return (C19978F9) m130428b(strM133433a, jSONObject.toString());
    }

    /* JADX INFO: renamed from: a */
    public C19978F9 m130248a(@NonNull List<String> list) {
        return (C19978F9) m130429b(f145166v.m133433a(), list);
    }

    /* JADX INFO: renamed from: a */
    public void m130249a(@Nullable C21092w2 c21092w2) {
        m130428b(f145144E.m133433a(), C21166ym.m133470a(c21092w2));
    }

    /* JADX INFO: renamed from: a */
    public boolean m130250a(boolean z2) {
        return m130425a(f145165u.m133433a(), z2);
    }

    /* JADX INFO: renamed from: b */
    public long m130251b(long j3) {
        return m130422a(f145164t.m133433a(), j3);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C19978F9 m130252b(@Nullable C20659g1 c20659g1) {
        return m130242a(f145156l.m133433a(), c20659g1);
    }

    /* JADX INFO: renamed from: b */
    public C19978F9 m130253b(List<String> list) {
        return (C19978F9) m130428b(f145157m.m133433a(), C21166ym.m133493c(list));
    }

    /* JADX INFO: renamed from: b */
    public boolean m130254b(boolean z2) {
        return m130425a(f145143D.m133433a(), z2);
    }

    /* JADX INFO: renamed from: c */
    public long m130255c(long j3) {
        return m130422a(f145170z.m133433a(), j3);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C19978F9 m130256c(@Nullable C20659g1 c20659g1) {
        return m130242a(f145161q.m133433a(), c20659g1);
    }

    /* JADX INFO: renamed from: c */
    public C19978F9 m130257c(boolean z2) {
        return (C19978F9) m130430b(f145165u.m133433a(), z2);
    }

    /* JADX INFO: renamed from: d */
    public long m130258d(long j3) {
        return m130422a(f145158n.m133435b(), j3);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C19978F9 m130259d(@Nullable C20659g1 c20659g1) {
        return m130242a(f145152h.m133433a(), c20659g1);
    }

    /* JADX INFO: renamed from: d */
    public C19978F9 m130260d(boolean z2) {
        return (C19978F9) m130430b(f145143D.m133433a(), z2);
    }

    /* JADX INFO: renamed from: e */
    public C19978F9 m130261e(long j3) {
        return (C19978F9) m130427b(f145164t.m133433a(), j3);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C19978F9 m130262e(@Nullable C20659g1 c20659g1) {
        return m130242a(f145150f.m133433a(), c20659g1);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C20659g1 m130263e() {
        return m130243h(f145154j.m133433a());
    }

    /* JADX INFO: renamed from: f */
    public C19978F9 m130264f(long j3) {
        return (C19978F9) m130427b(f145170z.m133433a(), j3);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C19978F9 m130265f(@Nullable C20659g1 c20659g1) {
        return m130242a(f145140A.m133433a(), c20659g1);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C20659g1 m130266f() {
        return m130243h(f145156l.m133433a());
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public String m130267f(String str) {
        return m130423a(f145153i.m133433a(), (String) null);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public C19978F9 m130268g(long j3) {
        return (C19978F9) m130427b(f145169y.m133433a(), j3);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public C19978F9 m130269g(@Nullable C20659g1 c20659g1) {
        return m130242a(f145141B.m133433a(), c20659g1);
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public String m130270g(String str) {
        return m130423a(f145155k.m133433a(), (String) null);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public List<String> m130271g() {
        LinkedList linkedList = new LinkedList();
        List<String> listM130424a = m130424a(f145166v.m133433a(), linkedList);
        return listM130424a == null ? linkedList : listM130424a;
    }

    /* JADX INFO: renamed from: h */
    public C19978F9 m130272h(long j3) {
        return (C19978F9) m130427b(f145158n.m133433a(), j3);
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public C19978F9 m130273h(@Nullable C20659g1 c20659g1) {
        return m130242a(f145160p.m133433a(), c20659g1);
    }

    /* JADX INFO: renamed from: h */
    public List<String> m130274h() {
        String strM130423a = m130423a(f145157m.m133433a(), (String) null);
        if (TextUtils.isEmpty(strM130423a)) {
            return null;
        }
        return C21166ym.m133495c(strM130423a);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C19978F9 m130275i(@Nullable C20659g1 c20659g1) {
        return m130242a(f145148d.m133433a(), c20659g1);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C20659g1 m130276i() {
        return m130243h(f145161q.m133433a());
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public String m130277i(String str) {
        return m130423a(f145159o.m133433a(), (String) null);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public C19978F9 m130278j(@Nullable C20659g1 c20659g1) {
        return m130242a(f145142C.m133433a(), c20659g1);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public C20659g1 m130279j() {
        return m130243h(f145152h.m133433a());
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public String m130280j(@Nullable String str) {
        return m130423a(f145162r.m133433a(), (String) null);
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public C20659g1 m130281k() {
        return m130243h(f145150f.m133433a());
    }

    @Deprecated
    /* JADX INFO: renamed from: k */
    public String m130282k(String str) {
        return m130423a(f145149e.m133433a(), (String) null);
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public C20428Xa m130283l() {
        C20428Xa c20428XaM133466a = null;
        try {
            String strM130423a = m130423a(f145168x.m133433a(), (String) null);
            if (strM130423a != null) {
                c20428XaM133466a = C21166ym.m133466a(new JSONObject(strM130423a));
            }
        } catch (Throwable unused) {
        }
        return c20428XaM133466a == null ? new C20428Xa() : c20428XaM133466a;
    }

    @Deprecated
    /* JADX INFO: renamed from: l */
    public String m130284l(String str) {
        return m130423a(f145151g.m133433a(), (String) null);
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public C21135xi m130285m() {
        String strM130423a = m130423a(f145146G.m133433a(), (String) null);
        try {
            if (!TextUtils.isEmpty(strM130423a)) {
                JSONObject jSONObject = new JSONObject(strM130423a);
                return new C21135xi(C21166ym.m133483b(jSONObject, "libSslEnabled"), EnumC20605e1.m131991a(C21166ym.m133499e(jSONObject, "STATUS")), C21166ym.m133499e(jSONObject, "ERROR_EXPLANATION"));
            }
        } catch (Throwable unused) {
        }
        return new C21135xi(null, EnumC20605e1.UNKNOWN, null);
    }

    @Deprecated
    /* JADX INFO: renamed from: m */
    public String m130286m(String str) {
        return m130423a(f145147c.m133433a(), (String) null);
    }

    @Deprecated
    /* JADX INFO: renamed from: n */
    public C19978F9 m130287n(String str) {
        return (C19978F9) m130428b(f145153i.m133433a(), str);
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C20659g1 m130288n() {
        return m130243h(f145140A.m133433a());
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    public C19978F9 m130289o(String str) {
        return (C19978F9) m130428b(f145155k.m133433a(), str);
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public C20659g1 m130290o() {
        return m130243h(f145141B.m133433a());
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public long m130291p() {
        return m130422a(f145169y.m133433a(), 0L);
    }

    @Deprecated
    /* JADX INFO: renamed from: p */
    public C19978F9 m130292p(String str) {
        return (C19978F9) m130428b(f145159o.m133433a(), str);
    }

    /* JADX INFO: renamed from: q */
    public C19978F9 m130293q(@Nullable String str) {
        return (C19978F9) m130428b(f145162r.m133433a(), str);
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public C20659g1 m130294q() {
        return m130243h(f145160p.m133433a());
    }

    @Deprecated
    /* JADX INFO: renamed from: r */
    public C19978F9 m130295r(String str) {
        return (C19978F9) m130428b(f145149e.m133433a(), str);
    }

    @Nullable
    /* JADX INFO: renamed from: r */
    public C21092w2 m130296r() {
        return C21166ym.m133502f(m130434d(f145144E.m133433a()));
    }

    @Deprecated
    /* JADX INFO: renamed from: s */
    public C19978F9 m130297s(String str) {
        return (C19978F9) m130428b(f145147c.m133433a(), str);
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public C20065Il m130298s() {
        try {
            String strM130423a = m130423a(f145167w.m133433a(), (String) null);
            if (strM130423a != null) {
                return C21166ym.m133491c(new JSONObject(strM130423a));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public C20659g1 m130299t() {
        return m130243h(f145148d.m133433a());
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public C20659g1 m130300u() {
        return m130243h(f145142C.m133433a());
    }

    /* JADX INFO: renamed from: v */
    public boolean m130301v() {
        return m130425a(f145163s.m133433a(), false);
    }

    /* JADX INFO: renamed from: w */
    public boolean m130302w() {
        return m130425a(f145145F.m133433a(), false);
    }

    /* JADX INFO: renamed from: x */
    public C19978F9 m130303x() {
        return (C19978F9) m130430b(f145163s.m133433a(), true);
    }

    /* JADX INFO: renamed from: y */
    public void m130304y() {
        m130430b(f145145F.m133433a(), true);
    }
}
