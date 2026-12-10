package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ko */
/* JADX INFO: loaded from: classes7.dex */
class C20790ko extends AbstractC20601do<C20470Z2> {
    C20790ko(C20817lo c20817lo, C20470Z2 c20470z2) {
        super(c20470z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20601do
    /* JADX INFO: renamed from: a */
    protected boolean mo131694a(AbstractC20601do<C20470Z2> abstractC20601do) {
        String str = ((C20470Z2) this.f147240a).f146867a;
        if (str == null ? abstractC20601do.f147240a.f146867a != null : !str.equals(abstractC20601do.f147240a.f146867a)) {
            return false;
        }
        String str2 = ((C20470Z2) this.f147240a).f146868b;
        if (str2 != null) {
            return str2.equals(abstractC20601do.f147240a.f146868b);
        }
        return abstractC20601do.f147240a.f146868b == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = ((C20470Z2) this.f147240a).f146867a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = ((C20470Z2) this.f147240a).f146868b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
