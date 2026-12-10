package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ky0 extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final x82<ImageView, mf0> f154820a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky0(@NotNull ImageView imageView, @NotNull uf0 imageViewAdapter) {
        super(imageView);
        Intrinsics.m151744j(imageView, "imageView");
        Intrinsics.m151744j(imageViewAdapter, "imageViewAdapter");
        this.f154820a = new x82<>(imageViewAdapter);
    }

    /* JADX INFO: renamed from: a */
    public final void m138336a(@NotNull mf0 value) {
        Intrinsics.m151744j(value, "value");
        this.f154820a.m142685b(value);
    }
}
