package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g00 implements InterfaceC21891jy {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f152583a;

    public g00(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f152583a = adResponse;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21891jy
    /* JADX INFO: renamed from: a */
    public final boolean mo136505a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return Intrinsics.m151739e(EnumC22152ny.DIV_KIT.m139264a(), this.f152583a.m138434w());
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g00) && Intrinsics.m151739e(this.f152583a, ((g00) obj).f152583a);
    }

    public final int hashCode() {
        return this.f152583a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "DivKitDesignConstraint(adResponse=" + this.f152583a + ")";
    }
}
