package io.appmetrica.analytics.impl;

import androidx.annotation.VisibleForTesting;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Fe */
/* JADX INFO: loaded from: classes13.dex */
public final class C23468Fe implements InterfaceC24190ii {

    /* JADX INFO: renamed from: a */
    public final C24395qe f163231a;

    public C23468Fe() {
        this(C24235ka.m145367h().m145391w());
    }

    @VisibleForTesting
    public C23468Fe(@NotNull C24395qe c24395qe) {
        this.f163231a = c24395qe;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24190ii
    /* JADX INFO: renamed from: a */
    public final boolean mo144163a() {
        return this.f163231a.m145731i();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24190ii
    /* JADX INFO: renamed from: b */
    public final void mo144164b() {
        this.f163231a.m145730h().m145629b();
    }
}
