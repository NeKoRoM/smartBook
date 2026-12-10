package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class jf0 {

    /* JADX INFO: renamed from: a */
    private final Context f154188a;

    public jf0(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f154188a = context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m137759a(int i3, int i4) {
        Context context = this.f154188a;
        Intrinsics.m151743i(context, "context");
        int iM142365a = w92.m142365a(context, i3);
        Context context2 = this.f154188a;
        Intrinsics.m151743i(context2, "context");
        int iM142365a2 = w92.m142365a(context2, i4);
        dl0.m135495a(new Object[0]);
        if (iM142365a >= 320 || iM142365a2 >= 240) {
            return "large";
        }
        return (iM142365a >= 160 || iM142365a2 >= 160) ? "medium" : "small";
    }
}
