package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.th */
/* JADX INFO: loaded from: classes7.dex */
public final class C22500th {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f158774a;

    /* JADX INFO: renamed from: b */
    private final Context f158775b;

    public C22500th(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f158774a = adConfiguration;
        this.f158775b = context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22447sh m141080a(@NotNull C21976l7<String> adResponse, @NotNull ms1 configurationSizeInfo) throws rb2 {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(configurationSizeInfo, "configurationSizeInfo");
        try {
            Context appContext = this.f158775b;
            Intrinsics.m151743i(appContext, "appContext");
            return new C22447sh(appContext, adResponse, this.f158774a, configurationSizeInfo);
        } catch (Throwable unused) {
            throw new rb2();
        }
    }
}
