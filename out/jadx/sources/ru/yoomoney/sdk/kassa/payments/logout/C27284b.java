package ru.yoomoney.sdk.kassa.payments.logout;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.contract.p468di.C27103a;
import ru.yoomoney.sdk.kassa.payments.contract.p468di.C27104b;
import ru.yoomoney.sdk.kassa.payments.model.C27366a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;
import ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.logout.b */
/* JADX INFO: loaded from: classes11.dex */
public final class C27284b implements InterfaceC27283a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27428b f192618a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27823b0 f192619b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27561g1 f192620c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC27429c f192621d;

    /* JADX INFO: renamed from: e */
    public final C27729a f192622e;

    /* JADX INFO: renamed from: f */
    public final Function0 f192623f;

    /* JADX INFO: renamed from: g */
    public final Function1 f192624g;

    public C27284b(InterfaceC27428b currentUserRepository, C27728i userAuthInfoRepository, InterfaceC27561g1 paymentAuthTokenRepository, InterfaceC27429c loadedPaymentOptionListRepository, C27729a profilingSessionIdStorage, C27103a removeKeys, C27104b revokeUserAuthToken) {
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.m151744j(paymentAuthTokenRepository, "paymentAuthTokenRepository");
        Intrinsics.m151744j(loadedPaymentOptionListRepository, "loadedPaymentOptionListRepository");
        Intrinsics.m151744j(profilingSessionIdStorage, "profilingSessionIdStorage");
        Intrinsics.m151744j(removeKeys, "removeKeys");
        Intrinsics.m151744j(revokeUserAuthToken, "revokeUserAuthToken");
        this.f192618a = currentUserRepository;
        this.f192619b = userAuthInfoRepository;
        this.f192620c = paymentAuthTokenRepository;
        this.f192621d = loadedPaymentOptionListRepository;
        this.f192622e = profilingSessionIdStorage;
        this.f192623f = removeKeys;
        this.f192624g = revokeUserAuthToken;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27283a
    /* JADX INFO: renamed from: a */
    public final Unit mo167021a() {
        String strMo167149c = this.f192619b.mo167149c();
        this.f192619b.mo167147a(null);
        this.f192619b.mo167151e(null);
        this.f192619b.mo167148b(null);
        this.f192619b.mo167146a();
        this.f192620c.mo167094d(null);
        this.f192622e.f193783a = null;
        this.f192618a.mo166993a(C27366a.f192702a);
        this.f192623f.invoke();
        this.f192621d.mo167049a(false);
        this.f192624g.invoke(strMo167149c);
        return Unit.f175455a;
    }
}
