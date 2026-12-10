package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class w50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f160417a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final k00 f160418b;

    public /* synthetic */ w50(C21645g3 c21645g3) {
        this(c21645g3, new k00());
    }

    public w50(@NotNull C21645g3 adConfiguration, @NotNull k00 divKitIntegrationValidator) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(divKitIntegrationValidator, "divKitIntegrationValidator");
        this.f160417a = adConfiguration;
        this.f160418b = divKitIntegrationValidator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final v50 m142296a(@NotNull Context context, @NotNull List<te1> preloadedDivKitDesigns) {
        Object next;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(preloadedDivKitDesigns, "preloadedDivKitDesigns");
        this.f160418b.getClass();
        if (k00.m137888a(context)) {
            Iterator<T> it = preloadedDivKitDesigns.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((te1) next).m141068a().m135177e(), EnumC22216oy.f156524c.m139718a()));
            te1 te1Var = (te1) next;
            if (te1Var != null) {
                return new v50(te1Var, this.f160417a, new C22471sz(), new sm0());
            }
        }
        return null;
    }
}
