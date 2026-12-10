package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dk */
/* JADX INFO: loaded from: classes2.dex */
public final class C24058dk implements InterfaceC23940Z7 {

    /* JADX INFO: renamed from: a */
    public final C24347oi f164604a;

    /* JADX INFO: renamed from: b */
    public final C23803Te f164605b;

    public C24058dk() {
        this(new C24347oi(), new C23803Te());
    }

    public C24058dk(C24347oi c24347oi, C23803Te c23803Te) {
        this.f164604a = c24347oi;
        this.f164605b = c23803Te;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24031ck m145041a(@NonNull List<C23806Th> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C23806Th> fromModel(@NonNull C24031ck c24031ck) {
        C24441s8 c24441s8 = new C24441s8();
        c24441s8.f165684a = 2;
        c24441s8.f165686c = new C24363p8();
        C23806Th c23806ThFromModel = this.f164604a.fromModel(c24031ck.f164544b);
        c24441s8.f165686c.f165523b = (C24337o8) c23806ThFromModel.f163885a;
        C23806Th c23806ThFromModel2 = this.f164605b.fromModel(c24031ck.f164543a);
        c24441s8.f165686c.f165522a = (C24259l8) c23806ThFromModel2.f163885a;
        return Collections.singletonList(new C23806Th(c24441s8, new C24410r3(C24410r3.m145761b(c23806ThFromModel, c23806ThFromModel2))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
