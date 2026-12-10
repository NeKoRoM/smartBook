package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class iy1 implements hy1 {
    @Override // com.yandex.mobile.ads.impl.hy1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final TextView mo137126a(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("timer_value");
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.hy1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final View mo137127b(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("timer_container");
        if (viewFindViewWithTag instanceof View) {
            return viewFindViewWithTag;
        }
        return null;
    }
}
