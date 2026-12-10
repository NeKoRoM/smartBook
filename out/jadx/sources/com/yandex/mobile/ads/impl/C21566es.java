package com.yandex.mobile.ads.impl;

import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.es */
/* JADX INFO: loaded from: classes12.dex */
public final class C21566es {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final nf1 f152117a;

    public /* synthetic */ C21566es() {
        this(new nf1());
    }

    public C21566es(@NotNull nf1 progressDisplayTimeFormatter) {
        Intrinsics.m151744j(progressDisplayTimeFormatter, "progressDisplayTimeFormatter");
        this.f152117a = progressDisplayTimeFormatter;
    }

    /* JADX INFO: renamed from: a */
    public final void m135953a(@NotNull TextView countDownProgress, long j3, long j4) {
        Intrinsics.m151744j(countDownProgress, "countDownProgress");
        this.f152117a.getClass();
        countDownProgress.setText(nf1.m139121a(j3 - j4));
    }
}
