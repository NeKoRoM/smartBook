package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.secure.C27720a;
import ru.yoomoney.sdk.kassa.payments.secure.C27725f;
import ru.yoomoney.sdk.kassa.payments.secure.C27727h;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.g1 */
/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27212g1 implements Factory<C27725f> {

    /* JADX INFO: renamed from: a */
    public final C27206e1 f192492a;

    /* JADX INFO: renamed from: b */
    public final Provider f192493b;

    /* JADX INFO: renamed from: c */
    public final Provider f192494c;

    public C27212g1(C27206e1 c27206e1, Provider provider, Provider provider2) {
        this.f192492a = c27206e1;
        this.f192493b = provider;
        this.f192494c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27206e1 c27206e1 = this.f192492a;
        C27727h ivStorage = (C27727h) this.f192493b.get();
        C27720a keyStorage = (C27720a) this.f192494c.get();
        c27206e1.getClass();
        Intrinsics.m151744j(ivStorage, "ivStorage");
        Intrinsics.m151744j(keyStorage, "keyStorage");
        return (C27725f) Preconditions.m143820e(new C27725f(new C27200c1(keyStorage), new C27203d1(ivStorage)));
    }
}
