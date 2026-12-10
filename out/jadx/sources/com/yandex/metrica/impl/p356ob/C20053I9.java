package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I9 */
/* JADX INFO: loaded from: classes7.dex */
public class C20053I9 extends AbstractC20028H9 implements InterfaceC20236Ph {

    /* JADX INFO: renamed from: c */
    static final C21158ye f145363c = new C21158ye("LOCATION_TRACKING_ENABLED", null);

    /* JADX INFO: renamed from: d */
    static final C21158ye f145364d = new C21158ye("PREF_KEY_OFFSET", null);

    /* JADX INFO: renamed from: e */
    static final C21158ye f145365e = new C21158ye("UNCHECKED_TIME", null);

    /* JADX INFO: renamed from: f */
    static final C21158ye f145366f = new C21158ye("STATISTICS_RESTRICTED_IN_MAIN", null);

    /* JADX INFO: renamed from: g */
    static final C21158ye f145367g;

    /* JADX INFO: renamed from: h */
    static final C21158ye f145368h;

    /* JADX INFO: renamed from: i */
    static final C21158ye f145369i;

    /* JADX INFO: renamed from: j */
    static final C21158ye f145370j;

    /* JADX INFO: renamed from: k */
    static final C21158ye f145371k;

    /* JADX INFO: renamed from: l */
    static final C21158ye f145372l;

    /* JADX INFO: renamed from: m */
    static final C21158ye f145373m;

    /* JADX INFO: renamed from: n */
    private static final C21158ye f145374n;

    /* JADX INFO: renamed from: o */
    static final C21158ye f145375o;

    /* JADX INFO: renamed from: p */
    static final C21158ye f145376p;

    /* JADX INFO: renamed from: q */
    static final C21158ye f145377q;

    /* JADX INFO: renamed from: r */
    static final C21158ye f145378r;

    /* JADX INFO: renamed from: s */
    static final C21158ye f145379s;

    /* JADX INFO: renamed from: t */
    static final C21158ye f145380t;

    /* JADX INFO: renamed from: u */
    static final C21158ye f145381u;

    /* JADX INFO: renamed from: v */
    static final C21158ye f145382v;

    static {
        new C21158ye("SDKFCE", null);
        new C21158ye("FST", null);
        new C21158ye("LSST", null);
        new C21158ye("FSDKFCO", null);
        new C21158ye("SRSDKFC", null);
        new C21158ye("LSDKFCAT", null);
        f145367g = new C21158ye("LAST_IDENTITY_LIGHT_SEND_TIME", null);
        f145368h = new C21158ye("NEXT_REPORT_SEND_ATTEMPT_NUMBER", null);
        f145369i = new C21158ye("NEXT_LOCATION_SEND_ATTEMPT_NUMBER", null);
        f145370j = new C21158ye("NEXT_STARTUP_SEND_ATTEMPT_NUMBER", null);
        f145371k = new C21158ye("LAST_REPORT_SEND_ATTEMPT_TIME", null);
        f145372l = new C21158ye("LAST_LOCATION_SEND_ATTEMPT_TIME", null);
        f145373m = new C21158ye("LAST_STARTUP_SEND_ATTEMPT_TIME", null);
        f145374n = new C21158ye("LAST_MIGRATION_VERSION", null);
        f145375o = new C21158ye("LAST_WIFI_SCANNING_ATTEMPT_TIME", null);
        f145376p = new C21158ye("LAST_LBS_SCANNING_ATTEMPT_TIME", null);
        f145377q = new C21158ye("LAST_GPS_SCANNING_ATTEMPT_TIME", null);
        f145378r = new C21158ye("LAST_FUSED_SCANNING_ATTEMPT_TIME", null);
        f145379s = new C21158ye("SATELLITE_PRELOAD_INFO_CHECKED", null);
        f145380t = new C21158ye("SATELLITE_CLIDS_CHECKED", null);
        f145381u = new C21158ye("CERTIFICATE_REQUEST_ETAG", null);
        f145382v = new C21158ye("CERTIFICATE_REQUEST_NEXT_ATTEMPT_TIME", null);
    }

    public C20053I9(InterfaceC21179z8 interfaceC21179z8) {
        super(interfaceC21179z8);
    }

    /* JADX INFO: renamed from: a */
    private C21158ye m130478a(@NonNull AbstractC20319T1.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return f145371k;
        }
        if (iOrdinal == 1) {
            return f145372l;
        }
        if (iOrdinal != 2) {
            return null;
        }
        return f145373m;
    }

    /* JADX INFO: renamed from: b */
    private C21158ye m130479b(@NonNull AbstractC20319T1.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return f145368h;
        }
        if (iOrdinal == 1) {
            return f145369i;
        }
        if (iOrdinal != 2) {
            return null;
        }
        return f145370j;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public int m130480a(int i3) {
        return m130421a(f145374n.m133433a(), i3);
    }

    /* JADX INFO: renamed from: a */
    public int m130481a(@NonNull AbstractC20319T1.a aVar, int i3) {
        C21158ye c21158yeM130479b = m130479b(aVar);
        return c21158yeM130479b == null ? i3 : m130421a(c21158yeM130479b.m133433a(), i3);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20236Ph
    /* JADX INFO: renamed from: a */
    public long mo130482a() {
        return m130422a(f145382v.m133433a(), 0L);
    }

    /* JADX INFO: renamed from: a */
    public long m130483a(@NonNull AbstractC20319T1.a aVar, long j3) {
        C21158ye c21158yeM130478a = m130478a(aVar);
        return c21158yeM130478a == null ? j3 : m130422a(c21158yeM130478a.m133433a(), j3);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20053I9 m130484a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        return (C20053I9) m130428b(new C21158ye("LAST_SOCKET_REPORT_TIMES_" + str + "_" + str2, null).m133433a(), str3);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20236Ph
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20236Ph mo130485a(long j3) {
        return (InterfaceC20236Ph) m130427b(f145382v.m133433a(), j3);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20236Ph
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20236Ph mo130486a(@NonNull String str) {
        return (InterfaceC20236Ph) m130428b(f145381u.m133433a(), str);
    }

    /* JADX INFO: renamed from: a */
    public boolean m130487a(boolean z2) {
        return m130425a(f145365e.m133433a(), z2);
    }

    /* JADX INFO: renamed from: b */
    public long m130488b(int i3) {
        return m130422a(f145364d.m133433a(), i3);
    }

    /* JADX INFO: renamed from: b */
    public long m130489b(long j3) {
        return m130422a(f145378r.m133433a(), j3);
    }

    /* JADX INFO: renamed from: b */
    public C20053I9 m130490b(@NonNull AbstractC20319T1.a aVar, int i3) {
        C21158ye c21158yeM130479b = m130479b(aVar);
        return c21158yeM130479b != null ? (C20053I9) m130426b(c21158yeM130479b.m133433a(), i3) : this;
    }

    /* JADX INFO: renamed from: b */
    public C20053I9 m130491b(@NonNull AbstractC20319T1.a aVar, long j3) {
        C21158ye c21158yeM130478a = m130478a(aVar);
        return c21158yeM130478a != null ? (C20053I9) m130427b(c21158yeM130478a.m133433a(), j3) : this;
    }

    /* JADX INFO: renamed from: b */
    public C20053I9 m130492b(boolean z2) {
        return (C20053I9) m130430b(f145366f.m133433a(), z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20236Ph
    @Nullable
    /* JADX INFO: renamed from: b */
    public String mo130493b() {
        return m130423a(f145381u.m133433a(), (String) null);
    }

    /* JADX INFO: renamed from: c */
    public long m130494c(long j3) {
        return m130422a(f145377q.m133433a(), j3);
    }

    /* JADX INFO: renamed from: c */
    public C20053I9 m130495c(boolean z2) {
        return (C20053I9) m130430b(f145365e.m133433a(), z2);
    }

    /* JADX INFO: renamed from: d */
    public long m130496d(long j3) {
        return m130422a(f145367g.m133433a(), j3);
    }

    /* JADX INFO: renamed from: d */
    public void m130497d(boolean z2) {
        m130430b(f145363c.m133433a(), z2).m130433c();
    }

    /* JADX INFO: renamed from: e */
    public long m130498e(long j3) {
        return m130422a(f145376p.m133433a(), j3);
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public Boolean m130499e() {
        C21158ye c21158ye = f145366f;
        if (m130431b(c21158ye.m133433a())) {
            return Boolean.valueOf(m130425a(c21158ye.m133433a(), true));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public long m130500f(long j3) {
        return m130422a(f145375o.m133433a(), j3);
    }

    /* JADX INFO: renamed from: f */
    public boolean m130501f() {
        return m130425a(f145363c.m133433a(), false);
    }

    /* JADX INFO: renamed from: g */
    public C20053I9 m130502g() {
        return (C20053I9) m130430b(f145380t.m133433a(), true);
    }

    /* JADX INFO: renamed from: g */
    public C20053I9 m130503g(long j3) {
        return (C20053I9) m130427b(f145378r.m133433a(), j3);
    }

    /* JADX INFO: renamed from: h */
    public C20053I9 m130504h() {
        return (C20053I9) m130430b(f145379s.m133433a(), true);
    }

    /* JADX INFO: renamed from: h */
    public C20053I9 m130505h(long j3) {
        return (C20053I9) m130427b(f145377q.m133433a(), j3);
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: i */
    public C20053I9 m130506i() {
        return (C20053I9) m130436e(f145374n.m133433a());
    }

    /* JADX INFO: renamed from: i */
    public C20053I9 m130507i(long j3) {
        return (C20053I9) m130427b(f145367g.m133433a(), j3);
    }

    /* JADX INFO: renamed from: j */
    public C20053I9 m130508j(long j3) {
        return (C20053I9) m130427b(f145376p.m133433a(), j3);
    }

    /* JADX INFO: renamed from: j */
    public boolean m130509j() {
        return m130425a(f145379s.m133433a(), false);
    }

    /* JADX INFO: renamed from: k */
    public C20053I9 m130510k(long j3) {
        return (C20053I9) m130427b(f145375o.m133433a(), j3);
    }

    /* JADX INFO: renamed from: k */
    public boolean m130511k() {
        return m130425a(f145380t.m133433a(), false);
    }

    /* JADX INFO: renamed from: l */
    public C20053I9 m130512l(long j3) {
        return (C20053I9) m130427b(f145364d.m133433a(), j3);
    }
}
