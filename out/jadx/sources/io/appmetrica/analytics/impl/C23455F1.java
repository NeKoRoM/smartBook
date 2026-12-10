package io.appmetrica.analytics.impl;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.F1 */
/* JADX INFO: loaded from: classes10.dex */
public final class C23455F1 implements InterfaceC24348oj {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C23431E1 f163214b = new C23431E1();

    /* JADX INFO: renamed from: c */
    public static final int f163215c = 1;

    /* JADX INFO: renamed from: a */
    public final InterfaceC24199j0 f163216a;

    public C23455F1(@NotNull InterfaceC24199j0 interfaceC24199j0) {
        this.f163216a = interfaceC24199j0;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24348oj
    @WorkerThread
    public final void reportData(int i3, @NotNull Bundle bundle) {
        ((C23381C1) this.f163216a).m144002a(bundle);
    }
}
