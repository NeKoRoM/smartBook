package ru.yoomoney.sdk.kassa.payments.http;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.HostParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C27272b implements InterfaceC27271a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27026e f192606a;

    /* JADX INFO: renamed from: b */
    public final HostParameters f192607b;

    /* JADX INFO: renamed from: c */
    public final boolean f192608c;

    public C27272b(InterfaceC27026e configRepository, HostParameters hostParameters) {
        Intrinsics.m151744j(configRepository, "configRepository");
        Intrinsics.m151744j(hostParameters, "hostParameters");
        this.f192606a = configRepository;
        this.f192607b = hostParameters;
        this.f192608c = hostParameters.getIsDevHost();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a
    /* JADX INFO: renamed from: a */
    public final String mo167012a() {
        return this.f192608c ? this.f192607b.getPaymentAuthorizationHost() : this.f192606a.mo166926a().getYooMoneyPaymentAuthorizationApiEndpoint();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a
    /* JADX INFO: renamed from: b */
    public final String mo167013b() {
        return this.f192608c ? this.f192607b.getHost() : this.f192606a.mo166926a().getYooMoneyApiEndpoint();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a
    /* JADX INFO: renamed from: c */
    public final String mo167014c() {
        return this.f192608c ? this.f192607b.getAuthHost() : this.f192606a.mo166926a().getYooMoneyAuthApiEndpoint();
    }
}
