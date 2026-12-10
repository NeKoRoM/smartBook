package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w3 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24540w3 implements ProtobufConverter {
    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24402ql m145922a(@NonNull C24488u3 c24488u3) {
        C24402ql c24402ql = new C24402ql();
        c24402ql.f165604a = c24488u3.f165810a;
        return c24402ql;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24488u3 m145923a(@NonNull C24402ql c24402ql) {
        return new C24488u3(c24402ql.f165604a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object fromModel(@NonNull Object obj) {
        C24402ql c24402ql = new C24402ql();
        c24402ql.f165604a = ((C24488u3) obj).f165810a;
        return c24402ql;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        return new C24488u3(((C24402ql) obj).f165604a);
    }
}
