package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class h70 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f153095a;

    public h70(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f153095a = context;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ImageView m136909a(int i3, int i4) {
        ImageView imageView = new ImageView(this.f153095a);
        int iM142364a = w92.m142364a(this.f153095a, 28.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM142364a, iM142364a);
        layoutParams.gravity = 8388613;
        layoutParams.rightMargin = i3;
        layoutParams.topMargin = i4;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }
}
