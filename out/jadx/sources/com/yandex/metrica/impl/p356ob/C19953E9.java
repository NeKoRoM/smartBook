package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E9 */
/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class C19953E9 extends AbstractC20028H9 {

    /* JADX INFO: renamed from: c */
    private final C21158ye f145039c;

    /* JADX INFO: renamed from: d */
    private final C21158ye f145040d;

    public C19953E9(InterfaceC21179z8 interfaceC21179z8) {
        super(interfaceC21179z8);
        this.f145039c = new C21158ye("init_event_pref_key");
        this.f145040d = new C21158ye("first_event_pref_key");
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public boolean m130212e() {
        return m130423a(this.f145040d.m133433a(), (String) null) != null;
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public String m130213f(String str) {
        return m130423a(this.f145039c.m133433a(), (String) null);
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public boolean m130214f() {
        return m130423a(this.f145039c.m133433a(), (String) null) != null;
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: g */
    public C19953E9 m130215g() {
        return (C19953E9) m130436e(this.f145040d.m133433a());
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: h */
    public C19953E9 m130216h() {
        return (C19953E9) m130436e(this.f145039c.m133433a());
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public void m130217i() {
        m130428b(this.f145040d.m133433a(), "DONE").m130433c();
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public void m130218j() {
        m130428b(this.f145039c.m133433a(), "DONE").m130433c();
    }
}
