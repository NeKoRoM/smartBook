package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Qd */
/* JADX INFO: loaded from: classes11.dex */
public final class C23731Qd implements ProtobufConverter {
    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23707Pd m144494a(@NonNull C24532vl c24532vl) {
        return new C23707Pd(c24532vl.f165882a, c24532vl.f165883b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24532vl fromModel(@NonNull C23707Pd c23707Pd) {
        C24532vl c24532vl = new C24532vl();
        c24532vl.f165882a = c23707Pd.f163713a;
        c24532vl.f165883b = c23707Pd.f163714b;
        return c24532vl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        C24532vl c24532vl = (C24532vl) obj;
        return new C23707Pd(c24532vl.f165882a, c24532vl.f165883b);
    }
}
