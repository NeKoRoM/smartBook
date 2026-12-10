package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class w80 {

    /* JADX INFO: renamed from: a */
    private final Context f160449a;

    public w80(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f160449a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142351a() {
        int i3 = wp1.f160607l;
        wp1 wp1VarM142505a = wp1.C22708a.m142505a();
        Context context = this.f160449a;
        Intrinsics.m151743i(context, "context");
        un1 un1VarM142488a = wp1VarM142505a.m142488a(context);
        return un1VarM142488a != null && un1VarM142488a.m141512Q();
    }
}
