package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ph */
/* JADX INFO: loaded from: classes14.dex */
public final class C23711Ph extends AbstractC23674O4 {
    public C23711Ph(C23602L4 c23602l4) {
        super(c23602l4);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23674O4
    /* JADX INFO: renamed from: a */
    public final boolean mo144431a(@NonNull C23794T5 c23794t5, @NonNull C23530I4 c23530i4) {
        Bundle bundle = c23794t5.f163870m;
        this.f163644a.f163526l.m144224a(new C23578K4(bundle != null ? (ResultReceiver) bundle.getParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver") : null));
        return false;
    }
}
