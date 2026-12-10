package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i6 */
/* JADX INFO: loaded from: classes13.dex */
class C20718i6 implements InterfaceC20614ea<C20691h6, C20620eg> {
    C20718i6() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20620eg mo130024b(@NonNull C20691h6 c20691h6) {
        C20620eg c20620eg = new C20620eg();
        c20620eg.f147322e = new int[c20691h6.m132217b().size()];
        Iterator<Integer> it = c20691h6.m132217b().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c20620eg.f147322e[i3] = it.next().intValue();
            i3++;
        }
        c20620eg.f147321d = c20691h6.m132219c();
        c20620eg.f147320c = c20691h6.m132220d();
        c20620eg.f147319b = c20691h6.m132221e();
        return c20620eg;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C20691h6 mo130023a(@NonNull C20620eg c20620eg) {
        return new C20691h6(c20620eg.f147319b, c20620eg.f147320c, c20620eg.f147321d, C20345U2.m131412a(c20620eg.f147322e));
    }
}
