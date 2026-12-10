package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Fl */
/* JADX INFO: loaded from: classes12.dex */
public final class C23475Fl implements ProtobufConverter {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23451El m144171a(@NotNull C24558wl c24558wl) {
        return new C23451El(c24558wl.f165920a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24558wl fromModel(@NotNull C23451El c23451El) {
        C24558wl c24558wl = new C24558wl();
        c24558wl.f165920a = c23451El.f163208a;
        return c24558wl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new C23451El(((C24558wl) obj).f165920a);
    }
}
