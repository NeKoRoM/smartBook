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
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.e */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27830e implements Factory<AccountRepository> {

    /* JADX INFO: renamed from: a */
    public final C27829d f194051a;

    /* JADX INFO: renamed from: b */
    public final Provider f194052b;

    /* JADX INFO: renamed from: c */
    public final Provider f194053c;

    public C27830e(C27829d c27829d, Factory factory, Provider provider) {
        this.f194051a = c27829d;
        this.f194052b = factory;
        this.f194053c = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27829d c27829d = this.f194051a;
        Context context = (Context) this.f194052b.get();
        InterfaceC27271a hostProvider = (InterfaceC27271a) this.f194053c.get();
        c27829d.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(hostProvider, "hostProvider");
        YooMoneyAuth yooMoneyAuth = YooMoneyAuth.INSTANCE;
        String strMo167014c = hostProvider.mo167014c();
        String strMo167014c2 = (strMo167014c == null || strMo167014c.length() == 0) ? null : hostProvider.mo167014c();
        String strMo167014c3 = hostProvider.mo167014c();
        return (AccountRepository) Preconditions.m143820e(YooMoneyAuth.provideAccountRepository$default(yooMoneyAuth, context, strMo167014c2, !(strMo167014c3 == null || strMo167014c3.length() == 0), null, 8, null));
    }
}
