package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class jf1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22663vy f154189a;

    public /* synthetic */ jf1() {
        this(new C22663vy());
    }

    public jf1(@NotNull C22663vy dimensionConverter) {
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        this.f154189a = dimensionConverter;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ProgressBar m137760a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        ProgressBar progressBar = new ProgressBar(context);
        progressBar.setIndeterminateDrawable(ContextCompat.getDrawable(context, C21220R.drawable.monetization_ads_video_progress_bar_background));
        this.f154189a.getClass();
        int iM142267a = C22663vy.m142267a(context, 45.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM142267a, iM142267a);
        layoutParams.gravity = 17;
        progressBar.setLayoutParams(layoutParams);
        return progressBar;
    }
}
