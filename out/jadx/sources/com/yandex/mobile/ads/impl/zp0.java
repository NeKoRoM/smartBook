package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class zp0 implements bq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f161987a;

    /* JADX INFO: renamed from: b */
    private final float f161988b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f161989c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final bq0.C21359a f161990d;

    public /* synthetic */ zp0(View view, float f3, Context context) {
        this(view, f3, context, new bq0.C21359a());
    }

    public zp0(@NotNull View view, float f3, @NotNull Context context, @NotNull bq0.C21359a measureSpecHolder) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(measureSpecHolder, "measureSpecHolder");
        this.f161987a = view;
        this.f161988b = f3;
        this.f161989c = context;
        this.f161990d = measureSpecHolder;
    }

    @Override // com.yandex.mobile.ads.impl.bq0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bq0.C21359a mo134078a(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        Context context = this.f161989c;
        int i5 = w92.f160460b;
        Intrinsics.m151744j(context, "context");
        int iRound = Math.round(context.getResources().getDisplayMetrics().heightPixels * this.f161988b);
        ViewGroup.LayoutParams layoutParams = this.f161987a.getLayoutParams();
        Intrinsics.m151743i(layoutParams, "getLayoutParams(...)");
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            iRound = (iRound - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin;
        }
        int iMax = (int) Math.max(Math.min(size, iRound), 0.0d);
        bq0.C21359a c21359a = this.f161990d;
        c21359a.f150584a = i3;
        c21359a.f150585b = View.MeasureSpec.makeMeasureSpec(iMax, mode);
        return this.f161990d;
    }
}
