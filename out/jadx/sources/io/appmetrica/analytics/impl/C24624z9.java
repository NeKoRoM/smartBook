package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z9 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24624z9 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24454sl fromModel(@Nullable C24598y9 c24598y9) {
        C24454sl c24454sl = new C24454sl();
        if (c24598y9 != null) {
            c24454sl.f165716a = c24598y9.f165994a;
        }
        return c24454sl;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24598y9 m145989a(@NotNull C24454sl c24454sl) {
        return new C24598y9(c24454sl.f165716a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new C24598y9(((C24454sl) obj).f165716a);
    }
}
