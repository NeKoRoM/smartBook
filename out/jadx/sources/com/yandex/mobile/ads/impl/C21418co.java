package com.yandex.mobile.ads.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.co */
/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class C21418co implements wz1 {
    /* JADX INFO: renamed from: b */
    private static AbstractC21490do m134980b(ao0 ao0Var, EnumC22704wn enumC22704wn) {
        AbstractC21490do cVar;
        String strM142468b = enumC22704wn.m142468b();
        try {
            int iOrdinal = enumC22704wn.ordinal();
            if (iOrdinal != 0) {
                boolean z2 = true;
                if (iOrdinal == 1) {
                    int iMo134054b = ao0Var.mo134054b(-1, strM142468b);
                    Integer numValueOf = Integer.valueOf(iMo134054b);
                    if (iMo134054b == -1) {
                        numValueOf = null;
                    }
                    cVar = new AbstractC21490do.d(numValueOf != null ? String.valueOf(numValueOf.intValue()) : null);
                } else if (iOrdinal == 2) {
                    if (ao0Var.mo134054b(-1, strM142468b) == -1) {
                        z2 = false;
                    }
                    cVar = new AbstractC21490do.b(z2);
                } else if (iOrdinal == 3) {
                    cVar = new AbstractC21490do.e(ao0Var.mo134058d(strM142468b));
                } else if (iOrdinal == 4) {
                    cVar = new AbstractC21490do.f(ao0Var.mo134058d(strM142468b));
                } else {
                    if (iOrdinal != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cVar = new AbstractC21490do.a(ao0Var.mo134058d(strM142468b));
                }
            } else {
                cVar = new AbstractC21490do.c(ao0Var.mo134058d(strM142468b));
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
        if (!localStorage.mo134057c(type.m142468b())) {
            type = null;
        }
        if (type != null) {
            return m134980b(localStorage, type);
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
            Intrinsics.m151744j(v2, "v2");
            EnumC22704wn[] enumC22704wnArrValues = EnumC22704wn.values();
            int length = enumC22704wnArrValues.length;
            for (int i3 = 0; i3 < length; i3++) {
                enumC22704wn = enumC22704wnArrValues[i3];
                if (!Intrinsics.m151739e(enumC22704wn.m142468b(), v2)) {
                }
            }
            enumC22704wn = null;
        } else {
            enumC22704wn = null;
        }
        if (enumC22704wn != null) {
            return m134980b(localStorage, enumC22704wn);
        }
        return null;
    }
}
