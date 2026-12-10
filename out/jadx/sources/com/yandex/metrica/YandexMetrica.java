package com.yandex.metrica;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.impl.p356ob.C20931q3;
import com.yandex.metrica.impl.p356ob.C21106wg;
import com.yandex.metrica.plugins.YandexMetricaPlugins;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class YandexMetrica {
    public static void activate(@NonNull Context context, @NonNull YandexMetricaConfig yandexMetricaConfig) {
        C21106wg.m133340a().m133181a(context, yandexMetricaConfig);
    }

    public static void activateReporter(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        C21106wg.m133340a().m133180a(context, reporterConfig);
    }

    public static void enableActivityAutoTracking(@NonNull Application application) {
        C21106wg.m133340a().m133179a(application);
    }

    public static int getLibraryApiLevel() {
        return 105;
    }

    @NonNull
    public static String getLibraryVersion() {
        return "5.0.0";
    }

    @NonNull
    public static YandexMetricaPlugins getPluginExtension() {
        return C20931q3.m132793a();
    }

    @NonNull
    public static IReporter getReporter(@NonNull Context context, @NonNull String str) {
        return C21106wg.m133340a().m133177a(context, str);
    }

    @MainThread
    public static void initWebViewReporting(@NonNull WebView webView) {
        C21106wg.m133340a().m133185a(webView);
    }

    public static void pauseSession(@Nullable Activity activity) {
        C21106wg.m133340a().m133178a(activity);
    }

    public static void putErrorEnvironmentValue(@NonNull String str, @Nullable String str2) {
        C21106wg.m133340a().m133193a(str, str2);
    }

    public static void reportAppOpen(@NonNull Activity activity) {
        C21106wg.m133340a().m133199b(activity);
    }

    public static void reportAppOpen(@NonNull Intent intent) {
        C21106wg.m133340a().m133183a(intent);
    }

    public static void reportAppOpen(@NonNull String str) {
        C21106wg.m133340a().m133192a(str);
    }

    public static void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        C21106wg.m133340a().m133190a(eCommerceEvent);
    }

    public static void reportError(@NonNull String str, @Nullable String str2) {
        C21106wg.m133340a().m133194a(str, str2, null);
    }

    public static void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        C21106wg.m133340a().m133194a(str, str2, th);
    }

    public static void reportError(@NonNull String str, @Nullable Throwable th) {
        C21106wg.m133340a().m133195a(str, th);
    }

    public static void reportEvent(@NonNull String str) {
        C21106wg.m133340a().m133201b(str);
    }

    public static void reportEvent(@NonNull String str, @Nullable String str2) {
        C21106wg.m133340a().m133202b(str, str2);
    }

    public static void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        C21106wg.m133340a().m133196a(str, map);
    }

    @Deprecated
    public static void reportNativeCrash(@NonNull String str) {
        C21106wg.m133340a().m133206d(str);
    }

    public static void reportReferralUrl(@NonNull String str) {
        C21106wg.m133340a().m133207e(str);
    }

    public static void reportRevenue(@NonNull Revenue revenue) {
        C21106wg.m133340a().m133189a(revenue);
    }

    public static void reportUnhandledException(@NonNull Throwable th) {
        C21106wg.m133340a().m133197a(th);
    }

    public static void reportUserProfile(@NonNull UserProfile userProfile) {
        C21106wg.m133340a().m133191a(userProfile);
    }

    public static void requestAppMetricaDeviceID(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        C21106wg.m133340a().m133186a(appMetricaDeviceIDListener);
    }

    public static void requestDeferredDeeplink(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        C21106wg.m133340a().m133187a(deferredDeeplinkListener);
    }

    public static void requestDeferredDeeplinkParameters(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        C21106wg.m133340a().m133188a(deferredDeeplinkParametersListener);
    }

    public static void resumeSession(@Nullable Activity activity) {
        C21106wg.m133340a().m133203c(activity);
    }

    public static void sendEventsBuffer() {
        C21106wg.m133340a().m133209i();
    }

    public static void setLocation(@Nullable Location location) {
        C21106wg.m133340a().m133184a(location);
    }

    public static void setLocationTracking(@NonNull Context context, boolean z2) {
        C21106wg.m133340a().m133182a(context, z2);
    }

    public static void setLocationTracking(boolean z2) {
        C21106wg.m133340a().m133198a(z2);
    }

    public static void setStatisticsSending(@NonNull Context context, boolean z2) {
        C21106wg.m133340a().m133200b(context, z2);
    }

    public static void setUserProfileID(@Nullable String str) {
        C21106wg.m133340a().m133208f(str);
    }
}
