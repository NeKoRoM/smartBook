package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a70 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f149817a;

    public a70(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f149817a = context;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final FrameLayout m133852a() {
        FrameLayout frameLayout = new FrameLayout(this.f149817a);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return frameLayout;
    }
}
