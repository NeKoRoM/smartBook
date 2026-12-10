package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Tf */
/* JADX INFO: loaded from: classes12.dex */
public final class C23804Tf implements InterfaceC23605L7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24150h5 f163883a;

    public C23804Tf(@NonNull InterfaceC24150h5 interfaceC24150h5) {
        this.f163883a = interfaceC24150h5;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final InterfaceC24150h5 m144628a() {
        return this.f163883a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23605L7
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C23780Sf mo144344a(@NonNull Context context, @NonNull C23937Z4 c23937z4, @NonNull C23409D4 c23409d4) {
        return new C23780Sf(context, c23937z4, c23409d4, this.f163883a, new C23962a5(), C23546Ik.m144266a());
    }
}
