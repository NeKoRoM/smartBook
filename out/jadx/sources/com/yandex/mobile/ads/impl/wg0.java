package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class wg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160528a;

    public wg0(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f160528a = context;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final File m142431a() {
        File file = new File(this.f160528a.getCacheDir(), "debug_panel");
        file.mkdir();
        return new File(file, "monetization_ads_debug_panel_report.txt");
    }
}
