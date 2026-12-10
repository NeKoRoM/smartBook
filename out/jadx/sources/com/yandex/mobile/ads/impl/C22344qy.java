package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qy */
/* JADX INFO: loaded from: classes7.dex */
public final class C22344qy {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22470sy f157488a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fo0 f157489b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final fm1 f157490c;

    public C22344qy() {
        this(0);
    }

    public /* synthetic */ C22344qy(int i3) {
        this(new C22470sy(), new fo0());
    }

    public C22344qy(@NotNull C22470sy deviceTypeProvider, @NotNull fo0 localeProvider) {
        Intrinsics.m151744j(deviceTypeProvider, "deviceTypeProvider");
        Intrinsics.m151744j(localeProvider, "localeProvider");
        this.f157488a = deviceTypeProvider;
        this.f157489b = localeProvider;
        this.f157490c = fm1.f152467a;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m140198a() {
        return Build.MANUFACTURER;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static String m140199b() {
        return Build.VERSION.RELEASE;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140200a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        String lowerCase = this.f157488a.m140891a(context).name().toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m140201b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f157489b.m136252a(context);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m140202c() {
        this.f157490c.getClass();
        return fm1.m136245a();
    }
}
