package io.appmetrica.analytics.impl;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.da */
/* JADX INFO: loaded from: classes11.dex */
public final class C24048da extends AbstractC23674O4 {
    public C24048da(C23602L4 c23602l4) {
        super(c23602l4);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23674O4
    /* JADX INFO: renamed from: a */
    public final boolean mo144431a(@NonNull C23794T5 c23794t5, @NonNull C23530I4 c23530i4) {
        Bundle bundle = c23794t5.f163870m;
        this.f163644a.m144323a(bundle != null ? (C23823Ua) bundle.getParcelable("io.appmetrica.analytics.impl.IdentifiersData") : null);
        return false;
    }
}
