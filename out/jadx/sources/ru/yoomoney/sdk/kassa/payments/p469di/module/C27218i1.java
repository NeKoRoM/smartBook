package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.SharedPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.secure.C27727h;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.i1 */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27218i1 implements Factory<C27727h> {

    /* JADX INFO: renamed from: a */
    public final C27206e1 f192506a;

    /* JADX INFO: renamed from: b */
    public final Provider f192507b;

    public C27218i1(C27206e1 c27206e1, C27257z0 c27257z0) {
        this.f192506a = c27206e1;
        this.f192507b = c27257z0;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27206e1 c27206e1 = this.f192506a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f192507b.get();
        c27206e1.getClass();
        Intrinsics.m151744j(sharedPreferences, "sharedPreferences");
        return (C27727h) Preconditions.m143820e(new C27727h(sharedPreferences));
    }
}
