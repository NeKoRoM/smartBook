package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.MessageNano;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.P3 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23697P3 extends AbstractC23600L2 {
    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23673O3 toState(@NotNull byte[] bArr) {
        return (C23673O3) MessageNano.mergeFrom(new C23673O3(), bArr);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2
    /* JADX INFO: renamed from: a */
    public final MessageNano defaultValue() {
        return new C23673O3();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C23673O3 m144456b() {
        return new C23673O3();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    public final Object defaultValue() {
        return new C23673O3();
    }
}
