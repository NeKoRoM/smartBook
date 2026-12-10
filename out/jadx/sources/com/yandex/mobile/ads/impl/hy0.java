package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.fullscreen.template.view.ExtendedViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class hy0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ny0 f153369a = new ny0();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ExtendedViewContainer m137125a(@NotNull Context context, @NotNull List<mf0> imageValues) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(imageValues, "imageValues");
        ExtendedViewContainer extendedViewContainer = new ExtendedViewContainer(context, null, 0, 6, null);
        this.f153369a.getClass();
        extendedViewContainer.setMeasureSpecProvider(new eg1((float) ny0.m139265a(imageValues), new bq0.C21359a()));
        return extendedViewContainer;
    }
}
