package com.yandex.mobile.ads.impl;

import android.content.res.TypedArray;
import com.yandex.mobile.ads.C21220R;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a82 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static z72 m133866a(@NotNull TypedArray attributes) {
        Intrinsics.m151744j(attributes, "attributes");
        return (z72) ArraysKt.m151012y0(z72.values(), attributes.getInt(C21220R.styleable.f149546xb34b3ff9, -1));
    }
}
