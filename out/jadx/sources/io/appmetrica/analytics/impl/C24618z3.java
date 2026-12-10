package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24618z3 implements InterfaceC23940Z7 {

    /* JADX INFO: renamed from: a */
    public final C23333A3 f166049a;

    public C24618z3() {
        this(new C23333A3());
    }

    public C24618z3(C23333A3 c23333a3) {
        this.f166049a = c23333a3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24592y3 m145985a(@NonNull List<C23806Th> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C23806Th> fromModel(@NonNull C24592y3 c24592y3) {
        C24441s8 c24441s8 = new C24441s8();
        c24441s8.f165688e = new C23992b8();
        C23806Th c23806ThFromModel = this.f166049a.fromModel(c24592y3.f165982b);
        c24441s8.f165688e.f164413a = (C24019c8) c23806ThFromModel.f163885a;
        c24441s8.f165684a = c24592y3.f165981a;
        return Collections.singletonList(new C23806Th(c24441s8, new C24410r3(C24410r3.m145761b(c23806ThFromModel))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
