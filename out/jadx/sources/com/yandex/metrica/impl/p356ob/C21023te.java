package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.utils.JsonUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.te */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C21023te extends AbstractC20969re {

    /* JADX INFO: renamed from: f */
    private C21158ye f148797f;

    /* JADX INFO: renamed from: g */
    private C21158ye f148798g;

    /* JADX INFO: renamed from: h */
    private C21158ye f148799h;

    /* JADX INFO: renamed from: i */
    private C21158ye f148800i;

    /* JADX INFO: renamed from: j */
    private C21158ye f148801j;

    /* JADX INFO: renamed from: k */
    private C21158ye f148802k;

    /* JADX INFO: renamed from: l */
    private C21158ye f148803l;

    /* JADX INFO: renamed from: m */
    private C21158ye f148804m;

    /* JADX INFO: renamed from: n */
    private C21158ye f148805n;

    /* JADX INFO: renamed from: o */
    private C21158ye f148806o;

    /* JADX INFO: renamed from: p */
    private C21158ye f148807p;

    /* JADX INFO: renamed from: q */
    private C21158ye f148808q;

    /* JADX INFO: renamed from: r */
    private C21158ye f148809r;

    /* JADX INFO: renamed from: s */
    private C21158ye f148810s;

    /* JADX INFO: renamed from: t */
    private C21158ye f148811t;

    /* JADX INFO: renamed from: u */
    private static final C21158ye f148791u = new C21158ye("SESSION_SLEEP_START_", null);

    /* JADX INFO: renamed from: v */
    private static final C21158ye f148792v = new C21158ye("SESSION_ID_", null);

    /* JADX INFO: renamed from: w */
    private static final C21158ye f148793w = new C21158ye("SESSION_COUNTER_ID_", null);

    /* JADX INFO: renamed from: x */
    private static final C21158ye f148794x = new C21158ye("SESSION_INIT_TIME_", null);

    /* JADX INFO: renamed from: y */
    private static final C21158ye f148795y = new C21158ye("SESSION_ALIVE_TIME_", null);

    /* JADX INFO: renamed from: z */
    private static final C21158ye f148796z = new C21158ye("SESSION_IS_ALIVE_REPORT_NEEDED_", null);

    /* JADX INFO: renamed from: A */
    private static final C21158ye f148780A = new C21158ye("BG_SESSION_ID_", null);

    /* JADX INFO: renamed from: B */
    private static final C21158ye f148781B = new C21158ye("BG_SESSION_SLEEP_START_", null);

    /* JADX INFO: renamed from: C */
    private static final C21158ye f148782C = new C21158ye("BG_SESSION_COUNTER_ID_", null);

    /* JADX INFO: renamed from: D */
    private static final C21158ye f148783D = new C21158ye("BG_SESSION_INIT_TIME_", null);

    /* JADX INFO: renamed from: E */
    private static final C21158ye f148784E = new C21158ye("IDENTITY_SEND_TIME_", null);

    /* JADX INFO: renamed from: F */
    private static final C21158ye f148785F = new C21158ye("USER_INFO_", null);

    /* JADX INFO: renamed from: G */
    private static final C21158ye f148786G = new C21158ye("REFERRER_", null);

    /* JADX INFO: renamed from: H */
    @Deprecated
    public static final C21158ye f148787H = new C21158ye("APP_ENVIRONMENT", null);

    /* JADX INFO: renamed from: I */
    @Deprecated
    public static final C21158ye f148788I = new C21158ye("APP_ENVIRONMENT_REVISION", null);

    /* JADX INFO: renamed from: J */
    private static final C21158ye f148789J = new C21158ye("APP_ENVIRONMENT_", null);

    /* JADX INFO: renamed from: K */
    private static final C21158ye f148790K = new C21158ye("APP_ENVIRONMENT_REVISION_", null);

    public C21023te(Context context, String str) {
        super(context, str);
        this.f148797f = new C21158ye(f148791u.m133435b(), m132885c());
        this.f148798g = new C21158ye(f148792v.m133435b(), m132885c());
        this.f148799h = new C21158ye(f148793w.m133435b(), m132885c());
        this.f148800i = new C21158ye(f148794x.m133435b(), m132885c());
        this.f148801j = new C21158ye(f148795y.m133435b(), m132885c());
        this.f148802k = new C21158ye(f148796z.m133435b(), m132885c());
        this.f148803l = new C21158ye(f148780A.m133435b(), m132885c());
        this.f148804m = new C21158ye(f148781B.m133435b(), m132885c());
        this.f148805n = new C21158ye(f148782C.m133435b(), m132885c());
        this.f148806o = new C21158ye(f148783D.m133435b(), m132885c());
        this.f148807p = new C21158ye(f148784E.m133435b(), m132885c());
        this.f148808q = new C21158ye(f148785F.m133435b(), m132885c());
        this.f148809r = new C21158ye(f148786G.m133435b(), m132885c());
        this.f148810s = new C21158ye(f148789J.m133435b(), m132885c());
        this.f148811t = new C21158ye(f148790K.m133435b(), m132885c());
        m133041a(-1);
        m133043c(0);
        m133042b(0);
    }

    /* JADX INFO: renamed from: a */
    private void m133041a(int i3) {
        C20711i.m132250a(this.f148572b, this.f148801j.m133433a(), i3);
    }

    /* JADX INFO: renamed from: b */
    private void m133042b(int i3) {
        C20711i.m132250a(this.f148572b, this.f148799h.m133433a(), i3);
    }

    /* JADX INFO: renamed from: c */
    private void m133043c(int i3) {
        C20711i.m132250a(this.f148572b, this.f148797f.m133433a(), i3);
    }

    /* JADX INFO: renamed from: a */
    public long m133044a(long j3) {
        return this.f148572b.getLong(this.f148806o.m133433a(), j3);
    }

    /* JADX INFO: renamed from: a */
    public C21023te m133045a(C19843A.a aVar) {
        synchronized (this) {
            m132883a(this.f148810s.m133433a(), aVar.f144783a);
            m132883a(this.f148811t.m133433a(), Long.valueOf(aVar.f144784b));
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public Boolean m133046a(boolean z2) {
        return Boolean.valueOf(this.f148572b.getBoolean(this.f148802k.m133433a(), z2));
    }

    /* JADX INFO: renamed from: b */
    public long m133047b(long j3) {
        return this.f148572b.getLong(this.f148805n.m133433a(), j3);
    }

    /* JADX INFO: renamed from: b */
    public String m133048b(String str) {
        return this.f148572b.getString(this.f148808q.m133433a(), null);
    }

    /* JADX INFO: renamed from: c */
    public long m133049c(long j3) {
        return this.f148572b.getLong(this.f148803l.m133433a(), j3);
    }

    /* JADX INFO: renamed from: d */
    public long m133050d(long j3) {
        return this.f148572b.getLong(this.f148804m.m133433a(), j3);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20969re
    /* JADX INFO: renamed from: d */
    protected String mo132805d() {
        return "_boundentrypreferences";
    }

    /* JADX INFO: renamed from: e */
    public long m133051e(long j3) {
        return this.f148572b.getLong(this.f148800i.m133433a(), j3);
    }

    /* JADX INFO: renamed from: f */
    public long m133052f(long j3) {
        return this.f148572b.getLong(this.f148799h.m133433a(), j3);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public C19843A.a m133053f() {
        synchronized (this) {
            try {
                if (!this.f148572b.contains(this.f148810s.m133433a()) || !this.f148572b.contains(this.f148811t.m133433a())) {
                    return null;
                }
                return new C19843A.a(this.f148572b.getString(this.f148810s.m133433a(), JsonUtils.EMPTY_JSON), this.f148572b.getLong(this.f148811t.m133433a(), 0L));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public long m133054g(long j3) {
        return this.f148572b.getLong(this.f148798g.m133433a(), j3);
    }

    /* JADX INFO: renamed from: g */
    public boolean m133055g() {
        return this.f148572b.contains(this.f148800i.m133433a()) || this.f148572b.contains(this.f148801j.m133433a()) || this.f148572b.contains(this.f148802k.m133433a()) || this.f148572b.contains(this.f148797f.m133433a()) || this.f148572b.contains(this.f148798g.m133433a()) || this.f148572b.contains(this.f148799h.m133433a()) || this.f148572b.contains(this.f148806o.m133433a()) || this.f148572b.contains(this.f148804m.m133433a()) || this.f148572b.contains(this.f148803l.m133433a()) || this.f148572b.contains(this.f148805n.m133433a()) || this.f148572b.contains(this.f148810s.m133433a()) || this.f148572b.contains(this.f148808q.m133433a()) || this.f148572b.contains(this.f148809r.m133433a()) || this.f148572b.contains(this.f148807p.m133433a());
    }

    /* JADX INFO: renamed from: h */
    public long m133056h(long j3) {
        return this.f148572b.getLong(this.f148797f.m133433a(), j3);
    }

    /* JADX INFO: renamed from: h */
    public void m133057h() {
        this.f148572b.edit().remove(this.f148806o.m133433a()).remove(this.f148805n.m133433a()).remove(this.f148803l.m133433a()).remove(this.f148804m.m133433a()).remove(this.f148800i.m133433a()).remove(this.f148799h.m133433a()).remove(this.f148798g.m133433a()).remove(this.f148797f.m133433a()).remove(this.f148802k.m133433a()).remove(this.f148801j.m133433a()).remove(this.f148808q.m133433a()).remove(this.f148810s.m133433a()).remove(this.f148811t.m133433a()).remove(this.f148809r.m133433a()).remove(this.f148807p.m133433a()).apply();
    }

    /* JADX INFO: renamed from: i */
    public long m133058i(long j3) {
        return this.f148572b.getLong(this.f148807p.m133433a(), j3);
    }

    /* JADX INFO: renamed from: i */
    public C21023te m133059i() {
        return (C21023te) m132882a(this.f148809r.m133433a());
    }
}
