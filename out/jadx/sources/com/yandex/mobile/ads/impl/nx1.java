package com.yandex.mobile.ads.impl;

import android.widget.TextView;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class nx1 {

    /* JADX INFO: renamed from: a */
    private static final long f156052a = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: a */
    public static void m139263a(@NotNull TextView rewardDelayTextView, long j3, long j4) {
        Intrinsics.m151744j(rewardDelayTextView, "rewardDelayTextView");
        rewardDelayTextView.setText(String.valueOf((int) Math.ceil((j3 - j4) / f156052a)));
    }
}
