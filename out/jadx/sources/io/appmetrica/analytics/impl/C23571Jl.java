package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Jl */
/* JADX INFO: loaded from: classes11.dex */
public final class C23571Jl implements ProtobufConverter {
    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23547Il m144289a(@NonNull C24584xl c24584xl) {
        return new C23547Il(c24584xl.f165971a);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24584xl m144290a(@NonNull C23547Il c23547Il) {
        C24584xl c24584xl = new C24584xl();
        c24584xl.f165971a = c23547Il.f163419a;
        return c24584xl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object fromModel(@NonNull Object obj) {
        C24584xl c24584xl = new C24584xl();
        c24584xl.f165971a = ((C23547Il) obj).f163419a;
        return c24584xl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        return new C23547Il(((C24584xl) obj).f165971a);
    }
}
