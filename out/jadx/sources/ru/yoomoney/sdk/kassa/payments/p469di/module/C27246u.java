package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.payment.C27430d;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27431e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.u */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27246u implements Factory<InterfaceC27431e> {

    /* JADX INFO: renamed from: a */
    public final C27240r f192569a;

    /* JADX INFO: renamed from: b */
    public final Provider f192570b;

    public C27246u(C27240r c27240r, Provider provider) {
        this.f192569a = c27240r;
        this.f192570b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27240r c27240r = this.f192569a;
        C27430d repository = (C27430d) this.f192570b.get();
        c27240r.getClass();
        Intrinsics.m151744j(repository, "repository");
        return (InterfaceC27431e) Preconditions.m143820e(repository);
    }
}
