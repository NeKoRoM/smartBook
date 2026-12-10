package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class rq1 {
    /* JADX INFO: renamed from: a */
    public static boolean m140442a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return un1VarM142488a != null && un1VarM142488a.m141514S();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m140443b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return un1VarM142488a == null || !un1VarM142488a.m141545l0() || m140442a(context);
    }
}
