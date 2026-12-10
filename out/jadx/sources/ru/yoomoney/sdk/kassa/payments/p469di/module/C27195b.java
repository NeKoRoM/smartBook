package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import ru.yoomoney.sdk.kassa.payments.api.JacksonBaseObjectMapperKt;
import ru.yoomoney.sdk.kassa.payments.api.failures.C27012b;
import ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.b */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27195b implements Factory<InterfaceC27011a> {

    /* JADX INFO: renamed from: a */
    public final C27192a f192462a;

    public C27195b(C27192a c27192a) {
        this.f192462a = c27192a;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f192462a.getClass();
        return (InterfaceC27011a) Preconditions.m143820e(new C27012b(JacksonBaseObjectMapperKt.getJacksonBaseObjectMapper()));
    }
}
