package com.yandex.mobile.ads.impl;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ha2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u91 f153128a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ia2 f153129b;

    public ha2(@NotNull u91 overlappingAreaProvider, @NotNull ia2 visibleRectProvider) {
        Intrinsics.m151744j(overlappingAreaProvider, "overlappingAreaProvider");
        Intrinsics.m151744j(visibleRectProvider, "visibleRectProvider");
        this.f153128a = overlappingAreaProvider;
        this.f153129b = visibleRectProvider;
    }

    /* JADX INFO: renamed from: a */
    public final int m136937a(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        boolean zM142375d = w92.m142375d(view);
        Rect rectM137400a = this.f153129b.m137400a(view);
        if (zM142375d || rectM137400a == null) {
            return 0;
        }
        return (rectM137400a.width() * rectM137400a.height()) - this.f153128a.m141377a(view, rectM137400a);
    }
}
