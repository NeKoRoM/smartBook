package com.yandex.mobile.ads.impl;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class w02 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f160374a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Thread.UncaughtExceptionHandler f160375b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final un1 f160376c;

    public w02(@NotNull hj1 reporter, @Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler, @NotNull un1 sdkConfiguration) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
        this.f160374a = reporter;
        this.f160375b = uncaughtExceptionHandler;
        this.f160376c = sdkConfiguration;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(@NotNull Thread thread, @NotNull Throwable throwable) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2;
        Intrinsics.m151744j(thread, "thread");
        Intrinsics.m151744j(throwable, "throwable");
        try {
            StackTraceElement[] stackTrace = throwable.getStackTrace();
            Intrinsics.m151743i(stackTrace, "getStackTrace(...)");
            if (iv1.m137600b(stackTrace)) {
                this.f160374a.reportUnhandledException(throwable);
            }
            if (this.f160376c.m141550o() || (uncaughtExceptionHandler2 = this.f160375b) == null) {
                return;
            }
        } catch (Throwable th) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this.f160374a.reportError("Failed to report uncaught exception", th);
                Result.m150685b(Unit.f175455a);
            } catch (Throwable th2) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m150685b(ResultKt.m150694a(th2));
                } finally {
                    if (!this.f160376c.m141550o() && (uncaughtExceptionHandler = this.f160375b) != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, throwable);
                    }
                }
            }
            if (this.f160376c.m141550o() || uncaughtExceptionHandler == null) {
                return;
            }
        }
        uncaughtExceptionHandler2.uncaughtException(thread, throwable);
    }
}
