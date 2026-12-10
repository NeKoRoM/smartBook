package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class cn1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zw1 f151089a;

    public /* synthetic */ cn1() {
        this(new zw1());
    }

    public cn1(@NotNull zw1 systemServiceUtils) {
        Intrinsics.m151744j(systemServiceUtils, "systemServiceUtils");
        this.f151089a = systemServiceUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Point m134974a(Display display, Point defaultPoint, cn1 this$0) {
        Intrinsics.m151744j(defaultPoint, "$defaultPoint");
        Intrinsics.m151744j(this$0, "this$0");
        if (display == null) {
            return defaultPoint;
        }
        this$0.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Display m134975a(WindowManager windowManager) {
        Intrinsics.m151744j(windowManager, "$windowManager");
        return windowManager.getDefaultDisplay();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Point m134978a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Object systemService = context.getSystemService("window");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        final WindowManager windowManager = (WindowManager) systemService;
        zw1 zw1Var = this.f151089a;
        Callable callable = new Callable() { // from class: com.yandex.mobile.ads.impl.dj2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return cn1.m134975a(windowManager);
            }
        };
        zw1Var.getClass();
        final Display display = (Display) zw1.m143640a(callable, windowManager, "getting display", "WindowManager");
        final Point point = new Point(0, 0);
        zw1 zw1Var2 = this.f151089a;
        Callable tryBlock = new Callable() { // from class: com.yandex.mobile.ads.impl.ej2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return cn1.m134974a(display, point, this);
            }
        };
        zw1Var2.getClass();
        Intrinsics.m151744j(tryBlock, "tryBlock");
        Intrinsics.m151744j("getting display metrics", "whileWhat");
        Intrinsics.m151744j("Display", "whatIsNull");
        Object objM143640a = zw1.m143640a(tryBlock, display, "getting display metrics", "Display");
        Object obj = point;
        if (objM143640a != null) {
            obj = objM143640a;
        }
        return (Point) obj;
    }
}
