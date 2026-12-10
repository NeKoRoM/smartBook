package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.secure.C27720a;
import ru.yoomoney.sdk.kassa.payments.secure.C27724e;
import ru.yoomoney.sdk.kassa.payments.secure.C27727h;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.f1 */
/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27209f1 implements Factory<C27724e> {

    /* JADX INFO: renamed from: a */
    public final C27206e1 f192487a;

    /* JADX INFO: renamed from: b */
    public final Provider f192488b;

    /* JADX INFO: renamed from: c */
    public final Provider f192489c;

    public C27209f1(C27206e1 c27206e1, Provider provider, Provider provider2) {
        this.f192487a = c27206e1;
        this.f192488b = provider;
        this.f192489c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27206e1 c27206e1 = this.f192487a;
        C27727h ivStorage = (C27727h) this.f192488b.get();
        C27720a keyStorage = (C27720a) this.f192489c.get();
        c27206e1.getClass();
        Intrinsics.m151744j(ivStorage, "ivStorage");
        Intrinsics.m151744j(keyStorage, "keyStorage");
        return (C27724e) Preconditions.m143820e(new C27724e(new C27194a1(keyStorage), new C27197b1(ivStorage)));
    }
}
