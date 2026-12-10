package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import ru.yoomoney.sdk.kassa.payments.payment.C27430d;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.s */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27242s implements Factory<C27430d> {

    /* JADX INFO: renamed from: a */
    public final C27240r f192562a;

    public C27242s(C27240r c27240r) {
        this.f192562a = c27240r;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f192562a.getClass();
        return (C27430d) Preconditions.m143820e(new C27430d());
    }
}
