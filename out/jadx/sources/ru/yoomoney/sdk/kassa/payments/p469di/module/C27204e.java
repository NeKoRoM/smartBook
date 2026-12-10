package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.e */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27204e implements Factory<C27729a> {

    /* JADX INFO: renamed from: a */
    public final C27192a f192480a;

    public C27204e(C27192a c27192a) {
        this.f192480a = c27192a;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f192480a.getClass();
        return (C27729a) Preconditions.m143820e(new C27729a());
    }
}
