package ru.yoomoney.sdk.kassa.payments.userAuth.p474di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.transferData.TransferDataRepository;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.i */
/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27834i implements Factory<TransferDataRepository> {

    /* JADX INFO: renamed from: a */
    public final C27829d f194060a;

    /* JADX INFO: renamed from: b */
    public final Provider f194061b;

    /* JADX INFO: renamed from: c */
    public final Provider f194062c;

    /* JADX INFO: renamed from: d */
    public final Provider f194063d;

    public C27834i(C27829d c27829d, Factory factory, Provider provider, Provider provider2) {
        this.f194060a = c27829d;
        this.f194061b = factory;
        this.f194062c = provider;
        this.f194063d = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27829d c27829d = this.f194060a;
        Context context = (Context) this.f194061b.get();
        PaymentParameters paymentParameters = (PaymentParameters) this.f194062c.get();
        InterfaceC27271a hostProvider = (InterfaceC27271a) this.f194063d.get();
        c27829d.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(hostProvider, "hostProvider");
        YooMoneyAuth yooMoneyAuth = YooMoneyAuth.INSTANCE;
        String authCenterClientId = paymentParameters.getAuthCenterClientId();
        if (authCenterClientId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String strMo167014c = hostProvider.mo167014c();
        String strMo167014c2 = (strMo167014c == null || strMo167014c.length() == 0) ? null : hostProvider.mo167014c();
        String strMo167014c3 = hostProvider.mo167014c();
        return (TransferDataRepository) Preconditions.m143820e(yooMoneyAuth.provideTransferDataRepository(context, authCenterClientId, (16 & 4) != 0 ? null : strMo167014c2, (16 & 8) != 0 ? false : !(strMo167014c3 == null || strMo167014c3.length() == 0), (16 & 16) != 0 ? null : null));
    }
}
