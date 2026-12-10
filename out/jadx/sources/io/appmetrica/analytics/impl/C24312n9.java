package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n9 */
/* JADX INFO: loaded from: classes10.dex */
public final class C24312n9 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24260l9 fromModel(@NonNull C24286m9 c24286m9) {
        C24260l9 c24260l9 = new C24260l9();
        String str = c24286m9.f165317a;
        if (str != null) {
            c24260l9.f165270a = str.getBytes();
        }
        return c24260l9;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24286m9 toModel(@NonNull C24260l9 c24260l9) {
        return new C24286m9(new String(c24260l9.f165270a));
    }
}
