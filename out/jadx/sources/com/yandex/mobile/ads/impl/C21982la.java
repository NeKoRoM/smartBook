package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.la */
/* JADX INFO: loaded from: classes10.dex */
public final class C21982la implements bq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22470sy f155024a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22663vy f155025b;

    /* JADX INFO: renamed from: c */
    private final Context f155026c;

    public /* synthetic */ C21982la(Context context) {
        this(context, new C22470sy(), new C22663vy());
    }

    public C21982la(@NotNull Context context, @NotNull C22470sy deviceTypeProvider, @NotNull C22663vy dimensionConverter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(deviceTypeProvider, "deviceTypeProvider");
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        this.f155024a = deviceTypeProvider;
        this.f155025b = dimensionConverter;
        this.f155026c = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.impl.bq0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bq0.C21359a mo134078a(int i3, int i4) {
        int size = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i3);
        if (mode != 0) {
            Context context = this.f155026c;
            Intrinsics.m151743i(context, "context");
            int i5 = w92.f160460b;
            Intrinsics.m151744j(context, "context");
            int iMin = context.getResources().getDisplayMetrics().widthPixels;
            C22663vy c22663vy = this.f155025b;
            Context context2 = this.f155026c;
            Intrinsics.m151743i(context2, "context");
            c22663vy.getClass();
            int iM142267a = C22663vy.m142267a(context2, 420.0f);
            int i6 = this.f155026c.getResources().getConfiguration().orientation;
            C22470sy c22470sy = this.f155024a;
            Context context3 = this.f155026c;
            Intrinsics.m151743i(context3, "context");
            if (c22470sy.m140891a(context3) != EnumC22413ry.f158128b || i6 != 1) {
                iMin = (int) Math.min(iMin, iM142267a);
            }
            i3 = View.MeasureSpec.makeMeasureSpec((int) Math.min(iMin, size), 1073741824);
        }
        if (mode2 != 0) {
            Context context4 = this.f155026c;
            Intrinsics.m151743i(context4, "context");
            int i7 = w92.f160460b;
            Intrinsics.m151744j(context4, "context");
            int i8 = context4.getResources().getDisplayMetrics().heightPixels;
            C22663vy c22663vy2 = this.f155025b;
            Context context5 = this.f155026c;
            Intrinsics.m151743i(context5, "context");
            c22663vy2.getClass();
            i4 = View.MeasureSpec.makeMeasureSpec((int) Math.min((int) Math.min(i8, C22663vy.m142267a(context5, 350.0f)), size2), 1073741824);
        }
        bq0.C21359a c21359a = new bq0.C21359a();
        c21359a.f150585b = i4;
        c21359a.f150584a = i3;
        return c21359a;
    }
}
