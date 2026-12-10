package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i2 */
/* JADX INFO: loaded from: classes.dex */
class C20714i2 implements InterfaceC19889Bk {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C20383Vf f147580a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C20741j2 f147581b;

    C20714i2(C20741j2 c20741j2, C20383Vf c20383Vf) {
        this.f147581b = c20741j2;
        this.f147580a = c20383Vf;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19889Bk
    /* JADX INFO: renamed from: a */
    public void mo130011a(C19864Ak c19864Ak) {
        C20383Vf c20383Vf = this.f147580a;
        List<C21056uk> listM130047c = c19864Ak.m130047c();
        if (C20345U2.m131423b(listM130047c)) {
            return;
        }
        c20383Vf.f146498e = new C20383Vf.e[listM130047c.size()];
        for (int i3 = 0; i3 < listM130047c.size(); i3++) {
            C21056uk c21056uk = listM130047c.get(i3);
            C20383Vf.e[] eVarArr = c20383Vf.f146498e;
            int i4 = C20579d2.f147164e;
            C20383Vf.e eVar = new C20383Vf.e();
            if (c21056uk.m133128b() != null) {
                eVar.f146567b = c21056uk.m133128b().intValue();
            }
            if (c21056uk.m133129c() != null) {
                eVar.f146568c = c21056uk.m133129c().intValue();
            }
            if (!TextUtils.isEmpty(c21056uk.m133127a())) {
                eVar.f146569d = c21056uk.m133127a();
            }
            eVar.f146570e = c21056uk.m133130d();
            eVarArr[i3] = eVar;
            this.f147581b.f147643x += C20520b.m131811a(c20383Vf.f146498e[i3]);
            this.f147581b.f147643x += C20520b.m131817c(10);
        }
    }
}
