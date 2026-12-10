package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.yandex.div.R;
import com.yandex.div.core.Div2Context;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div.core.view2.Div2View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p00 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Div2View m139724a(@NotNull Context context, @NotNull DivConfiguration divConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(divConfiguration, "divConfiguration");
        return new Div2View(new Div2Context(new ContextThemeWrapper(context, R.style.f131637a), divConfiguration, 0, 4, null), null, 0, 6, null);
    }
}
