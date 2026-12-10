package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j6 */
/* JADX INFO: loaded from: classes9.dex */
public final class C21840j6 extends Throwable {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f154071b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21840j6(@NotNull String description) {
        super(description);
        Intrinsics.m151744j(description, "description");
        this.f154071b = description;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m137684a() {
        return this.f154071b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21840j6) && Intrinsics.m151739e(this.f154071b, ((C21840j6) obj).f154071b);
    }

    public final int hashCode() {
        return this.f154071b.hashCode();
    }

    @Override // java.lang.Throwable
    @NotNull
    public final String toString() {
        return "AdPresentationError(description=" + this.f154071b + ")";
    }
}
