package com.kursx.smartbook.home.onboarding;

import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.news.UpdatesPrefs;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.home.onboarding.OnboardingViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28441OnboardingViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f110056a;

    /* JADX INFO: renamed from: b */
    private final Provider f110057b;

    /* JADX INFO: renamed from: c */
    private final Provider f110058c;

    /* JADX INFO: renamed from: d */
    private final Provider f110059d;

    /* JADX INFO: renamed from: e */
    private final Provider f110060e;

    /* JADX INFO: renamed from: f */
    private final Provider f110061f;

    /* JADX INFO: renamed from: g */
    private final Provider f110062g;

    /* JADX INFO: renamed from: h */
    private final Provider f110063h;

    /* JADX INFO: renamed from: i */
    private final Provider f110064i;

    /* JADX INFO: renamed from: j */
    private final Provider f110065j;

    /* JADX INFO: renamed from: b */
    public static OnboardingViewModel m103321b(FirebaseRemoteConfig firebaseRemoteConfig, Preferences preferences, UpdatesPrefs updatesPrefs, RegionManagerImpl regionManagerImpl, LanguageStorage languageStorage, AnalyticsImpl analyticsImpl, DeviceIds deviceIds, EInkApi eInkApi, EncrDataImpl encrDataImpl, CommonRouter commonRouter) {
        return new OnboardingViewModel(firebaseRemoteConfig, preferences, updatesPrefs, regionManagerImpl, languageStorage, analyticsImpl, deviceIds, eInkApi, encrDataImpl, commonRouter);
    }

    /* JADX INFO: renamed from: a */
    public OnboardingViewModel m103322a() {
        return m103321b((FirebaseRemoteConfig) this.f110056a.get(), (Preferences) this.f110057b.get(), (UpdatesPrefs) this.f110058c.get(), (RegionManagerImpl) this.f110059d.get(), (LanguageStorage) this.f110060e.get(), (AnalyticsImpl) this.f110061f.get(), (DeviceIds) this.f110062g.get(), (EInkApi) this.f110063h.get(), (EncrDataImpl) this.f110064i.get(), (CommonRouter) this.f110065j.get());
    }
}
