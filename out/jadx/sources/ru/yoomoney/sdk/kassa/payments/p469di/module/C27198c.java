package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.C27258a;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.c */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27198c implements Factory<InterfaceC27259b> {

    /* JADX INFO: renamed from: a */
    public final C27192a f192466a;

    /* JADX INFO: renamed from: b */
    public final Provider f192467b;

    public C27198c(C27192a c27192a, Provider provider) {
        this.f192466a = c27192a;
        this.f192467b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27192a c27192a = this.f192466a;
        Context context = (Context) this.f192467b.get();
        c27192a.getClass();
        Intrinsics.m151744j(context, "context");
        return (InterfaceC27259b) Preconditions.m143820e(new C27258a(context));
    }
}
