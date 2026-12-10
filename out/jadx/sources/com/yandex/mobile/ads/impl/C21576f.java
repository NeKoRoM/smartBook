package com.yandex.mobile.ads.impl;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C21576f {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f152219a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Set<Long> f152220b;

    public C21576f() {
        this(0);
    }

    public /* synthetic */ C21576f(int i3) {
        this("", SetsKt.m151242e());
    }

    public C21576f(@NotNull String experiments, @NotNull Set<Long> triggeredTestIds) {
        Intrinsics.m151744j(experiments, "experiments");
        Intrinsics.m151744j(triggeredTestIds, "triggeredTestIds");
        this.f152219a = experiments;
        this.f152220b = triggeredTestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m136036a() {
        return this.f152219a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Set<Long> m136037b() {
        return this.f152220b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21576f)) {
            return false;
        }
        C21576f c21576f = (C21576f) obj;
        return Intrinsics.m151739e(this.f152219a, c21576f.f152219a) && Intrinsics.m151739e(this.f152220b, c21576f.f152220b);
    }

    public final int hashCode() {
        return this.f152220b.hashCode() + (this.f152219a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "AbExperimentData(experiments=" + this.f152219a + ", triggeredTestIds=" + this.f152220b + ")";
    }
}
