package com.yandex.metrica.impl.p356ob;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Z1 */
/* JADX INFO: loaded from: classes13.dex */
public class C20469Z1 {

    /* JADX INFO: renamed from: a */
    private final int f146864a;

    /* JADX INFO: renamed from: b */
    private final int f146865b;

    /* JADX INFO: renamed from: c */
    private final int f146866c;

    public C20469Z1(int i3, int i4, int i5) {
        this.f146864a = i3;
        this.f146865b = i4;
        this.f146866c = i5;
    }

    /* JADX INFO: renamed from: a */
    public final int m131697a(@Nullable Boolean bool) {
        if (bool == null) {
            return this.f146864a;
        }
        if (Intrinsics.m151739e(bool, Boolean.FALSE)) {
            return this.f146865b;
        }
        if (Intrinsics.m151739e(bool, Boolean.TRUE)) {
            return this.f146866c;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Boolean m131698a(int i3) {
        if (i3 == this.f146865b) {
            return Boolean.FALSE;
        }
        if (i3 == this.f146866c) {
            return Boolean.TRUE;
        }
        return null;
    }
}
