package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class x61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f160784a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f160785b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<C22061me<?>> f160786c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final fn0 f160787d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final tf0 f160788e;

    public /* synthetic */ x61(C21645g3 c21645g3, C21976l7 c21976l7, List list, fn0 fn0Var) {
        this(c21645g3, c21976l7, list, fn0Var, new tf0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x61(@NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull List<? extends C22061me<?>> assets, @Nullable fn0 fn0Var, @NotNull tf0 imageValuesProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(imageValuesProvider, "imageValuesProvider");
        this.f160784a = adConfiguration;
        this.f160785b = adResponse;
        this.f160786c = assets;
        this.f160787d = fn0Var;
        this.f160788e = imageValuesProvider;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142670a() {
        if (this.f160784a.m136577u()) {
            if (this.f160785b.m138407M()) {
                Set<mf0> setM141073a = this.f160788e.m141073a(this.f160786c, this.f160787d);
                if (!setM141073a.isEmpty()) {
                    Iterator<T> it = setM141073a.iterator();
                    while (it.hasNext()) {
                        if (!((mf0) it.next()).m138867b()) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
