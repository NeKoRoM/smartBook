package com.json.sdk.controller;

import com.json.C13582i9;
import com.json.C13832nb;
import com.json.C13979ra;
import com.json.C14066sf;
import com.json.C14170v8;
import com.json.C14187vp;
import com.json.C14251xf;
import com.json.C14325zf;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.d */
/* JADX INFO: loaded from: classes8.dex */
class C14036d {

    /* JADX INFO: renamed from: h */
    static final String f103067h = "controllerSourceData";

    /* JADX INFO: renamed from: i */
    private static final String f103068i = "next_";

    /* JADX INFO: renamed from: j */
    private static final String f103069j = "fallback_";

    /* JADX INFO: renamed from: k */
    private static final String f103070k = "controllerSourceCode";

    /* JADX INFO: renamed from: a */
    private long f103071a;

    /* JADX INFO: renamed from: b */
    private int f103072b;

    /* JADX INFO: renamed from: c */
    private c f103073c;

    /* JADX INFO: renamed from: d */
    private d f103074d = d.NONE;

    /* JADX INFO: renamed from: e */
    private String f103075e;

    /* JADX INFO: renamed from: f */
    private String f103076f;

    /* JADX INFO: renamed from: g */
    private C13979ra f103077g;

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.d$a */
    class a extends JSONObject {
        a() throws JSONException {
            putOpt(C14170v8.a.f103994i, Integer.valueOf(C14036d.this.f103072b));
            putOpt(C14036d.f103070k, Integer.valueOf(C14036d.this.f103074d.m97914a()));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.d$b */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f103079a;

        static {
            int[] iArr = new int[c.values().length];
            f103079a = iArr;
            try {
                iArr[c.FETCH_FROM_SERVER_NO_FALLBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f103079a[c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f103079a[c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.d$c */
    /* JADX INFO: loaded from: classes11.dex */
    public enum c {
        FETCH_FROM_SERVER_NO_FALLBACK,
        FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK,
        FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.d$d */
    /* JADX INFO: loaded from: classes3.dex */
    public enum d {
        NONE(0),
        PREPARED_CONTROLLER_LOADED(1),
        CONTROLLER_FROM_SERVER(2),
        MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(3),
        FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(4),
        FALLBACK_CONTROLLER_RECOVERY(5);


        /* JADX INFO: renamed from: a */
        private int f103091a;

        d(int i3) {
            this.f103091a = i3;
        }

        /* JADX INFO: renamed from: a */
        public int m97914a() {
            return this.f103091a;
        }
    }

    C14036d(JSONObject jSONObject, String str, String str2, C13979ra c13979ra) {
        int iOptInt = jSONObject.optInt(C14170v8.a.f103994i, -1);
        this.f103072b = iOptInt;
        this.f103073c = m97894a(iOptInt);
        this.f103075e = str;
        this.f103076f = str2;
        this.f103077g = c13979ra;
    }

    /* JADX INFO: renamed from: a */
    private c m97894a(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? c.FETCH_FROM_SERVER_NO_FALLBACK : c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL;
        }
        return c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK;
    }

    /* JADX INFO: renamed from: a */
    private void m97895a(d dVar) {
        C14066sf c14066sfM98233a = new C14066sf().m98233a(C13832nb.f102304y, Integer.valueOf(this.f103072b)).m98233a(C13832nb.f102305z, Integer.valueOf(dVar.m97914a()));
        if (this.f103071a > 0) {
            c14066sfM98233a.m98233a(C13832nb.f102260B, Long.valueOf(System.currentTimeMillis() - this.f103071a));
        }
        C14251xf.m98941a(C14187vp.f104366w, c14066sfM98233a.m98234a());
    }

    /* JADX INFO: renamed from: a */
    private void m97896a(C14325zf c14325zf) {
        if (this.f103077g.m97709c()) {
            return;
        }
        this.f103077g.mo94220a(c14325zf, this.f103076f);
    }

    /* JADX INFO: renamed from: a */
    private boolean m97897a() {
        try {
            if (m97905j()) {
                return IronSourceStorageUtils.renameFile(m97903h().getPath(), m97911g().getPath());
            }
            return false;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m97899b() throws Exception {
        return IronSourceStorageUtils.renameFile(m97904i().getPath(), m97911g().getPath());
    }

    /* JADX INFO: renamed from: c */
    private void m97900c() {
        try {
            C14325zf c14325zfM97911g = m97911g();
            if (c14325zfM97911g.exists()) {
                C14325zf c14325zfM97903h = m97903h();
                if (c14325zfM97903h.exists()) {
                    c14325zfM97903h.delete();
                }
                IronSourceStorageUtils.renameFile(c14325zfM97911g.getPath(), c14325zfM97903h.getPath());
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m97901d() {
        IronSourceStorageUtils.deleteFile(m97903h());
    }

    /* JADX INFO: renamed from: e */
    private void m97902e() {
        IronSourceStorageUtils.deleteFile(m97911g());
    }

    /* JADX INFO: renamed from: h */
    private C14325zf m97903h() {
        return new C14325zf(this.f103075e, "fallback_mobileController.html");
    }

    /* JADX INFO: renamed from: i */
    private C14325zf m97904i() {
        return new C14325zf(this.f103075e, "next_mobileController.html");
    }

    /* JADX INFO: renamed from: j */
    private boolean m97905j() {
        return m97903h().exists();
    }

    /* JADX INFO: renamed from: l */
    private void m97906l() {
        C14066sf c14066sfM98233a = new C14066sf().m98233a(C13832nb.f102304y, Integer.valueOf(this.f103072b));
        if (this.f103071a > 0) {
            c14066sfM98233a.m98233a(C13832nb.f102260B, Long.valueOf(System.currentTimeMillis() - this.f103071a));
        }
        C14251xf.m98941a(C14187vp.f104367x, c14066sfM98233a.m98234a());
    }

    /* JADX INFO: renamed from: a */
    void m97907a(C14066sf c14066sf) {
        c14066sf.m98233a(C13832nb.f102304y, Integer.valueOf(this.f103072b));
        C14251xf.m98941a(C14187vp.f104365v, c14066sf.m98234a());
        this.f103071a = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    void m97908a(Runnable runnable) {
        if (m97913m()) {
            return;
        }
        if (this.f103073c == c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK) {
            m97901d();
        }
        d dVar = d.CONTROLLER_FROM_SERVER;
        this.f103074d = dVar;
        m97895a(dVar);
        runnable.run();
    }

    /* JADX INFO: renamed from: a */
    void m97909a(Runnable runnable, Runnable runnable2) {
        if (m97913m()) {
            return;
        }
        if (this.f103073c != c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK || !m97897a()) {
            m97906l();
            runnable2.run();
        } else {
            d dVar = d.FALLBACK_CONTROLLER_RECOVERY;
            this.f103074d = dVar;
            m97895a(dVar);
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: f */
    JSONObject m97910f() throws JSONException {
        return new a();
    }

    /* JADX INFO: renamed from: g */
    C14325zf m97911g() {
        return new C14325zf(this.f103075e, C14170v8.f103967f);
    }

    /* JADX INFO: renamed from: k */
    boolean m97912k() {
        C14325zf c14325zf;
        int i3 = b.f103079a[this.f103073c.ordinal()];
        if (i3 == 1) {
            m97902e();
            c14325zf = new C14325zf(this.f103075e, SDKUtils.getFileName(this.f103076f));
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    try {
                        C14325zf c14325zfM97911g = m97911g();
                        C14325zf c14325zfM97904i = m97904i();
                        if (!c14325zfM97904i.exists() && !c14325zfM97911g.exists()) {
                            m97896a(new C14325zf(this.f103075e, SDKUtils.getFileName(this.f103076f)));
                            return false;
                        }
                        if (!c14325zfM97904i.exists() && c14325zfM97911g.exists()) {
                            d dVar = d.MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                            this.f103074d = dVar;
                            m97895a(dVar);
                            m97896a(new C14325zf(this.f103075e, c14325zfM97904i.getName()));
                            return true;
                        }
                        m97900c();
                        if (m97899b()) {
                            d dVar2 = d.PREPARED_CONTROLLER_LOADED;
                            this.f103074d = dVar2;
                            m97895a(dVar2);
                            m97901d();
                            m97896a(new C14325zf(this.f103075e, c14325zfM97904i.getName()));
                            return true;
                        }
                        if (!m97897a()) {
                            m97896a(new C14325zf(this.f103075e, SDKUtils.getFileName(this.f103076f)));
                            return false;
                        }
                        d dVar3 = d.FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                        this.f103074d = dVar3;
                        m97895a(dVar3);
                        m97896a(new C14325zf(this.f103075e, c14325zfM97904i.getName()));
                        return true;
                    } catch (Exception e3) {
                        C13582i9.m95343d().m95345a(e3);
                    }
                }
                return false;
            }
            m97900c();
            c14325zf = new C14325zf(this.f103075e, SDKUtils.getFileName(this.f103076f));
        }
        m97896a(c14325zf);
        return false;
    }

    /* JADX INFO: renamed from: m */
    boolean m97913m() {
        return this.f103074d != d.NONE;
    }
}
