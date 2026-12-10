package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ni0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qh0 f155924a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21300ay f155925b;

    public /* synthetic */ ni0(qh0 qh0Var, fj0 fj0Var) {
        this(qh0Var, fj0Var, new C21300ay(fj0Var));
    }

    @JvmOverloads
    public ni0(@NotNull qh0 customUiElementsHolder, @NotNull fj0 instreamDesign, @NotNull C21300ay defaultUiElementsCreator) {
        Intrinsics.m151744j(customUiElementsHolder, "customUiElementsHolder");
        Intrinsics.m151744j(instreamDesign, "instreamDesign");
        Intrinsics.m151744j(defaultUiElementsCreator, "defaultUiElementsCreator");
        this.f155924a = customUiElementsHolder;
        this.f155925b = defaultUiElementsCreator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final x32 m139140a(@NotNull a40 instreamAdView) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        x32 x32VarM140069a = this.f155924a.m140069a();
        if (x32VarM140069a != null) {
            return x32VarM140069a;
        }
        C21300ay c21300ay = this.f155925b;
        Context context = instreamAdView.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        return c21300ay.m134121a(context, instreamAdView);
    }
}
