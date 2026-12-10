package io.appmetrica.analytics.impl;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24225k0 implements InterfaceC24599ya {

    /* JADX INFO: renamed from: a */
    public final Handler f165149a;

    /* JADX INFO: renamed from: b */
    public final IHandlerExecutor f165150b;

    /* JADX INFO: renamed from: c */
    public final C24437s4 f165151c;

    public C24225k0() {
        IHandlerExecutor iHandlerExecutorM145160a = C24385q4.m145682i().m145689e().m145160a();
        this.f165150b = iHandlerExecutorM145160a;
        this.f165149a = iHandlerExecutorM145160a.getHandler();
        this.f165151c = new C24437s4();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24437s4 mo145224a() {
        return this.f165151c;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    /* JADX INFO: renamed from: a */
    public final void mo145225a(@Nullable AppMetricaConfig appMetricaConfig, @NonNull InterfaceC23728Qa interfaceC23728Qa) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NonNull
    /* JADX INFO: renamed from: b */
    public final Handler mo145226b() {
        return this.f165149a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NonNull
    /* JADX INFO: renamed from: c */
    public final C23790T1 mo145227c() {
        return new C23790T1();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NonNull
    /* JADX INFO: renamed from: d */
    public final C24102fb mo145228d() {
        return new C24102fb();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24599ya
    @NonNull
    public final ICommonExecutor getDefaultExecutor() {
        return this.f165150b;
    }
}
