package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class tv0 implements hj1 {

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final Object f158986e = new Object();

    /* JADX INFO: renamed from: a */
    @Nullable
    private final hj1 f158987a;

    /* JADX INFO: renamed from: b */
    private final boolean f158988b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Executor f158989c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Lazy f158990d;

    public tv0(@Nullable hj1 hj1Var, @NotNull Lazy<? extends e22> lazyVarioqubAdapter, boolean z2, @NotNull Executor executor) {
        Intrinsics.m151744j(lazyVarioqubAdapter, "lazyVarioqubAdapter");
        Intrinsics.m151744j(executor, "executor");
        this.f158987a = hj1Var;
        this.f158988b = z2;
        this.f158989c = executor;
        this.f158990d = lazyVarioqubAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141220a(tv0 this$0, dj1 report) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(report, "$report");
        try {
            f22.m136076a((e22) this$0.f158990d.getValue(), report);
            m141223a(report.m135478c(), report.m135477b());
            this$0.f158987a.mo137040a(report);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141221a(tv0 this$0, String message, Throwable error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(message, "$message");
        Intrinsics.m151744j(error, "$error");
        try {
            this$0.getClass();
            m141226b(message, error);
            this$0.f158987a.mo137041a(message, error);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141222a(tv0 this$0, Throwable throwable) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(throwable, "$throwable");
        try {
            this$0.getClass();
            m141224a(throwable);
            this$0.f158987a.reportUnhandledException(throwable);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m141223a(String str, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), ArraysKt.m150844d(new Object[]{entry.getValue()}));
        }
        linkedHashMap.toString();
        dl0.m135495a(new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    private static void m141224a(Throwable th) {
        Objects.toString(th);
        dl0.m135497b(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m141225b(tv0 this$0, String message, Throwable error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(message, "$message");
        Intrinsics.m151744j(error, "$error");
        try {
            this$0.getClass();
            m141228c(message, error);
            this$0.f158987a.reportError(message, error);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m141226b(String str, Throwable th) {
        Objects.toString(th);
        dl0.m135497b(new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    private static void m141228c(String str, Throwable th) {
        Objects.toString(th);
        dl0.m135497b(new Object[0]);
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    /* JADX INFO: renamed from: a */
    public final void mo137040a(@NotNull final dj1 report) {
        Intrinsics.m151744j(report, "report");
        if (this.f158987a != null) {
            this.f158989c.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.qt2
                @Override // java.lang.Runnable
                public final void run() {
                    tv0.m141220a(this.f157431b, report);
                }
            });
        } else {
            dl0.m135499d(new Object[0]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    /* JADX INFO: renamed from: a */
    public final void mo137041a(@NotNull final String message, @NotNull final Throwable error) {
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(error, "error");
        if (this.f158987a != null) {
            this.f158989c.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.tt2
                @Override // java.lang.Runnable
                public final void run() {
                    tv0.m141221a(this.f158939b, message, error);
                }
            });
        } else {
            dl0.m135499d(new Object[0]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    /* JADX INFO: renamed from: a */
    public final void mo137042a(boolean z2) {
        hj1 hj1Var = this.f158987a;
        if (hj1Var != null) {
            hj1Var.mo137042a(z2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    public final void reportError(@NotNull final String message, @NotNull final Throwable error) {
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(error, "error");
        if (this.f158988b) {
            if (this.f158987a != null) {
                this.f158989c.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.rt2
                    @Override // java.lang.Runnable
                    public final void run() {
                        tv0.m141225b(this.f157984b, message, error);
                    }
                });
            } else {
                dl0.m135499d(new Object[0]);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    public final void reportUnhandledException(@NotNull final Throwable throwable) {
        Intrinsics.m151744j(throwable, "throwable");
        if (this.f158987a != null) {
            this.f158989c.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.st2
                @Override // java.lang.Runnable
                public final void run() {
                    tv0.m141222a(this.f158491b, throwable);
                }
            });
        } else {
            dl0.m135499d(new Object[0]);
        }
    }
}
