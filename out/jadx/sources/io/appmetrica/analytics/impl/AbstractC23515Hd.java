package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Hd */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC23515Hd {

    /* JADX INFO: renamed from: a */
    public final int f163345a = -1;

    /* JADX INFO: renamed from: b */
    public final int f163346b = 0;

    /* JADX INFO: renamed from: c */
    public final int f163347c = 1;

    /* JADX INFO: renamed from: a */
    public final int m144218a(@Nullable Boolean bool) {
        if (bool == null) {
            return this.f163345a;
        }
        if (Intrinsics.m151739e(bool, Boolean.FALSE)) {
            return this.f163346b;
        }
        if (Intrinsics.m151739e(bool, Boolean.TRUE)) {
            return this.f163347c;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Boolean m144219a(int i3) {
        if (i3 == this.f163346b) {
            return Boolean.FALSE;
        }
        if (i3 == this.f163347c) {
            return Boolean.TRUE;
        }
        return null;
    }
}
