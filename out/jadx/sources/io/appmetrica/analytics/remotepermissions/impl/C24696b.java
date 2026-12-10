package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.remotepermissions.impl.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C24696b implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24697c f166329a = new C24697c();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24695a toModel(@NotNull byte[] bArr) {
        return this.f166329a.toModel((C24700f) MessageNano.mergeFrom(new C24700f(), bArr));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final byte[] m146055a(@NotNull C24695a c24695a) {
        return MessageNano.toByteArray(this.f166329a.fromModel(c24695a));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f166329a.fromModel((C24695a) obj));
    }
}
