package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c20 {

    /* JADX INFO: renamed from: c */
    @Nullable
    private static c20 f150731c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final Object f150732d = new Object();

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f150733e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b20 f150734a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private te0 f150735b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c20$a */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class C21384a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static c20 m134688a(@NotNull Context context) {
            c20 c20Var;
            Intrinsics.m151744j(context, "context");
            c20 c20Var2 = c20.f150731c;
            if (c20Var2 != null) {
                return c20Var2;
            }
            synchronized (c20.f150732d) {
                c20Var = c20.f150731c;
                if (c20Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
                    c20Var = new c20(applicationContext, new b20(), C21987ld.m138514a(applicationContext));
                    c20.f150731c = c20Var;
                }
            }
            return c20Var;
        }
    }

    public c20(@NotNull Context appContext, @NotNull b20 environmentConfiguration, @NotNull te0 appMetricaProvider) {
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
        Intrinsics.m151744j(appMetricaProvider, "appMetricaProvider");
        this.f150734a = environmentConfiguration;
        CollectionsKt.m151042n();
        MapsKt.m151206k();
        this.f150735b = appMetricaProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final b20 m134686c() {
        return this.f150734a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final te0 m134687d() {
        return this.f150735b;
    }
}
