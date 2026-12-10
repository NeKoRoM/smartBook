package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bn */
/* JADX INFO: loaded from: classes12.dex */
public final class C21354bn implements InterfaceC22723x {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150481a;

    public C21354bn(@NotNull String actionType) {
        Intrinsics.m151744j(actionType, "actionType");
        this.f150481a = actionType;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22723x
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134098a() {
        return this.f150481a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21354bn) && Intrinsics.m151739e(this.f150481a, ((C21354bn) obj).f150481a);
    }

    public final int hashCode() {
        return this.f150481a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "CloseAction(actionType=" + this.f150481a + ")";
    }
}
