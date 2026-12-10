package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b4 */
/* JADX INFO: loaded from: classes7.dex */
public class C20525b4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20875o1 f147068a;

    C20525b4() {
        this(C20219P0.m130902i().m130913j());
    }

    @VisibleForTesting
    C20525b4(@NonNull C20875o1 c20875o1) {
        this.f147068a = c20875o1;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20246Q2<C20471Z3> m131853a(@NonNull C20471Z3 c20471z3, @NonNull C20311Si c20311Si) {
        C20246Q2<C20471Z3> c20246q2 = new C20246Q2<>(c20471z3, new C20461Yi(c20311Si));
        this.f147068a.m132691a(c20246q2);
        return c20246q2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20717i5<AbstractC20690h5, C20471Z3> m131854a(@NonNull C20471Z3 c20471z3) {
        return new C20717i5<>(new C20526b5(c20471z3), c20471z3);
    }
}
