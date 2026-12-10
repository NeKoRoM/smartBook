package io.ktor.util.pipeline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", "exception", "Lkotlin/coroutines/Continuation;", "continuation", "a", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StackTraceRecoverKt {
    /* JADX INFO: renamed from: a */
    public static final Throwable m148268a(Throwable exception, Continuation continuation) {
        Intrinsics.m151744j(exception, "exception");
        Intrinsics.m151744j(continuation, "continuation");
        try {
            return StackTraceRecoverJvmKt.m148267a(exception, exception.getCause());
        } catch (Throwable unused) {
            return exception;
        }
    }
}
