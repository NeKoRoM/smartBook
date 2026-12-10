package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ze */
/* JADX INFO: loaded from: classes12.dex */
public final class C24629ze extends AbstractC23600L2 {
    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23444Ee toState(@NonNull byte[] bArr) throws IOException {
        return (C23444Ee) MessageNano.mergeFrom(new C23444Ee(), bArr);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2
    @NonNull
    /* JADX INFO: renamed from: a */
    public final MessageNano defaultValue() {
        return new C23444Ee();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C23444Ee m145993b() {
        return new C23444Ee();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    public final Object defaultValue() {
        return new C23444Ee();
    }
}
