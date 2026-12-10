package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class um0<V extends ViewGroup> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f159295a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ViewGroup f159296b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final tm0<V> f159297c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final rm0<V> f159298d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final qm0<V> f159299e;

    public um0(@NotNull Context context, @NotNull ViewGroup container, @NotNull ArrayList designs, @NotNull tm0 layoutDesignProvider, @NotNull rm0 layoutDesignCreator, @NotNull qm0 layoutDesignBinder) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(designs, "designs");
        Intrinsics.m151744j(layoutDesignProvider, "layoutDesignProvider");
        Intrinsics.m151744j(layoutDesignCreator, "layoutDesignCreator");
        Intrinsics.m151744j(layoutDesignBinder, "layoutDesignBinder");
        this.f159295a = context;
        this.f159296b = container;
        this.f159297c = layoutDesignProvider;
        this.f159298d = layoutDesignCreator;
        this.f159299e = layoutDesignBinder;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141480a() {
        ViewGroup viewGroupM140389a;
        pm0<V> pm0VarM141132a = this.f159297c.m141132a(this.f159295a);
        if (pm0VarM141132a == null || (viewGroupM140389a = this.f159298d.m140389a(this.f159296b, pm0VarM141132a)) == null) {
            return false;
        }
        this.f159299e.m140098a(this.f159296b, viewGroupM140389a, pm0VarM141132a);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m141481b() {
        this.f159299e.m140097a(this.f159296b);
    }
}
