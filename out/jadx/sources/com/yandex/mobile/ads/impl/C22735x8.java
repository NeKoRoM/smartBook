package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x8 */
/* JADX INFO: loaded from: classes2.dex */
public final class C22735x8 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private String f160795a;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m142676a() {
        return this.f160795a;
    }

    /* JADX INFO: renamed from: a */
    public final void m142677a(@Nullable String str) {
        if (str == null || StringsKt.m158041n0(str)) {
            tk0.m141124c("Ad Unit Id can't be null or empty.", new Object[0]);
            return;
        }
        String str2 = this.f160795a;
        if (str2 == null || Intrinsics.m151739e(str2, str)) {
            this.f160795a = str;
        } else {
            tk0.m141124c("Ad Unit Id can't be set twice.", new Object[0]);
        }
    }
}
