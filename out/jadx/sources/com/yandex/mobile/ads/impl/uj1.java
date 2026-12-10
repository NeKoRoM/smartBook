package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class uj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Object f159245a = new Object();

    /* JADX INFO: renamed from: b */
    @Nullable
    private static volatile uj1 f159246b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f159247c = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uj1$a */
    public static final class C22563a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static uj1 m141448a() {
            uj1 uj1Var;
            uj1 uj1Var2 = uj1.f159246b;
            if (uj1Var2 != null) {
                return uj1Var2;
            }
            synchronized (uj1.f159245a) {
                uj1Var = uj1.f159246b;
                if (uj1Var == null) {
                    uj1Var = new uj1();
                    uj1.f159246b = uj1Var;
                }
            }
            return uj1Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m141443a(@NotNull Context context, @NotNull final Object tag) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(tag, "tag");
        n71.m139058a(context).m142445a(new wj1.InterfaceC22699b() { // from class: com.yandex.mobile.ads.impl.ou2
            @Override // com.yandex.mobile.ads.impl.wj1.InterfaceC22699b
            /* JADX INFO: renamed from: a */
            public final boolean mo139543a(kj1 kj1Var) {
                return uj1.m141445a(tag, kj1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m141445a(Object tag, kj1 kj1Var) {
        Intrinsics.m151744j(tag, "$tag");
        return Intrinsics.m151739e(tag, kj1Var.m138253i());
    }
}
