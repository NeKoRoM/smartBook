package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ra */
/* JADX INFO: loaded from: classes14.dex */
public class C20965ra implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20830ma f148566a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20884oa f148567b;

    public C20965ra() {
        this(new C20830ma(), new C20884oa());
    }

    @VisibleForTesting
    C20965ra(@NonNull C20830ma c20830ma, @NonNull C20884oa c20884oa) {
        this.f148566a = c20830ma;
        this.f148567b = c20884oa;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20355Uc mo130023a(@NonNull C20782kg.k.a aVar) {
        C20782kg.k.a.C28388a c28388a = aVar.f147995l;
        C19956Ec c19956EcMo130023a = c28388a != null ? this.f148566a.mo130023a(c28388a) : null;
        C20782kg.k.a.C28388a c28388a2 = aVar.f147996m;
        C19956Ec c19956EcMo130023a2 = c28388a2 != null ? this.f148566a.mo130023a(c28388a2) : null;
        C20782kg.k.a.C28388a c28388a3 = aVar.f147997n;
        C19956Ec c19956EcMo130023a3 = c28388a3 != null ? this.f148566a.mo130023a(c28388a3) : null;
        C20782kg.k.a.C28388a c28388a4 = aVar.f147998o;
        C19956Ec c19956EcMo130023a4 = c28388a4 != null ? this.f148566a.mo130023a(c28388a4) : null;
        C20782kg.k.a.b bVar = aVar.f147999p;
        return new C20355Uc(aVar.f147985b, aVar.f147986c, aVar.f147987d, aVar.f147988e, aVar.f147989f, aVar.f147990g, aVar.f147991h, aVar.f147994k, aVar.f147992i, aVar.f147993j, aVar.f148000q, aVar.f148001r, c19956EcMo130023a, c19956EcMo130023a2, c19956EcMo130023a3, c19956EcMo130023a4, bVar != null ? this.f148567b.mo130023a(bVar) : null);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.k.a mo130024b(@NonNull C20355Uc c20355Uc) {
        C20782kg.k.a aVar = new C20782kg.k.a();
        aVar.f147985b = c20355Uc.f146397a;
        aVar.f147986c = c20355Uc.f146398b;
        aVar.f147987d = c20355Uc.f146399c;
        aVar.f147988e = c20355Uc.f146400d;
        aVar.f147989f = c20355Uc.f146401e;
        aVar.f147990g = c20355Uc.f146402f;
        aVar.f147991h = c20355Uc.f146403g;
        aVar.f147994k = c20355Uc.f146404h;
        aVar.f147992i = c20355Uc.f146405i;
        aVar.f147993j = c20355Uc.f146406j;
        aVar.f148000q = c20355Uc.f146407k;
        aVar.f148001r = c20355Uc.f146408l;
        C19956Ec c19956Ec = c20355Uc.f146409m;
        if (c19956Ec != null) {
            aVar.f147995l = this.f148566a.mo130024b(c19956Ec);
        }
        C19956Ec c19956Ec2 = c20355Uc.f146410n;
        if (c19956Ec2 != null) {
            aVar.f147996m = this.f148566a.mo130024b(c19956Ec2);
        }
        C19956Ec c19956Ec3 = c20355Uc.f146411o;
        if (c19956Ec3 != null) {
            aVar.f147997n = this.f148566a.mo130024b(c19956Ec3);
        }
        C19956Ec c19956Ec4 = c20355Uc.f146412p;
        if (c19956Ec4 != null) {
            aVar.f147998o = this.f148566a.mo130024b(c19956Ec4);
        }
        C20081Jc c20081Jc = c20355Uc.f146413q;
        if (c20081Jc != null) {
            aVar.f147999p = this.f148567b.mo130024b(c20081Jc);
        }
        return aVar;
    }
}
