package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22663vy f156632a = new C22663vy();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final o90 m139755a(@NotNull Context context, @NotNull C21976l7<String> adResponse, @NotNull C21645g3 adConfiguration) throws rb2 {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Context context2 = context.getApplicationContext();
        try {
            Intrinsics.m151741g(context2);
            o90 o90Var = new o90(context2, adResponse, adConfiguration);
            o90Var.setId(2);
            C22663vy c22663vy = this.f156632a;
            float fM138429r = adResponse.m138429r();
            c22663vy.getClass();
            Intrinsics.m151744j(context2, "context");
            int iD = MathKt.m151831d(TypedValue.applyDimension(1, fM138429r, context2.getResources().getDisplayMetrics()));
            C22663vy c22663vy2 = this.f156632a;
            float fM138414c = adResponse.m138414c();
            c22663vy2.getClass();
            Intrinsics.m151744j(context2, "context");
            int iD2 = MathKt.m151831d(TypedValue.applyDimension(1, fM138414c, context2.getResources().getDisplayMetrics()));
            if (iD > 0 && iD2 > 0) {
                o90Var.layout(0, 0, iD, iD2);
            }
            return o90Var;
        } catch (Throwable unused) {
            throw new rb2();
        }
    }
}
