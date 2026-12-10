package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.yandex.mobile.ads.common.AdActivity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zj */
/* JADX INFO: loaded from: classes13.dex */
public final class C22896zj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ir1 f161929a;

    public C22896zj(@NotNull ir1 showActivityProvider) {
        Intrinsics.m151744j(showActivityProvider, "showActivityProvider");
        this.f161929a = showActivityProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Intent m143579a(@NotNull Context context, @NotNull String browserUrl, long j3) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(browserUrl, "browserUrl");
        this.f161929a.getClass();
        Intent intent = new Intent(context, (Class<?>) AdActivity.class);
        intent.putExtra("window_type", "window_type_browser");
        intent.putExtra("extra_browser_url", browserUrl);
        if (!(context instanceof Activity)) {
            intent.addFlags(402653184);
        }
        intent.putExtra("data_identifier", j3);
        return intent;
    }
}
