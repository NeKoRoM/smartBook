package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fk */
/* JADX INFO: loaded from: classes10.dex */
public final class C24111fk implements InterfaceC23940Z7 {

    /* JADX INFO: renamed from: a */
    public final C23803Te f164809a;

    /* JADX INFO: renamed from: b */
    public final C24526vf f164810b;

    public C24111fk() {
        this(new C23803Te(), new C24526vf());
    }

    public C24111fk(C23803Te c23803Te, C24526vf c24526vf) {
        this.f164809a = c23803Te;
        this.f164810b = c24526vf;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24084ek m145147a(@NonNull List<C23806Th> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C23806Th> fromModel(@NonNull C24084ek c24084ek) {
        C23806Th c23806ThFromModel;
        C24441s8 c24441s8 = new C24441s8();
        c24441s8.f165684a = 3;
        c24441s8.f165687d = new C24389q8();
        C23806Th c23806ThFromModel2 = this.f164809a.fromModel(c24084ek.f164724a);
        c24441s8.f165687d.f165570a = (C24259l8) c23806ThFromModel2.f163885a;
        C23685Of c23685Of = c24084ek.f164725b;
        if (c23685Of != null) {
            c23806ThFromModel = this.f164810b.fromModel(c23685Of);
            c24441s8.f165687d.f165571b = (C24311n8) c23806ThFromModel.f163885a;
        } else {
            c23806ThFromModel = null;
        }
        return Collections.singletonList(new C23806Th(c24441s8, new C24410r3(C24410r3.m145761b(c23806ThFromModel2, c23806ThFromModel))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
