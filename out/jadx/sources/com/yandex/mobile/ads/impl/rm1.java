package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class rm1<T extends View> {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static View m140390a(@NotNull Context context, @NotNull Class layoutClass, @LayoutRes int i3, @Nullable ViewGroup viewGroup) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(layoutClass, "layoutClass");
        try {
            return (View) layoutClass.cast(LayoutInflater.from(context).inflate(i3, viewGroup, false));
        } catch (Exception e3) {
            dl0.m135497b(e3);
            return null;
        }
    }
}
