package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class eo1 implements vj1<un1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xn1 f152035a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final eq1 f152036b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vk1<un1> f152037c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Context f152038d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21746hp f152039e;

    public /* synthetic */ eo1(Context context, hj1 hj1Var) {
        this(context, hj1Var, new xn1(), new eq1(), new ho1(hj1Var));
    }

    public eo1(@NotNull Context context, @NotNull hj1 reporter, @NotNull xn1 sdkConfigurationExpiredDateValidator, @NotNull eq1 sdkVersionUpdateValidator, @NotNull vk1<un1> sdkConfigurationResponseParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(sdkConfigurationExpiredDateValidator, "sdkConfigurationExpiredDateValidator");
        Intrinsics.m151744j(sdkVersionUpdateValidator, "sdkVersionUpdateValidator");
        Intrinsics.m151744j(sdkConfigurationResponseParser, "sdkConfigurationResponseParser");
        this.f152035a = sdkConfigurationExpiredDateValidator;
        this.f152036b = sdkVersionUpdateValidator;
        this.f152037c = sdkConfigurationResponseParser;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f152038d = applicationContext;
        this.f152039e = new C21746hp();
    }

    @Override // com.yandex.mobile.ads.impl.vj1
    /* JADX INFO: renamed from: a */
    public final un1 mo135882a(d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        return this.f152037c.mo137077a(networkResponse);
    }

    @Override // com.yandex.mobile.ads.impl.vj1
    /* JADX INFO: renamed from: a */
    public final boolean mo135883a() {
        int i3 = wp1.f160607l;
        un1 sdkConfiguration = wp1.C22708a.m142505a().m142488a(this.f152038d);
        if (sdkConfiguration != null && !this.f152035a.m142806a(sdkConfiguration)) {
            this.f152036b.getClass();
            Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
            if (Intrinsics.m151739e("7.6.0", sdkConfiguration.m141498C())) {
                this.f152039e.getClass();
                Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
                if (Intrinsics.m151739e(wp1.C22708a.m142505a().m142503j(), sdkConfiguration.m141551o0())) {
                    this.f152039e.getClass();
                    Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
                    if (wp1.C22708a.m142505a().m142495d() == sdkConfiguration.m141523a0()) {
                        this.f152039e.getClass();
                        Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
                        if (Intrinsics.m151739e(wp1.C22708a.m142505a().m142498f(), sdkConfiguration.m141503H())) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
