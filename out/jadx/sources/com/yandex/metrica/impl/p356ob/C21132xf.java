package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xf */
/* JADX INFO: loaded from: classes12.dex */
public class C21132xf implements InterfaceC20916pf {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20017Gn f149207a;

    public C21132xf(@NonNull C20017Gn c20017Gn) {
        this.f149207a = c20017Gn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20916pf
    @Nullable
    /* JADX INFO: renamed from: a */
    public C20509ag.a mo130173a(@NonNull C20009Gf c20009Gf, @NonNull C20509ag.a aVar) {
        if (c20009Gf.m130372a() == this.f149207a.m130388a()) {
            if (c20009Gf.m130373a(aVar.f147012c, new String(aVar.f147011b)) != null) {
                c20009Gf.m130374a(aVar);
            }
        } else if (c20009Gf.m130372a() < this.f149207a.m130388a()) {
            c20009Gf.m130374a(aVar);
            c20009Gf.m130375b();
        }
        return aVar;
    }
}
