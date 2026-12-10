package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r;
import ru.yoomoney.sdk.kassa.payments.secure.C27720a;
import ru.yoomoney.sdk.kassa.payments.secure.C27726g;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.h1 */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27215h1 implements Factory<C27720a> {

    /* JADX INFO: renamed from: a */
    public final C27206e1 f192503a;

    /* JADX INFO: renamed from: b */
    public final Provider f192504b;

    /* JADX INFO: renamed from: c */
    public final Provider f192505c;

    public C27215h1(C27206e1 c27206e1, Provider provider, Provider provider2) {
        this.f192503a = c27206e1;
        this.f192504b = provider;
        this.f192505c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27206e1 c27206e1 = this.f192503a;
        Context context = (Context) this.f192504b.get();
        InterfaceC27341r errorReporter = (InterfaceC27341r) this.f192505c.get();
        c27206e1.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        return (C27720a) Preconditions.m143820e(new C27720a(context, C27726g.m167143a(context), errorReporter));
    }
}
