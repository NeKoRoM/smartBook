package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fb */
/* JADX INFO: loaded from: classes6.dex */
public class C20642fb {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20253Q9 f147387a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20253Q9 f147388b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20478Za<C19883Be> f147389c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20478Za<C20222P3> f147390d;

    public C20642fb(@NonNull Context context) {
        this(context, InterfaceC20154Ma.b.m130783a(C20222P3.class).mo130781a(context), InterfaceC20154Ma.b.m130783a(C19883Be.class).mo130781a(context), new C20504ab());
    }

    @VisibleForTesting
    C20642fb(@NonNull Context context, @NonNull C20253Q9 c20253q9, @NonNull C20253Q9 c20253q10, @NonNull C20504ab c20504ab) {
        this.f147387a = c20253q9;
        this.f147388b = c20253q10;
        this.f147389c = c20504ab.m131781c(context, C20141Lm.m130726c());
        this.f147390d = c20504ab.m131780b(context, C20141Lm.m130726c());
    }

    /* JADX INFO: renamed from: a */
    public void m132111a(@NonNull C20262Qi c20262Qi) {
        this.f147389c.m131712a((C19883Be) this.f147388b.m130988b(), c20262Qi.m131061m());
        this.f147390d.m131712a((C20222P3) this.f147387a.m130988b(), c20262Qi.m131061m());
    }
}
