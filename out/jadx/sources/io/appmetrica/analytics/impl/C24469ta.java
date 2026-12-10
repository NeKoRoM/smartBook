package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ta */
/* JADX INFO: loaded from: classes11.dex */
public final class C24469ta implements HostRetryInfoProvider {

    /* JADX INFO: renamed from: a */
    public final C24395qe f165765a;

    /* JADX INFO: renamed from: b */
    public final EnumC24342od f165766b;

    public C24469ta(@NotNull C24395qe c24395qe, @NotNull EnumC24342od enumC24342od) {
        this.f165765a = c24395qe;
        this.f165766b = enumC24342od;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider
    public final long getLastAttemptTimeSeconds() {
        return this.f165765a.m145716a(this.f165766b, 0L);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider
    public final int getNextSendAttemptNumber() {
        return this.f165765a.m145713a(this.f165766b, 1);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider
    public final void saveLastAttemptTimeSeconds(long j3) {
        this.f165765a.m145720b(this.f165766b, j3).m145629b();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider
    public final void saveNextSendAttemptNumber(int i3) {
        this.f165765a.m145719b(this.f165766b, i3).m145629b();
    }
}
