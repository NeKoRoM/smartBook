package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wd */
/* JADX INFO: loaded from: classes4.dex */
public final class C22685wd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final List<String> f160487a = CollectionsKt.m151045q(StartupParamsCallback.APPMETRICA_UUID, StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_get_ad_url");

    @NotNull
    /* JADX INFO: renamed from: a */
    public static List m142395a() {
        return f160487a;
    }
}
