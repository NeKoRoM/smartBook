package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o0 */
/* JADX INFO: loaded from: classes4.dex */
class C20874o0 implements InterfaceC19889Bk {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C20928q0 f148290a;

    C20874o0(C20928q0 c20928q0) {
        this.f148290a = c20928q0;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19889Bk
    /* JADX INFO: renamed from: a */
    public void mo130011a(C19864Ak c19864Ak) {
        C20387Vj c20387VjM130046b = c19864Ak.m130046b();
        if (c20387VjM130046b != null) {
            this.f148290a.f148484f.put("cellular_connection_type", c20387VjM130046b.m131514m());
        }
        this.f148290a.f148484f.put("call_state", Integer.valueOf(c19864Ak.m130045a()));
    }
}
