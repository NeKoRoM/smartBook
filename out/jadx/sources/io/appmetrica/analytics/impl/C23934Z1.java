package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z1 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23934Z1 extends AbstractC23600L2 {
    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23910Y1 toState(@NonNull byte[] bArr) throws IOException {
        return (C23910Y1) MessageNano.mergeFrom(new C23910Y1(), bArr);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2
    @NonNull
    /* JADX INFO: renamed from: a */
    public final MessageNano defaultValue() {
        return new C23910Y1();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C23910Y1 m144803b() {
        return new C23910Y1();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object defaultValue() {
        return new C23910Y1();
    }
}
