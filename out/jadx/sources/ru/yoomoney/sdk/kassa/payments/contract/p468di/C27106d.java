package ru.yoomoney.sdk.kassa.payments.contract.p468di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.logout.C27286d;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27283a;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.di.d */
/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27106d implements Factory<InterfaceC27285c> {

    /* JADX INFO: renamed from: a */
    public final C27105c f192074a;

    /* JADX INFO: renamed from: b */
    public final Provider f192075b;

    public C27106d(C27105c c27105c, Provider provider) {
        this.f192074a = c27105c;
        this.f192075b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27105c c27105c = this.f192074a;
        InterfaceC27283a logoutRepository = (InterfaceC27283a) this.f192075b.get();
        c27105c.getClass();
        Intrinsics.m151744j(logoutRepository, "logoutRepository");
        return (InterfaceC27285c) Preconditions.m143820e(new C27286d(logoutRepository));
    }
}
