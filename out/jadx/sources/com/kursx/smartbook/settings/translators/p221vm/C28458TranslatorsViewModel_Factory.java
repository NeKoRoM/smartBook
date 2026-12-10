package com.kursx.smartbook.settings.translators.p221vm;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.translators.TranslatorsAdapter;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28458TranslatorsViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f117127a;

    /* JADX INFO: renamed from: b */
    private final Provider f117128b;

    /* JADX INFO: renamed from: c */
    private final Provider f117129c;

    /* JADX INFO: renamed from: d */
    private final Provider f117130d;

    /* JADX INFO: renamed from: e */
    private final Provider f117131e;

    /* JADX INFO: renamed from: f */
    private final Provider f117132f;

    /* JADX INFO: renamed from: b */
    public static TranslatorsViewModel m108076b(Preferences preferences, EncrDataImpl encrDataImpl, PurchasesChecker purchasesChecker, TranslatorsAdapter translatorsAdapter, StringResource stringResource, FirebaseRemoteConfig firebaseRemoteConfig) {
        return new TranslatorsViewModel(preferences, encrDataImpl, purchasesChecker, translatorsAdapter, stringResource, firebaseRemoteConfig);
    }

    /* JADX INFO: renamed from: a */
    public TranslatorsViewModel m108077a() {
        return m108076b((Preferences) this.f117127a.get(), (EncrDataImpl) this.f117128b.get(), (PurchasesChecker) this.f117129c.get(), (TranslatorsAdapter) this.f117130d.get(), (StringResource) this.f117131e.get(), (FirebaseRemoteConfig) this.f117132f.get());
    }
}
