package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class ia2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gc2 f153689a;

    public /* synthetic */ ia2() {
        this(new gc2());
    }

    public ia2(@NotNull gc2 windowVisibleRectProvider) {
        Intrinsics.m151744j(windowVisibleRectProvider, "windowVisibleRectProvider");
        this.f153689a = windowVisibleRectProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Rect m137400a(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            Context context = view.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            int i3 = wp1.f160607l;
            un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
            if (un1VarM142488a == null || !un1VarM142488a.m141539i0()) {
                return rect;
            }
            this.f153689a.getClass();
            Rect rectM136668a = gc2.m136668a(view);
            Rect rect2 = new Rect(rect);
            if (rect2.intersect(rectM136668a)) {
                return rect2;
            }
        }
        return null;
    }
}
