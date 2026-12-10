package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class qf0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hf0 f157282a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22252pj f157283b;

    public /* synthetic */ qf0(hf0 hf0Var) {
        this(hf0Var, new C22252pj());
    }

    public qf0(@NotNull hf0 imageProvider, @NotNull C22252pj bitmapComparatorFactory) {
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(bitmapComparatorFactory, "bitmapComparatorFactory");
        this.f157282a = imageProvider;
        this.f157283b = bitmapComparatorFactory;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m140044a(@Nullable Drawable drawable, @NotNull mf0 imageValue) {
        Intrinsics.m151744j(imageValue, "imageValue");
        Bitmap bitmapMo136987a = this.f157282a.mo136987a(imageValue);
        if (drawable == null || bitmapMo136987a == null) {
            return false;
        }
        this.f157283b.getClass();
        Intrinsics.m151744j(drawable, "drawable");
        return (drawable instanceof BitmapDrawable ? new C22320qj() : new z00(new xm1(), new C22375rj())).mo139475a(drawable, bitmapMo136987a);
    }
}
