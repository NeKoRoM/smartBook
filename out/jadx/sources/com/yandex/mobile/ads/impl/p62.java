package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.exo.offline.C17652a;
import com.monetization.ads.exo.offline.C17654c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class p62 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private static volatile C17654c f156618a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f156619b = new Object();

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f156620c = 0;

    /* JADX INFO: renamed from: a */
    private static C17654c m139750a(Context context) {
        Context context2 = context.getApplicationContext();
        jv1 databaseProvider = new jv1(context2);
        int i3 = k30.f154384e;
        k30 k30VarM137921a = k30.C21899a.m137921a();
        Intrinsics.m151741g(context2);
        InterfaceC22134nk cache = k30VarM137921a.m137920a(context2);
        C22861yw.a upstreamFactory = new C22861yw.a(context2, new mo1(om1.m139494a()).m138922a(context2));
        ExecutorService executor = Executors.newFixedThreadPool(4);
        Intrinsics.m151741g(executor);
        Intrinsics.m151744j(context2, "context");
        Intrinsics.m151744j(databaseProvider, "databaseProvider");
        Intrinsics.m151744j(cache, "cache");
        Intrinsics.m151744j(upstreamFactory, "upstreamFactory");
        Intrinsics.m151744j(executor, "executor");
        return new C17654c(context2, new C17652a(databaseProvider, 0), new C22910zw(new C22376rk.a().m140357a(cache).m140358a(upstreamFactory), executor));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static C17654c m139751b(@NotNull Context context) {
        C17654c c17654cM139750a;
        Intrinsics.m151744j(context, "context");
        C17654c c17654c = f156618a;
        if (c17654c != null) {
            return c17654c;
        }
        synchronized (f156619b) {
            try {
                C17654c c17654c2 = f156618a;
                if (c17654c2 != null) {
                    return c17654c2;
                }
                try {
                    c17654cM139750a = m139750a(context);
                    f156618a = c17654cM139750a;
                } catch (Throwable th) {
                    th.toString();
                    dl0.m135497b(new Object[0]);
                    c17654cM139750a = null;
                }
                return c17654cM139750a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
