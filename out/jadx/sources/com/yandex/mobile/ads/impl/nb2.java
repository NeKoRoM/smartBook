package com.yandex.mobile.ads.impl;

import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class nb2 implements jr0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k21 f155863a;

    public nb2(@NotNull k21 weakViewProvider) {
        Intrinsics.m151744j(weakViewProvider, "weakViewProvider");
        this.f155863a = weakViewProvider;
    }

    @Override // com.yandex.mobile.ads.impl.jr0
    @Nullable
    public final TextView getCountDownProgress() {
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.jr0
    @Nullable
    public final CheckBox getMuteControl() {
        return this.f155863a.m137901c();
    }

    @Override // com.yandex.mobile.ads.impl.jr0
    @Nullable
    public final ProgressBar getVideoProgress() {
        return this.f155863a.m137903e();
    }
}
