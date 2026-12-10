package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import io.appmetrica.analytics.coreapi.internal.model.AppVersionInfo;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreapi.internal.model.SdkEnvironment;
import io.appmetrica.analytics.coreapi.internal.model.SdkInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ui */
/* JADX INFO: loaded from: classes12.dex */
public final class C24503ui implements SdkEnvironmentProvider {

    /* JADX INFO: renamed from: a */
    public final Context f165831a;

    /* JADX INFO: renamed from: b */
    public final C23366Bb f165832b = new C23366Bb();

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f165833c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d */
    public SdkEnvironment f165834d;

    /* JADX INFO: renamed from: e */
    public String f165835e;

    public C24503ui(@NotNull Context context) {
        this.f165831a = context;
        this.f165834d = new SdkEnvironment(new AppVersionInfo(PackageManagerUtils.getAppVersionName(context), PackageManagerUtils.getAppVersionCodeString(context)), FrameworkDetector.framework(), new ScreenInfo(0, 0, 0, 0.0f), new SdkInfo("7.2.1", "50115794", AbstractC24529vi.m145915a()), "phone", C23366Bb.m143981a(context.getResources().getConfiguration()));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145887a(@NotNull Configuration configuration) {
        this.f165832b.getClass();
        List listM143981a = C23366Bb.m143981a(configuration);
        if (!Intrinsics.m151739e(getSdkEnvironment().getLocales(), listM143981a)) {
            this.f165834d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, null, null, null, listM143981a, 31, null);
            Iterator it = this.f165833c.iterator();
            while (it.hasNext()) {
                ((AbstractC24490u5) ((InterfaceC24477ti) it.next())).m145873d();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145888a(@Nullable ScreenInfo screenInfo) {
        float f3;
        if (screenInfo != null) {
            try {
                if (!Intrinsics.m151739e(screenInfo, getSdkEnvironment().getScreenInfo())) {
                    String str = this.f165835e;
                    if (str == null) {
                        Context context = this.f165831a;
                        Point point = new Point(screenInfo.getWidth(), screenInfo.getHeight());
                        SafePackageManager safePackageManager = AbstractC23922Yd.f164209a;
                        try {
                            f3 = context.getResources().getDisplayMetrics().density;
                        } catch (Throwable unused) {
                            f3 = 0.0f;
                        }
                        if (f3 == 0.0f) {
                            str = "phone";
                        } else {
                            float f4 = point.x;
                            float f5 = point.y;
                            float fMin = Math.min(f4 / f3, f5 / f3);
                            float f6 = f3 * 160.0f;
                            float f7 = f4 / f6;
                            float f8 = f5 / f6;
                            double dSqrt = Math.sqrt((f8 * f8) + (f7 * f7));
                            if (dSqrt < 15.0d || AbstractC23922Yd.f164209a.hasSystemFeature(context, "android.hardware.touchscreen")) {
                                str = (dSqrt >= 7.0d || fMin >= 600.0f) ? "tablet" : "phone";
                            } else {
                                str = "tv";
                            }
                        }
                    }
                    this.f165834d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, screenInfo, null, str, null, 43, null);
                    Iterator it = this.f165833c.iterator();
                    while (it.hasNext()) {
                        ((AbstractC24490u5) ((InterfaceC24477ti) it.next())).m145873d();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145889a(@NotNull InterfaceC24477ti interfaceC24477ti) {
        this.f165833c.add(interfaceC24477ti);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145890a(@Nullable String str) {
        if (str != null) {
            if (!Intrinsics.m151739e(str, this.f165835e)) {
                this.f165835e = str;
                if (!Intrinsics.m151739e(str, getSdkEnvironment().getDeviceType())) {
                    this.f165834d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, null, null, str, null, 47, null);
                    Iterator it = this.f165833c.iterator();
                    while (it.hasNext()) {
                        ((AbstractC24490u5) ((InterfaceC24477ti) it.next())).m145873d();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145891a(@Nullable String str, @Nullable String str2) {
        if (str == null) {
            try {
                str = getSdkEnvironment().getAppVersionInfo().getAppVersionName();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str2 == null) {
            str2 = getSdkEnvironment().getAppVersionInfo().getAppBuildNumber();
        }
        AppVersionInfo appVersionInfo = getSdkEnvironment().getAppVersionInfo();
        if (!Intrinsics.m151739e(appVersionInfo.getAppVersionName(), str) || !Intrinsics.m151739e(appVersionInfo.getAppBuildNumber(), str2)) {
            this.f165834d = SdkEnvironment.copy$default(getSdkEnvironment(), new AppVersionInfo(str, str2), null, null, null, null, null, 62, null);
            Iterator it = this.f165833c.iterator();
            while (it.hasNext()) {
                ((AbstractC24490u5) ((InterfaceC24477ti) it.next())).m145873d();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m145892b(@NotNull InterfaceC24477ti interfaceC24477ti) {
        this.f165833c.remove(interfaceC24477ti);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider
    @NotNull
    public final SdkEnvironment getSdkEnvironment() {
        SdkEnvironment sdkEnvironment = this.f165834d;
        if (sdkEnvironment != null) {
            return sdkEnvironment;
        }
        Intrinsics.m151734B("sdkEnvironment");
        return null;
    }
}
