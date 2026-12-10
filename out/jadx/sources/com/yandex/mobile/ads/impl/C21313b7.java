package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b7 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21313b7 {

    /* JADX INFO: renamed from: b */
    private static final int f150223b = (int) TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22543u6 f150224a = new C22543u6();

    @JvmOverloads
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22468sx m134232a(@NotNull Context context, int i3) {
        Integer numM141532f;
        Intrinsics.m151744j(context, "context");
        this.f150224a.getClass();
        Intrinsics.m151744j(context, "context");
        int i4 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return new C22468sx(1.0f, i3, (un1VarM142488a == null || (numM141532f = un1VarM142488a.m141532f()) == null) ? 0 : numM141532f.intValue());
    }
}
