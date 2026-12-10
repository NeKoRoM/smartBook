package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v2 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24513v2 extends AbstractC23600L2 {
    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24487u2 toState(@NonNull byte[] bArr) throws IOException {
        return (C24487u2) MessageNano.mergeFrom(new C24487u2(), bArr);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2
    @NonNull
    /* JADX INFO: renamed from: a */
    public final MessageNano defaultValue() {
        return new C24487u2();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C24487u2 m145909b() {
        return new C24487u2();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object defaultValue() {
        return new C24487u2();
    }
}
