package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V */
/* JADX INFO: loaded from: classes3.dex */
public final class C23836V implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24544w7 f163931a;

    /* JADX INFO: renamed from: b */
    public final C24365pa f163932b;

    public C23836V() {
        this(new C24544w7(), new C24365pa(20));
    }

    public C23836V(C24544w7 c24544w7, C24365pa c24365pa) {
        this.f163931a = c24544w7;
        this.f163932b = c24365pa;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull C23860W c23860w) {
        C23965a8 c23965a8 = new C23965a8();
        c23965a8.f164347b = this.f163931a.fromModel(c23860w.f163974a);
        C23548Im c23548ImMo144270a = this.f163932b.mo144270a(c23860w.f163975b);
        c23965a8.f164346a = StringUtils.getUTF8Bytes((String) c23548ImMo144270a.f163420a);
        return new C23806Th(c23965a8, new C24410r3(C24410r3.m145761b(c23548ImMo144270a)));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23860W m144649a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
