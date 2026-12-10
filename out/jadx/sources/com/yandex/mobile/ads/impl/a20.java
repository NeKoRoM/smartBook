package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a20 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22663vy f149691a = new C22663vy();

    /* JADX INFO: renamed from: a */
    public final boolean m133691a(@NotNull View view, int i3, int i4, int i5, int i6) {
        Intrinsics.m151744j(view, "view");
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        C22663vy c22663vy = this.f149691a;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        c22663vy.getClass();
        int iM142267a = C22663vy.m142267a(context, 144.0f);
        C22663vy c22663vy2 = this.f149691a;
        Context context2 = view.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        c22663vy2.getClass();
        return i7 >= iM142267a && i8 >= C22663vy.m142267a(context2, 96.0f);
    }
}
