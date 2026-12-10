package io.appmetrica.analytics.impl;

import androidx.annotation.WorkerThread;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rf */
/* JADX INFO: loaded from: classes2.dex */
public final class C24422rf implements InterfaceC23565Jf {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24474tf f165644a;

    public C24422rf(C24474tf c24474tf) {
        this.f165644a = c24474tf;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23565Jf
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo144284a(@Nullable C23445Ef c23445Ef) {
        C24474tf c24474tf = this.f165644a;
        C24474tf.m145836a(c24474tf, c23445Ef, (InterfaceC24266lf) c24474tf.f165775e.getValue());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23565Jf
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo144285a(@NotNull Throwable th) {
        C24474tf c24474tf = this.f165644a;
        C24474tf.m145836a(c24474tf, null, (InterfaceC24266lf) c24474tf.f165775e.getValue());
    }
}
