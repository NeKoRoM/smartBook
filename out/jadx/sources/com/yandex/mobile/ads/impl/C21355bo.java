package com.yandex.mobile.ads.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bo */
/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class C21355bo implements wz1 {
    /* JADX INFO: renamed from: b */
    private static AbstractC21490do m134539b(ao0 ao0Var, EnumC22704wn enumC22704wn) {
        AbstractC21490do cVar;
        String strM142467a = enumC22704wn.m142467a();
        if (strM142467a == null) {
            return null;
        }
        try {
            int iOrdinal = enumC22704wn.ordinal();
            if (iOrdinal == 0) {
                cVar = new AbstractC21490do.c(ao0Var.mo134058d(strM142467a));
            } else if (iOrdinal == 1) {
                cVar = new AbstractC21490do.d(ao0Var.mo134058d(strM142467a));
            } else if (iOrdinal == 2) {
                cVar = new AbstractC21490do.b(ao0Var.mo134053a(strM142467a, false));
            } else if (iOrdinal == 3) {
                cVar = new AbstractC21490do.e(ao0Var.mo134058d(strM142467a));
            } else {
                if (iOrdinal != 4) {
                    if (iOrdinal == 5) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                cVar = new AbstractC21490do.f(ao0Var.mo134058d(strM142467a));
            }
            return cVar;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.wz1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final AbstractC21490do mo134540a(@NotNull ao0 localStorage, @NotNull EnumC22704wn type) {
        Intrinsics.m151744j(localStorage, "localStorage");
        Intrinsics.m151744j(type, "type");
        if (type.m142467a() == null || !localStorage.mo134057c(type.m142467a())) {
            type = null;
        }
        if (type != null) {
            return m134539b(localStorage, type);
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.wz1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final AbstractC21490do mo134541a(@NotNull ao0 localStorage, @NotNull String v2) {
        EnumC22704wn enumC22704wn;
        Intrinsics.m151744j(localStorage, "localStorage");
        Intrinsics.m151744j(v2, "key");
        if (!localStorage.mo134057c(v2)) {
            v2 = null;
        }
        if (v2 != null) {
            EnumC22704wn.f160586d.getClass();
            Intrinsics.m151744j(v2, "v1");
            EnumC22704wn[] enumC22704wnArrValues = EnumC22704wn.values();
            int length = enumC22704wnArrValues.length;
            for (int i3 = 0; i3 < length; i3++) {
                enumC22704wn = enumC22704wnArrValues[i3];
                if (!Intrinsics.m151739e(enumC22704wn.m142467a(), v2)) {
                }
            }
            enumC22704wn = null;
        } else {
            enumC22704wn = null;
        }
        if (enumC22704wn != null) {
            return m134539b(localStorage, enumC22704wn);
        }
        return null;
    }
}
