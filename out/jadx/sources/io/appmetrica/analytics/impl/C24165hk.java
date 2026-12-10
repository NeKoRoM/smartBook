package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hk */
/* JADX INFO: loaded from: classes3.dex */
public final class C24165hk implements InterfaceC23940Z7 {

    /* JADX INFO: renamed from: a */
    public final C24347oi f164980a;

    public C24165hk() {
        this(new C24347oi());
    }

    public C24165hk(C24347oi c24347oi) {
        this.f164980a = c24347oi;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24138gk m145254a(@NonNull List<C23806Th> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C23806Th> fromModel(@NonNull C24138gk c24138gk) {
        C24441s8 c24441s8 = new C24441s8();
        c24441s8.f165684a = 1;
        c24441s8.f165685b = new C24415r8();
        C23806Th c23806ThFromModel = this.f164980a.fromModel(c24138gk.f164892a);
        c24441s8.f165685b.f165638a = (C24337o8) c23806ThFromModel.f163885a;
        C24410r3 c24410r3 = new C24410r3(C24410r3.m145761b(c23806ThFromModel));
        c23806ThFromModel.f163886b.getBytesTruncated();
        return Collections.singletonList(new C23806Th(c24441s8, c24410r3));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
