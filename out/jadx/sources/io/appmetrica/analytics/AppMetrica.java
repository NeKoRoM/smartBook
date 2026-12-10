package io.appmetrica.analytics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.impl.AbstractC23330A0;
import io.appmetrica.analytics.impl.AbstractC24200j1;
import io.appmetrica.analytics.impl.C24173i1;
import io.appmetrica.analytics.plugins.AppMetricaPlugins;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class AppMetrica {
    public static void activate(@NonNull Context context, @NonNull AppMetricaConfig appMetricaConfig) {
        AbstractC24200j1.f165079a.m145279a(context, appMetricaConfig);
    }

    public static void activateReporter(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        AbstractC24200j1.f165079a.m145280a(context, reporterConfig);
    }

    public static void clearAppEnvironment() {
        AbstractC24200j1.f165079a.m145276a();
    }

    public static void enableActivityAutoTracking(@NonNull Application application) {
        AbstractC24200j1.f165079a.m145278a(application);
    }

    @Nullable
    public static String getDeviceId(@NonNull Context context) {
        return AbstractC24200j1.f165079a.m145300b();
    }

    public static int getLibraryApiLevel() {
        return BuildConfig.API_LEVEL;
    }

    @NonNull
    public static String getLibraryVersion() {
        return "7.2.1";
    }

    @NonNull
    public static AppMetricaPlugins getPluginExtension() {
        return AbstractC23330A0.f162933a;
    }

    @NonNull
    public static IReporter getReporter(@NonNull Context context, @NonNull String str) {
        return AbstractC24200j1.f165079a.m145274a(context, str);
    }

    @Nullable
    public static String getUuid(@NonNull Context context) {
        return AbstractC24200j1.f165079a.m145275a(context).f166092id;
    }

    @MainThread
    public static void initWebViewReporting(@NonNull WebView webView) {
        AbstractC24200j1.f165079a.m145284a(webView);
    }

    public static void pauseSession(@Nullable Activity activity) {
        AbstractC24200j1.f165079a.m145277a(activity);
    }

    public static void putAppEnvironmentValue(@NonNull String str, @Nullable String str2) {
        AbstractC24200j1.f165079a.m145294a(str, str2);
    }

    public static void putErrorEnvironmentValue(@NonNull String str, @Nullable String str2) {
        AbstractC24200j1.f165079a.m145304b(str, str2);
    }

    public static void registerAnrListener(@NonNull AnrListener anrListener) {
        AbstractC24200j1.f165079a.m145286a(anrListener);
    }

    public static void reportAdRevenue(@NonNull AdRevenue adRevenue) {
        AbstractC24200j1.f165079a.m145285a(adRevenue);
    }

    public static void reportAppOpen(@NonNull Activity activity) {
        AbstractC24200j1.f165079a.m145301b(activity);
    }

    public static void reportAppOpen(@NonNull Intent intent) {
        AbstractC24200j1.f165079a.m145282a(intent);
    }

    public static void reportAppOpen(@NonNull String str) {
        AbstractC24200j1.f165079a.m145293a(str);
    }

    public static void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        AbstractC24200j1.f165079a.m145291a(eCommerceEvent);
    }

    public static void reportError(@NonNull String str, @Nullable String str2) {
        AbstractC24200j1.f165079a.m145295a(str, str2, (Throwable) null);
    }

    public static void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        AbstractC24200j1.f165079a.m145295a(str, str2, th);
    }

    public static void reportError(@NonNull String str, @Nullable Throwable th) {
        AbstractC24200j1.f165079a.m145296a(str, th);
    }

    public static void reportEvent(@NonNull String str) {
        AbstractC24200j1.f165079a.m145303b(str);
    }

    public static void reportEvent(@NonNull String str, @Nullable String str2) {
        AbstractC24200j1.f165079a.m145309c(str, str2);
    }

    public static void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        AbstractC24200j1.f165079a.m145297a(str, map);
    }

    public static void reportExternalAdRevenue(@NonNull Object... objArr) {
        AbstractC24200j1.f165079a.m145306b(objArr);
    }

    public static void reportExternalAttribution(@NonNull ExternalAttribution externalAttribution) {
        AbstractC24200j1.f165079a.m145289a(externalAttribution);
    }

    public static void reportReferralUrl(@NonNull String str) {
        AbstractC24200j1.f165079a.m145311d(str);
    }

    public static void reportRevenue(@NonNull Revenue revenue) {
        AbstractC24200j1.f165079a.m145290a(revenue);
    }

    public static void reportUnhandledException(@NonNull Throwable th) {
        AbstractC24200j1.f165079a.m145298a(th);
    }

    public static void reportUserProfile(@NonNull UserProfile userProfile) {
        AbstractC24200j1.f165079a.m145292a(userProfile);
    }

    public static void requestDeferredDeeplink(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        AbstractC24200j1.f165079a.m145287a(deferredDeeplinkListener);
    }

    public static void requestDeferredDeeplinkParameters(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        AbstractC24200j1.f165079a.m145288a(deferredDeeplinkParametersListener);
    }

    public static void requestStartupParams(@NonNull Context context, @NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        C24173i1 c24173i1 = AbstractC24200j1.f165079a;
        if (list.isEmpty()) {
            list = Arrays.asList(StartupParamsCallback.APPMETRICA_UUID, StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_device_id_hash");
        }
        c24173i1.m145281a(context, startupParamsCallback, list);
    }

    public static void resumeSession(@Nullable Activity activity) {
        AbstractC24200j1.f165079a.m145307c(activity);
    }

    public static void sendEventsBuffer() {
        AbstractC24200j1.f165079a.m145315f();
    }

    public static void setDataSendingEnabled(boolean z2) {
        AbstractC24200j1.f165079a.m145299a(z2);
    }

    public static void setLocation(@Nullable Location location) {
        AbstractC24200j1.f165079a.m145283a(location);
    }

    public static void setLocationTracking(boolean z2) {
        AbstractC24200j1.f165079a.m145305b(z2);
    }

    public static void setUserProfileID(@Nullable String str) {
        AbstractC24200j1.f165079a.m145314e(str);
    }
}
