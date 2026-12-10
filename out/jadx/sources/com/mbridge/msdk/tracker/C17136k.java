package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.k */
/* JADX INFO: loaded from: classes5.dex */
class C17136k {

    /* JADX INFO: renamed from: a */
    private static InterfaceC17194x f125512a = null;

    /* JADX INFO: renamed from: o */
    private static volatile String f125513o = "";

    /* JADX INFO: renamed from: b */
    private final String f125514b;

    /* JADX INFO: renamed from: c */
    private final C17138m f125515c;

    /* JADX INFO: renamed from: d */
    private Context f125516d;

    /* JADX INFO: renamed from: e */
    private C17193w f125517e;

    /* JADX INFO: renamed from: f */
    private JSONObject f125518f;

    /* JADX INFO: renamed from: g */
    private List<String> f125519g;

    /* JADX INFO: renamed from: h */
    private List<String> f125520h;

    /* JADX INFO: renamed from: i */
    private volatile C17128c f125521i;

    /* JADX INFO: renamed from: j */
    private volatile InterfaceC17137l f125522j;

    /* JADX INFO: renamed from: k */
    private volatile InterfaceC17129d f125523k;

    /* JADX INFO: renamed from: l */
    private volatile C17135j f125524l;

    /* JADX INFO: renamed from: m */
    private volatile C17188r f125525m;

    /* JADX INFO: renamed from: n */
    private volatile boolean f125526n = true;

    /* JADX INFO: renamed from: p */
    private volatile C17139n f125527p;

    /* JADX INFO: renamed from: q */
    private volatile boolean f125528q;

    C17136k(String str, C17138m c17138m) {
        this.f125514b = str;
        this.f125515c = c17138m;
    }

    /* JADX INFO: renamed from: a */
    final String m114609a() {
        if (!C17195y.m114871a((Object) this.f125516d) && !C17195y.m114871a(this.f125517e)) {
            try {
                m114627o().m114826a();
                this.f125526n = false;
                this.f125528q = false;
                if (TextUtils.isEmpty(f125513o)) {
                    f125513o = UUID.randomUUID().toString();
                }
                if (!C17195y.m114871a(f125512a)) {
                    try {
                        f125512a.m114867a(m114614b(), this.f125514b, this.f125515c);
                        C17190t.m114837a().m114841b();
                    } catch (Exception e3) {
                        if (C17126a.f125474a) {
                            Log.e("TrackManager", "track manager start exception", e3);
                        }
                    }
                }
                return f125513o;
            } catch (Exception e4) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "start error", e4);
                }
                this.f125526n = true;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    final void m114610a(Context context) {
        this.f125516d = context;
    }

    /* JADX INFO: renamed from: a */
    final void m114611a(C17193w c17193w) {
        this.f125517e = c17193w;
    }

    /* JADX INFO: renamed from: a */
    final void m114612a(JSONObject jSONObject) {
        this.f125518f = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    final boolean m114613a(C17130e c17130e) {
        if (C17195y.m114871a(c17130e)) {
            return false;
        }
        InterfaceC17131f interfaceC17131f = m114616d().f125751j;
        if (C17195y.m114874b(interfaceC17131f)) {
            try {
                return interfaceC17131f.mo112674a(c17130e);
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "event filter apply exception", e3);
                }
            }
        }
        String strM114567a = c17130e.m114567a();
        if (TextUtils.isEmpty(strM114567a)) {
            return false;
        }
        List<String> list = this.f125520h;
        if (list != null) {
            try {
                return !list.contains(strM114567a);
            } catch (Exception e4) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "disallowTrackEventNames contains exception", e4);
                }
            }
        }
        List<String> list2 = this.f125519g;
        if (list2 != null) {
            try {
                return list2.contains(strM114567a);
            } catch (Exception e5) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "allowTrackEventNames contains exception", e5);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    final String m114614b() {
        if (!TextUtils.isEmpty(f125513o)) {
            return f125513o;
        }
        String string = UUID.randomUUID().toString();
        f125513o = string;
        return string;
    }

    /* JADX INFO: renamed from: c */
    final String m114615c() {
        return this.f125514b;
    }

    /* JADX INFO: renamed from: d */
    final C17193w m114616d() {
        C17193w c17193w = this.f125517e;
        if (c17193w != null) {
            return c17193w;
        }
        C17193w c17193wM114862a = new C17193w.a().m114862a();
        this.f125517e = c17193wM114862a;
        return c17193wM114862a;
    }

    /* JADX INFO: renamed from: e */
    final Context m114617e() {
        return this.f125516d;
    }

    /* JADX INFO: renamed from: f */
    final JSONObject m114618f() {
        JSONObject jSONObject = this.f125518f;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.f125518f = jSONObject2;
        return jSONObject2;
    }

    /* JADX INFO: renamed from: g */
    final C17128c m114619g() {
        if (C17195y.m114871a(this.f125521i)) {
            synchronized (C17136k.class) {
                try {
                    if (C17195y.m114871a(this.f125521i)) {
                        this.f125521i = new C17128c(new C17127b(this.f125516d, TextUtils.isEmpty(this.f125514b) ? String.format("track_manager_%s.db", "default") : String.format("track_manager_%s.db", this.f125514b), "event_table"), "event_table");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f125521i;
    }

    /* JADX INFO: renamed from: h */
    final InterfaceC17137l m114620h() {
        if (C17195y.m114871a(this.f125522j)) {
            synchronized (C17136k.class) {
                try {
                    if (C17195y.m114871a(this.f125522j)) {
                        this.f125522j = new C17186p(new C17132g(m114619g(), m114627o(), m114621i()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f125522j;
    }

    /* JADX INFO: renamed from: i */
    final C17135j m114621i() {
        if (C17195y.m114871a(this.f125524l)) {
            synchronized (C17136k.class) {
                try {
                    if (C17195y.m114871a(this.f125524l)) {
                        this.f125524l = new C17135j();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f125524l;
    }

    /* JADX INFO: renamed from: j */
    final InterfaceC17129d m114622j() {
        if (C17195y.m114871a(this.f125523k)) {
            this.f125523k = m114616d().f125749h;
        }
        return this.f125523k;
    }

    /* JADX INFO: renamed from: k */
    final C17138m m114623k() {
        return this.f125515c;
    }

    /* JADX INFO: renamed from: l */
    final int m114624l() {
        if (m114616d().f125742a < 0) {
            return 50;
        }
        return m114616d().f125742a;
    }

    /* JADX INFO: renamed from: m */
    final int m114625m() {
        return Math.max(m114616d().f125743b, 0);
    }

    /* JADX INFO: renamed from: n */
    final int m114626n() {
        return Math.max(m114616d().f125746e, 0);
    }

    /* JADX INFO: renamed from: o */
    final C17188r m114627o() {
        if (C17195y.m114871a(this.f125525m)) {
            synchronized (C17136k.class) {
                try {
                    if (C17195y.m114871a(this.f125525m)) {
                        this.f125525m = new C17188r(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f125525m;
    }

    /* JADX INFO: renamed from: p */
    final boolean m114628p() throws IllegalStateException {
        if (C17195y.m114871a(m114616d())) {
            throw new IllegalStateException("config can not be null");
        }
        if (C17195y.m114871a(m114622j())) {
            throw new IllegalStateException("decorate can not be null");
        }
        if (C17195y.m114871a(m114616d().f125750i)) {
            throw new IllegalStateException("responseHandler can not be null");
        }
        if (C17195y.m114871a(m114616d().f125748g) || C17195y.m114871a(m114616d().f125748g.m114810c())) {
            throw new IllegalStateException("networkStackConfig or stack can not be null");
        }
        if (TextUtils.isEmpty(m114616d().f125748g.m114809b())) {
            throw new IllegalStateException("report url is null");
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    final C17139n m114629q() {
        if (C17195y.m114871a(this.f125527p)) {
            synchronized (C17136k.class) {
                try {
                    if (C17195y.m114871a(this.f125527p)) {
                        this.f125527p = new C17139n(m114616d().f125745d <= 0 ? 2 : m114616d().f125745d, m114616d().f125748g, m114616d().f125750i, m114616d().f125744c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f125527p;
    }

    /* JADX INFO: renamed from: r */
    final boolean m114630r() {
        return this.f125526n;
    }

    /* JADX INFO: renamed from: s */
    public final void m114631s() {
        this.f125528q = true;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m114632t() {
        return !this.f125528q;
    }
}
