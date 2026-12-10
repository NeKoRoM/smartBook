package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.SharedPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.extensions.C27268i;
import ru.yoomoney.sdk.kassa.payments.secure.C27724e;
import ru.yoomoney.sdk.kassa.payments.secure.C27725f;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.k1 */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27224k1 implements Factory<C27728i> {

    /* JADX INFO: renamed from: a */
    public final C27221j1 f192523a;

    /* JADX INFO: renamed from: b */
    public final Provider f192524b;

    /* JADX INFO: renamed from: c */
    public final Provider f192525c;

    /* JADX INFO: renamed from: d */
    public final Provider f192526d;

    public C27224k1(C27221j1 c27221j1, Provider provider, Provider provider2, Provider provider3) {
        this.f192523a = c27221j1;
        this.f192524b = provider;
        this.f192525c = provider2;
        this.f192526d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27221j1 c27221j1 = this.f192523a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f192524b.get();
        C27725f encrypter = (C27725f) this.f192525c.get();
        C27724e decrypter = (C27724e) this.f192526d.get();
        c27221j1.getClass();
        Intrinsics.m151744j(sharedPreferences, "sharedPreferences");
        Intrinsics.m151744j(encrypter, "encrypter");
        Intrinsics.m151744j(decrypter, "decrypter");
        C27728i c27728i = new C27728i(sharedPreferences, encrypter, decrypter);
        if (c27221j1.f192514a) {
            c27728i.f193782d = null;
            C27268i.m167006b(c27728i.f193779a, "paymentAuthToken", null);
            C27268i.m167006b(c27728i.f193779a, "isYooUserRemember", null);
        }
        return (C27728i) Preconditions.m143820e(c27728i);
    }
}
