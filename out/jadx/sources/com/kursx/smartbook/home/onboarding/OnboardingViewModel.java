package com.kursx.smartbook.home.onboarding;

import androidx.p504lifecycle.ViewModel;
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
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.assisted.AssistedFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001:\u000212BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, m150671d2 = {"Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "newsPrefs", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "deviceIds", "Lcom/kursx/smartbook/onyx/EInkApi;", "eInkApi", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "<init>", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/news/UpdatesPrefs;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/interfaces/DeviceIds;Lcom/kursx/smartbook/onyx/EInkApi;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/common/CommonRouter;)V", "", "", "languages", "", "g", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/Preferences;", "f", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "h", "Lcom/kursx/smartbook/shared/LanguageStorage;", "i", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "j", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/onyx/EInkApi;", "l", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "m", "Lcom/kursx/smartbook/common/CommonRouter;", "PreferencesClearedException", "Factory", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OnboardingViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final UpdatesPrefs newsPrefs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DeviceIds deviceIds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final EInkApi eInkApi;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final CommonRouter commonRouter;

    /* JADX INFO: loaded from: classes8.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel$Factory;", "", "Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel;", "a", "()Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        OnboardingViewModel mo99723a();
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel$PreferencesClearedException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "<init>", "()V", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class PreferencesClearedException extends IllegalStateException {
    }

    public OnboardingViewModel(FirebaseRemoteConfig remoteConfig, Preferences prefs, UpdatesPrefs newsPrefs, RegionManagerImpl regionManager, LanguageStorage languageStorage, AnalyticsImpl analytics, DeviceIds deviceIds, EInkApi eInkApi, EncrDataImpl encrData, CommonRouter commonRouter) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(newsPrefs, "newsPrefs");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(deviceIds, "deviceIds");
        Intrinsics.m151744j(eInkApi, "eInkApi");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(commonRouter, "commonRouter");
        this.remoteConfig = remoteConfig;
        this.prefs = prefs;
        this.newsPrefs = newsPrefs;
        this.regionManager = regionManager;
        this.languageStorage = languageStorage;
        this.analytics = analytics;
        this.deviceIds = deviceIds;
        this.eInkApi = eInkApi;
        this.encrData = encrData;
        this.commonRouter = commonRouter;
    }

    /* JADX INFO: renamed from: g */
    public final Object m103320g(List list, Continuation continuation) {
        Object objMo101019b = this.commonRouter.mo101019b(list, continuation);
        return objMo101019b == IntrinsicsKt.m151432f() ? objMo101019b : Unit.f175455a;
    }
}
