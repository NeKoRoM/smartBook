package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y */
/* JADX INFO: loaded from: classes14.dex */
public final class C23908Y implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23812U f164175a;

    /* JADX INFO: renamed from: b */
    public final C24231k6 f164176b;

    public C23908Y() {
        this(new C23812U(new C24481tm()), new C24231k6());
    }

    public C23908Y(C23812U c23812u, C24231k6 c24231k6) {
        this.f164175a = c23812u;
        this.f164176b = c24231k6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23866W5 fromModel(@NonNull C23884X c23884x) {
        C23866W5 c23866w5 = new C23866W5();
        c23866w5.f164018a = this.f164175a.fromModel(c23884x.f164090a);
        String str = c23884x.f164091b;
        if (str != null) {
            c23866w5.f164019b = str;
        }
        c23866w5.f164020c = this.f164176b.m144218a(c23884x.f164092c);
        return c23866w5;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23884X m144763a(@NonNull C23866W5 c23866w5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
