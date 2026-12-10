package com.yandex.mobile.ads.impl;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sy */
/* JADX INFO: loaded from: classes4.dex */
public final class C22470sy {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tm1 f158518a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cn1 f158519b;

    public /* synthetic */ C22470sy() {
        this(new tm1());
    }

    public C22470sy(@NotNull tm1 safePackageManager) {
        Intrinsics.m151744j(safePackageManager, "safePackageManager");
        this.f158518a = safePackageManager;
        this.f158519b = new cn1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0051, code lost:
    
        if (r8.getCurrentModeType() == 4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0071, code lost:
    
        if (r8.getPackageManager().hasSystemFeature("android.hardware.touchscreen") == false) goto L19;
     */
    @NotNull
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC22413ry m140891a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Point pointM134978a = this.f158519b.m134978a(context);
        int i3 = pointM134978a.x;
        int i4 = pointM134978a.y;
        float f3 = displayMetrics.density;
        float f4 = i3;
        float f5 = i4;
        float fG = RangesKt.m151906g(f4 / f3, f5 / f3);
        float f6 = f3 * 160;
        float f7 = f4 / f6;
        float f8 = f5 / f6;
        double dSqrt = Math.sqrt((f8 * f8) + (f7 * f7));
        if (C21915k9.m138103a(13)) {
            Object systemService = context.getSystemService("uimode");
            UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
            if (uiModeManager != null) {
            }
            return (dSqrt < 7.0d || fG >= 600.0f) ? EnumC22413ry.f158129c : EnumC22413ry.f158128b;
        }
        if (dSqrt >= 15.0d) {
            this.f158518a.getClass();
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j("android.hardware.touchscreen", "name");
            try {
            } catch (Throwable unused) {
                dl0.m135498c(new Object[0]);
            }
        }
        if (dSqrt < 7.0d) {
        }
        return EnumC22413ry.f158130d;
    }
}
