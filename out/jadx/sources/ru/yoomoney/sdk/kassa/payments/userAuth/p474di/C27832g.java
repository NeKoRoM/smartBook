package ru.yoomoney.sdk.kassa.payments.userAuth.p474di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.auth.transferData.TransferDataRepository;
import ru.yoomoney.sdk.kassa.payments.userAuth.C27822b;
import ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27820a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.g */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27832g implements Factory<InterfaceC27820a> {

    /* JADX INFO: renamed from: a */
    public final C27829d f194057a;

    /* JADX INFO: renamed from: b */
    public final Provider f194058b;

    public C27832g(C27829d c27829d, Provider provider) {
        this.f194057a = c27829d;
        this.f194058b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27829d c27829d = this.f194057a;
        TransferDataRepository transferDataRepository = (TransferDataRepository) this.f194058b.get();
        c27829d.getClass();
        Intrinsics.m151744j(transferDataRepository, "transferDataRepository");
        return (InterfaceC27820a) Preconditions.m143820e(new C27822b(transferDataRepository));
    }
}
