package com.kursx.smartbook.p214di.module;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.applovin.sdk.AppLovinMediationProvider;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.ads.banner.IronSourceBannerAds;
import com.kursx.smartbook.ads.banner.YandexBannerAds;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/di/module/ActivityModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "c", "(Landroid/content/Context;)Lkotlinx/coroutines/CoroutineScope;", "Landroidx/fragment/app/FragmentActivity;", "a", "(Landroid/content/Context;)Landroidx/fragment/app/FragmentActivity;", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/ads/banner/IronSourceBannerAds;", "ironSourceBannerAds", "Lcom/kursx/smartbook/ads/banner/YandexBannerAds;", "yandexBannerAds", "Lcom/kursx/smartbook/ads/banner/BannerAds;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/ads/banner/IronSourceBannerAds;Lcom/kursx/smartbook/ads/banner/YandexBannerAds;)Lcom/kursx/smartbook/ads/banner/BannerAds;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class ActivityModule {

    /* JADX INFO: renamed from: a */
    public static final ActivityModule f108364a = new ActivityModule();

    private ActivityModule() {
    }

    /* JADX INFO: renamed from: a */
    public final FragmentActivity m101859a(Context context) {
        Intrinsics.m151744j(context, "context");
        return (FragmentActivity) context;
    }

    /* JADX INFO: renamed from: b */
    public final BannerAds m101860b(FirebaseRemoteConfig remoteConfig, IronSourceBannerAds ironSourceBannerAds, YandexBannerAds yandexBannerAds) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(ironSourceBannerAds, "ironSourceBannerAds");
        Intrinsics.m151744j(yandexBannerAds, "yandexBannerAds");
        String strMo101051a = remoteConfig.mo101051a("banner_ads");
        return (!StringsKt.m157971R(strMo101051a, AppLovinMediationProvider.IRONSOURCE, false, 2, null) && StringsKt.m157971R(strMo101051a, "yandex", false, 2, null)) ? yandexBannerAds : ironSourceBannerAds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final CoroutineScope m101861c(Context context) {
        Intrinsics.m151744j(context, "context");
        return LifecycleOwnerKt.m31350a((LifecycleOwner) context);
    }
}
