package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.yandex.mobile.ads.common.AdActivity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ir1 f157215a;

    public q90(@NotNull ir1 showActivityProvider) {
        Intrinsics.m151744j(showActivityProvider, "showActivityProvider");
        this.f157215a = showActivityProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Intent m140005a(@NotNull Context context, long j3) {
        Intrinsics.m151744j(context, "context");
        this.f157215a.getClass();
        Intent intent = new Intent(context, (Class<?>) AdActivity.class);
        intent.putExtra("window_type", "window_type_fullscreen");
        intent.putExtra("data_identifier", j3);
        if (!(context instanceof Activity)) {
            intent.addFlags(402653184);
        }
        return intent;
    }
}
