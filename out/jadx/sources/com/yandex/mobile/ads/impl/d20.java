package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import com.json.C12918ad;
import com.json.mediationsdk.impressionData.ImpressionData;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d20 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dq1 f151263a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rq1 f151264b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22344qy f151265c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ho0 f151266d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22822ya f151267e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final e20 f151268f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C22737xa f151269g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final b20 f151270h;

    public /* synthetic */ d20(Context context, C21645g3 c21645g3) {
        dq1 dq1Var = new dq1();
        rq1 rq1Var = new rq1();
        C22344qy c22344qy = new C22344qy(0);
        int i3 = ho0.f153276h;
        this(context, c21645g3, dq1Var, rq1Var, c22344qy, ho0.C21745a.m137076a(context), new C22822ya(), new f20());
    }

    public d20(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull dq1 sdkVersionFormatter, @NotNull rq1 sensitiveModeChecker, @NotNull C22344qy deviceInfoProvider, @NotNull ho0 locationManager, @NotNull C22822ya advertisingIdValidator, @NotNull e20 environmentParametersProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(sdkVersionFormatter, "sdkVersionFormatter");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        Intrinsics.m151744j(deviceInfoProvider, "deviceInfoProvider");
        Intrinsics.m151744j(locationManager, "locationManager");
        Intrinsics.m151744j(advertisingIdValidator, "advertisingIdValidator");
        Intrinsics.m151744j(environmentParametersProvider, "environmentParametersProvider");
        this.f151263a = sdkVersionFormatter;
        this.f151264b = sensitiveModeChecker;
        this.f151265c = deviceInfoProvider;
        this.f151266d = locationManager;
        this.f151267e = advertisingIdValidator;
        this.f151268f = environmentParametersProvider;
        this.f151269g = adConfiguration.m136560e();
        this.f151270h = adConfiguration.m136567k();
    }

    /* JADX INFO: renamed from: a */
    private static void m135202a(Uri.Builder builder, String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m135203a(@NotNull Context context, @NotNull Uri.Builder builder) {
        Location locationM137075c;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(builder, "builder");
        Intrinsics.m151744j(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.m151743i(packageName, "getPackageName(...)");
        m135202a(builder, "app_id", packageName);
        m135202a(builder, "app_version_code", C22825yc.m143173a(context));
        m135202a(builder, CommonUrlParts.APP_VERSION, C22825yc.m143174b(context));
        m135202a(builder, "sdk_version", this.f151263a.m135535a());
        m135202a(builder, "sdk_version_name", this.f151263a.m135536b());
        m135202a(builder, "sdk_vendor", "yandex");
        m135202a(builder, this.f151268f.mo135644f(), this.f151265c.m140200a(context));
        m135202a(builder, CommonUrlParts.LOCALE, this.f151265c.m140201b(context));
        String strMo135640b = this.f151268f.mo135640b();
        this.f151265c.getClass();
        m135202a(builder, strMo135640b, C22344qy.m140198a());
        String strMo135641c = this.f151268f.mo135641c();
        this.f151265c.getClass();
        m135202a(builder, strMo135641c, Build.MODEL);
        String strMo135639a = this.f151268f.mo135639a();
        this.f151265c.getClass();
        m135202a(builder, strMo135639a, "android");
        String strMo135642d = this.f151268f.mo135642d();
        this.f151265c.getClass();
        m135202a(builder, strMo135642d, Build.VERSION.RELEASE);
        this.f151264b.getClass();
        Intrinsics.m151744j(context, "context");
        if (!rq1.m140443b(context) && (locationM137075c = this.f151266d.m137075c()) != null) {
            m135202a(builder, "location_timestamp", String.valueOf(locationM137075c.getTime()));
            m135202a(builder, C12918ad.f95479q, String.valueOf(locationM137075c.getLatitude()));
            m135202a(builder, "lon", String.valueOf(locationM137075c.getLongitude()));
            m135202a(builder, ImpressionData.IMPRESSION_DATA_KEY_PRECISION, String.valueOf(Math.round(locationM137075c.getAccuracy())));
        }
        this.f151264b.getClass();
        Intrinsics.m151744j(context, "context");
        if (rq1.m140443b(context)) {
            return;
        }
        m135202a(builder, this.f151268f.mo135643e(), this.f151270h.m134159b());
        C22881za c22881zaM142688a = this.f151269g.m142688a();
        boolean z2 = false;
        if (c22881zaM142688a != null) {
            boolean zM143531b = c22881zaM142688a.m143531b();
            String strM143530a = c22881zaM142688a.m143530a();
            this.f151267e.getClass();
            boolean z3 = (strM143530a == null || strM143530a.length() == 0 || Intrinsics.m151739e("00000000-0000-0000-0000-000000000000", strM143530a)) ? false : true;
            if (!zM143531b && z3) {
                m135202a(builder, "google_aid", strM143530a);
            }
        }
        C22881za c22881zaM142693c = this.f151269g.m142693c();
        if (c22881zaM142693c != null) {
            boolean zM143531b2 = c22881zaM142693c.m143531b();
            String strM143530a2 = c22881zaM142693c.m143530a();
            this.f151267e.getClass();
            if (strM143530a2 != null && strM143530a2.length() != 0 && !Intrinsics.m151739e("00000000-0000-0000-0000-000000000000", strM143530a2)) {
                z2 = true;
            }
            if (zM143531b2 || !z2) {
                return;
            }
            m135202a(builder, "huawei_oaid", strM143530a2);
        }
    }
}
