package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yn */
/* JADX INFO: loaded from: classes6.dex */
public class C20466Yn extends AbstractC20601do<C20387Vj> {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yn$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static class a implements InterfaceC20628eo<C20387Vj> {
        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20628eo
        /* JADX INFO: renamed from: a */
        public AbstractC20601do mo131695a(C20387Vj c20387Vj) {
            return new C20466Yn(c20387Vj);
        }
    }

    public C20466Yn(C20387Vj c20387Vj) {
        super(c20387Vj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20601do
    /* JADX INFO: renamed from: a */
    public boolean mo131694a(AbstractC20601do<C20387Vj> abstractC20601do) {
        C20387Vj c20387Vj = abstractC20601do.f147240a;
        T t2 = this.f147240a;
        if (t2 == c20387Vj) {
            return true;
        }
        if (((C20387Vj) t2).m131504c() != c20387Vj.m131504c()) {
            return false;
        }
        if (((C20387Vj) this.f147240a).m131512k() == null ? c20387Vj.m131512k() != null : !((C20387Vj) this.f147240a).m131512k().equals(c20387Vj.m131512k())) {
            return false;
        }
        if (((C20387Vj) this.f147240a).m131513l() == null ? c20387Vj.m131513l() != null : !((C20387Vj) this.f147240a).m131513l().equals(c20387Vj.m131513l())) {
            return false;
        }
        if (((C20387Vj) this.f147240a).m131506e() == null ? c20387Vj.m131506e() != null : !((C20387Vj) this.f147240a).m131506e().equals(c20387Vj.m131506e())) {
            return false;
        }
        if (((C20387Vj) this.f147240a).m131503b() == null ? c20387Vj.m131503b() != null : !((C20387Vj) this.f147240a).m131503b().equals(c20387Vj.m131503b())) {
            return false;
        }
        if (((C20387Vj) this.f147240a).m131514m() == null ? c20387Vj.m131514m() != null : !((C20387Vj) this.f147240a).m131514m().equals(c20387Vj.m131514m())) {
            return false;
        }
        if (((C20387Vj) this.f147240a).m131516o() != null) {
            return ((C20387Vj) this.f147240a).m131516o().equals(c20387Vj.m131516o());
        }
        return c20387Vj.m131516o() == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return ((((((((((((((C20387Vj) this.f147240a).m131512k() != null ? ((C20387Vj) this.f147240a).m131512k().hashCode() : 0) * 31) + (((C20387Vj) this.f147240a).m131513l() != null ? ((C20387Vj) this.f147240a).m131513l().hashCode() : 0)) * 31) + (((C20387Vj) this.f147240a).m131506e() != null ? ((C20387Vj) this.f147240a).m131506e().hashCode() : 0)) * 31) + (((C20387Vj) this.f147240a).m131503b() != null ? ((C20387Vj) this.f147240a).m131503b().hashCode() : 0)) * 31) + (((C20387Vj) this.f147240a).m131514m() != null ? ((C20387Vj) this.f147240a).m131514m().hashCode() : 0)) * 31) + ((C20387Vj) this.f147240a).m131504c()) * 31) + (((C20387Vj) this.f147240a).m131516o() != null ? ((C20387Vj) this.f147240a).m131516o().hashCode() : 0);
    }
}
