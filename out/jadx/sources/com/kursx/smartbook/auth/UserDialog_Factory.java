package com.kursx.smartbook.auth;

import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.interfaces.RefreshUserUseCase;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class UserDialog_Factory implements Factory<UserDialog> {

    /* JADX INFO: renamed from: a */
    private final Provider f105825a;

    /* JADX INFO: renamed from: b */
    private final Provider f105826b;

    /* JADX INFO: renamed from: c */
    private final Provider f105827c;

    /* JADX INFO: renamed from: d */
    private final Provider f105828d;

    /* JADX INFO: renamed from: b */
    public static UserDialog m100151b(Router router, Profile profile, RefreshUserUseCase refreshUserUseCase, PurchasesChecker purchasesChecker) {
        return new UserDialog(router, profile, refreshUserUseCase, purchasesChecker);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UserDialog get() {
        return m100151b((Router) this.f105825a.get(), (Profile) this.f105826b.get(), (RefreshUserUseCase) this.f105827c.get(), (PurchasesChecker) this.f105828d.get());
    }
}
