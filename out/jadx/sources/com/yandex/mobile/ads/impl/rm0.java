package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class rm0<V extends ViewGroup> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rm1<V> f157825a;

    public /* synthetic */ rm0() {
        this(new rm1());
    }

    public rm0(@NotNull rm1<V> safeLayoutInflater) {
        Intrinsics.m151744j(safeLayoutInflater, "safeLayoutInflater");
        this.f157825a = safeLayoutInflater;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final V m140389a(@NotNull ViewGroup container, @NotNull pm0<V> layoutDesign) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(layoutDesign, "layoutDesign");
        Context context = container.getContext();
        int iM139840c = layoutDesign.m139840c();
        Class<V> clsM139841d = layoutDesign.m139841d();
        rm1<V> rm1Var = this.f157825a;
        Intrinsics.m151741g(context);
        rm1Var.getClass();
        return (V) rm1.m140390a(context, clsM139841d, iM139840c, container);
    }
}
