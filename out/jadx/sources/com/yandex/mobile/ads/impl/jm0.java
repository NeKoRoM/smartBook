package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class jm0 {
    /* JADX INFO: renamed from: a */
    public static void m137796a(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
