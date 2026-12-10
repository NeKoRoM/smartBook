package com.yandex.mobile.ads.common;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.drive.DriveFile;
import com.json.C14170v8;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.yandex.mobile.ads.features.debugpanel.p357ui.IntegrationInspectorActivity;
import com.yandex.mobile.ads.impl.qw0;
import com.yandex.mobile.ads.impl.ud2;
import com.yandex.mobile.ads.impl.wp1;
import com.yandex.mobile.ads.impl.ze2;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000bH\u0007J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0007J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u000bH\u0007J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000bH\u0007J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u001a\u0010\u0003\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/mobile/ads/common/MobileAds;", "", "()V", "libraryVersion", "", "getLibraryVersion$annotations", "getLibraryVersion", "()Ljava/lang/String;", "enableDebugErrorIndicator", "", "enableIndicator", "", "enableLogging", MobileAdsBridgeBase.initializeMethodName, "context", "Landroid/content/Context;", "initializationListener", "Lcom/yandex/mobile/ads/common/InitializationListener;", "setAgeRestrictedUser", "ageRestrictedUser", "setAppAdAnalyticsReporting", "reportingEnabled", "setLocationConsent", "locationConsent", "setUserConsent", C14170v8.i.f104243b0, "showDebugPanel", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@MainThread
public final class MobileAds {

    @NotNull
    public static final MobileAds INSTANCE = new MobileAds();

    private MobileAds() {
    }

    @JvmStatic
    public static final void enableDebugErrorIndicator(boolean enableIndicator) {
        int i3 = qw0.f157467a;
        int i4 = wp1.f160607l;
        wp1.C22708a.m142505a().m142491a(enableIndicator);
    }

    @JvmStatic
    public static final void enableLogging(boolean enableLogging) {
        qw0.m140173a(enableLogging);
    }

    @NotNull
    public static final String getLibraryVersion() {
        int i3 = qw0.f157467a;
        return "7.6.0";
    }

    @JvmStatic
    public static /* synthetic */ void getLibraryVersion$annotations() {
    }

    @JvmStatic
    public static final void initialize(@NotNull Context context, @NotNull InitializationListener initializationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(initializationListener, "initializationListener");
        qw0.m140172a(context, new ze2(context), new ud2(initializationListener));
    }

    @JvmStatic
    public static final void setAgeRestrictedUser(boolean ageRestrictedUser) {
        int i3 = qw0.f157467a;
        int i4 = wp1.f160607l;
        wp1.C22708a.m142505a().m142493c(ageRestrictedUser);
    }

    @JvmStatic
    public static final void setAppAdAnalyticsReporting(boolean reportingEnabled) {
        int i3 = qw0.f157467a;
        int i4 = wp1.f160607l;
        wp1.C22708a.m142505a().m142494d(reportingEnabled);
    }

    @JvmStatic
    public static final void setLocationConsent(boolean locationConsent) {
        int i3 = qw0.f157467a;
        int i4 = wp1.f160607l;
        wp1.C22708a.m142505a().m142497e(locationConsent);
    }

    @JvmStatic
    public static final void setUserConsent(boolean consent) {
        int i3 = qw0.f157467a;
        int i4 = wp1.f160607l;
        wp1.C22708a.m142505a().m142499f(consent);
    }

    @JvmStatic
    public static final void showDebugPanel(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        Intent intent = new Intent(context, (Class<?>) IntegrationInspectorActivity.class);
        intent.addFlags(DriveFile.MODE_READ_WRITE);
        context.startActivity(intent);
    }
}
