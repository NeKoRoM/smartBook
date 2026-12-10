package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.util.Log;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class xj1 {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final wj1 m142794a(@NotNull Context context, int i3) {
        Intrinsics.m151744j(context, "context");
        int i4 = tg1.f158773b;
        boolean z2 = ta2.f158706a;
        dl0.m135495a("Yandex Mobile Ads");
        ta2.f158706a = Log.isLoggable("Yandex Mobile Ads", 2);
        ta2.f158706a = false;
        C22630vi c22630vi = new C22630vi(new yd0(context, om1.m139494a()).m143179a(), new C21937kk());
        File fileM142886a = C22792xy.m142886a(context, "mobileads-volley-cache");
        int i5 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return new wj1(new C22721wy(fileM142886a, (int) jv0.C21887a.m137862a(context, 10485760L, (un1VarM142488a == null || un1VarM142488a.m141561w() == 0) ? 52428800L : un1VarM142488a.m141561w())), c22630vi, i3);
    }
}
