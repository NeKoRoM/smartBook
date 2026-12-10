package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.utils.JsonUtils;
import io.appmetrica.analytics.impl.C24317ne;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G9 */
/* JADX INFO: loaded from: classes7.dex */
public class C20003G9 extends AbstractC20028H9 {

    /* JADX INFO: renamed from: c */
    private static final C21158ye f145247c = new C21158ye("IDENTITY_SEND_TIME", null);

    /* JADX INFO: renamed from: d */
    private static final C21158ye f145248d = new C21158ye("PERMISSIONS_CHECK_TIME", null);

    /* JADX INFO: renamed from: e */
    private static final C21158ye f145249e = new C21158ye("USER_INFO", null);

    /* JADX INFO: renamed from: f */
    private static final C21158ye f145250f = new C21158ye("PROFILE_ID", null);

    /* JADX INFO: renamed from: g */
    private static final C21158ye f145251g = new C21158ye("APP_ENVIRONMENT", null);

    /* JADX INFO: renamed from: h */
    private static final C21158ye f145252h = new C21158ye("APP_ENVIRONMENT_REVISION", null);

    /* JADX INFO: renamed from: i */
    private static final C21158ye f145253i = new C21158ye("LAST_MIGRATION_VERSION", null);

    /* JADX INFO: renamed from: j */
    private static final C21158ye f145254j = new C21158ye("LAST_APP_VERSION_WITH_FEATURES", null);

    /* JADX INFO: renamed from: k */
    private static final C21158ye f145255k = new C21158ye("APPLICATION_FEATURES", null);

    /* JADX INFO: renamed from: l */
    private static final C21158ye f145256l = new C21158ye("LAST_STAT_SENDING_DISABLED_REPORTING_TIMESTAMP", null);

    /* JADX INFO: renamed from: m */
    private static final C21158ye f145257m = new C21158ye("CERTIFICATES_SHA1_FINGERPRINTS", null);

    /* JADX INFO: renamed from: n */
    static final C21158ye f145258n = new C21158ye("DEPRECATED_NATIVE_CRASHES_CHECKED", null);

    /* JADX INFO: renamed from: o */
    private static final C21158ye f145259o = new C21158ye("REFERRER_HANDLED", null);

    public C20003G9(InterfaceC21179z8 interfaceC21179z8) {
        super(interfaceC21179z8);
    }

    /* JADX INFO: renamed from: a */
    public C20003G9 m130338a(int i3) {
        return (C20003G9) m130426b(f145254j.m133433a(), i3);
    }

    /* JADX INFO: renamed from: a */
    public C20003G9 m130339a(C19843A.a aVar) {
        synchronized (this) {
            m130428b(f145251g.m133433a(), aVar.f144783a);
            m130427b(f145252h.m133433a(), aVar.f144784b);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C20003G9 m130340a(List<String> list) {
        return (C20003G9) m130429b(f145257m.m133433a(), list);
    }

    /* JADX INFO: renamed from: b */
    public long m130341b(long j3) {
        return m130422a(f145247c.m133433a(), j3);
    }

    /* JADX INFO: renamed from: c */
    public C20003G9 m130342c(long j3) {
        return (C20003G9) m130427b(f145247c.m133433a(), j3);
    }

    /* JADX INFO: renamed from: c */
    public C20003G9 m130343c(String str, String str2) {
        return (C20003G9) m130428b(new C21158ye(C24317ne.f165420q, str).m133433a(), str2);
    }

    /* JADX INFO: renamed from: d */
    public C20003G9 m130344d(long j3) {
        return (C20003G9) m130427b(f145256l.m133433a(), j3);
    }

    /* JADX INFO: renamed from: e */
    public C19843A.a m130345e() {
        C19843A.a aVar;
        synchronized (this) {
            aVar = new C19843A.a(m130423a(f145251g.m133433a(), JsonUtils.EMPTY_JSON), m130422a(f145252h.m133433a(), 0L));
        }
        return aVar;
    }

    /* JADX INFO: renamed from: e */
    public C20003G9 m130346e(long j3) {
        return (C20003G9) m130427b(f145248d.m133433a(), j3);
    }

    /* JADX INFO: renamed from: f */
    public String m130347f() {
        return m130423a(f145255k.m133433a(), "");
    }

    /* JADX INFO: renamed from: f */
    public String m130348f(String str) {
        return m130423a(new C21158ye(C24317ne.f165420q, str).m133433a(), "");
    }

    /* JADX INFO: renamed from: g */
    public C20003G9 m130349g(String str) {
        return (C20003G9) m130428b(f145255k.m133433a(), str);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public List<String> m130350g() {
        return m130424a(f145257m.m133433a(), Collections.emptyList());
    }

    /* JADX INFO: renamed from: h */
    public int m130351h() {
        return m130421a(f145254j.m133433a(), -1);
    }

    /* JADX INFO: renamed from: h */
    public C20003G9 m130352h(@Nullable String str) {
        return (C20003G9) m130428b(f145250f.m133433a(), str);
    }

    /* JADX INFO: renamed from: i */
    public C20003G9 m130353i(String str) {
        return (C20003G9) m130428b(f145249e.m133433a(), str);
    }

    @Nullable
    @Deprecated
    /* JADX INFO: renamed from: i */
    public Integer m130354i() {
        C21158ye c21158ye = f145253i;
        if (m130431b(c21158ye.m133433a())) {
            return Integer.valueOf((int) m130422a(c21158ye.m133433a(), 0L));
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public long m130355j() {
        return m130422a(f145256l.m133433a(), 0L);
    }

    /* JADX INFO: renamed from: k */
    public long m130356k() {
        return m130422a(f145248d.m133433a(), 0L);
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public String m130357l() {
        return m130434d(f145250f.m133433a());
    }

    /* JADX INFO: renamed from: m */
    public String m130358m() {
        return m130423a(f145249e.m133433a(), (String) null);
    }

    /* JADX INFO: renamed from: n */
    public boolean m130359n() {
        return m130425a(f145258n.m133433a(), false);
    }

    /* JADX INFO: renamed from: o */
    public C20003G9 m130360o() {
        return (C20003G9) m130430b(f145258n.m133433a(), true);
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: p */
    public C20003G9 m130361p() {
        return (C20003G9) m130430b(f145259o.m133433a(), true);
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: q */
    public C20003G9 m130362q() {
        return (C20003G9) m130436e(f145253i.m133433a());
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: r */
    public C20003G9 m130363r() {
        return (C20003G9) m130436e(f145259o.m133433a());
    }

    @Nullable
    @Deprecated
    /* JADX INFO: renamed from: s */
    public Boolean m130364s() {
        C21158ye c21158ye = f145259o;
        if (m130431b(c21158ye.m133433a())) {
            return Boolean.valueOf(m130425a(c21158ye.m133433a(), false));
        }
        return null;
    }
}
