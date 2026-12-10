package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class aq0 implements bq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f150044a;

    /* JADX INFO: renamed from: b */
    private final float f150045b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f150046c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final bq0.C21359a f150047d;

    public aq0(@NotNull View view, float f3, @NotNull Context context, @NotNull bq0.C21359a measureSpecHolder) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(measureSpecHolder, "measureSpecHolder");
        this.f150044a = view;
        this.f150045b = f3;
        this.f150046c = context;
        this.f150047d = measureSpecHolder;
    }

    @Override // com.yandex.mobile.ads.impl.bq0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bq0.C21359a mo134078a(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        Context context = this.f150046c;
        int i5 = w92.f160460b;
        Intrinsics.m151744j(context, "context");
        int iRound = Math.round(context.getResources().getDisplayMetrics().widthPixels * this.f150045b);
        ViewGroup.LayoutParams layoutParams = this.f150044a.getLayoutParams();
        Intrinsics.m151743i(layoutParams, "getLayoutParams(...)");
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            iRound = (iRound - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
        }
        this.f150047d.f150584a = View.MeasureSpec.makeMeasureSpec((int) Math.max(Math.min(size, iRound), 0.0d), mode);
        bq0.C21359a c21359a = this.f150047d;
        c21359a.f150585b = i4;
        return c21359a;
    }
}
