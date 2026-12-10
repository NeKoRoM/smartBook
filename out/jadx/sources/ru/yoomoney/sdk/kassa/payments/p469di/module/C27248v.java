package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27673n2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.v */
/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27248v implements Factory<InterfaceC27669m2> {

    /* JADX INFO: renamed from: a */
    public final C27240r f192571a;

    public C27248v(C27240r c27240r) {
        this.f192571a = c27240r;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f192571a.getClass();
        return (InterfaceC27669m2) Preconditions.m143820e(new C27673n2());
    }
}
