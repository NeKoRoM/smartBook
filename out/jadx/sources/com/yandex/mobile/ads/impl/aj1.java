package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class aj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22663vy f149970a;

    public /* synthetic */ aj1() {
        this(new C22663vy());
    }

    public aj1(@NotNull C22663vy dimensionConverter) {
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        this.f149970a = dimensionConverter;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Button m134004a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Button button = new Button(context);
        button.setBackground(ContextCompat.getDrawable(context, C21220R.drawable.monetization_ads_video_ic_replay));
        this.f149970a.getClass();
        int iM142267a = C22663vy.m142267a(context, 90.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM142267a, iM142267a);
        layoutParams.gravity = 17;
        button.setLayoutParams(layoutParams);
        return button;
    }
}
