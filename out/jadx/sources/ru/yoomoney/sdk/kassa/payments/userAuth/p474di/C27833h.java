package ru.yoomoney.sdk.kassa.payments.userAuth.p474di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.h */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27833h implements Factory<C27346t0> {

    /* JADX INFO: renamed from: a */
    public final C27829d f194059a;

    public C27833h(C27829d c27829d) {
        this.f194059a = c27829d;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f194059a.getClass();
        return (C27346t0) Preconditions.m143820e(new C27346t0());
    }
}
