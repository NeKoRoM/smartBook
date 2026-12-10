package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zl */
/* JADX INFO: loaded from: classes14.dex */
public final class C24636zl extends AbstractC23600L2 {
    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24610yl toState(@NonNull byte[] bArr) throws IOException {
        return (C24610yl) MessageNano.mergeFrom(new C24610yl(), bArr);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23600L2, io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C24610yl defaultValue() {
        C24610yl c24610yl = new C24610yl();
        c24610yl.f166021i = new C24480tl();
        return c24610yl;
    }
}
