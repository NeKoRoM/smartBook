package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yp */
/* JADX INFO: loaded from: classes12.dex */
public final class C22853yp {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final n91 m143307a(@NotNull Context context) {
        Intrinsics.m151744j(context, "<this>");
        int i3 = context.getResources().getConfiguration().orientation;
        if (i3 != 1) {
            return i3 != 2 ? n91.f155840e : n91.f155838c;
        }
        return n91.f155839d;
    }
}
