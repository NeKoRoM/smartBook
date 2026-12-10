package io.ktor.util.pipeline;

import io.ktor.utils.p391io.ExceptionUtilsJvmKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a\u001d\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"", "cause", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StackTraceRecoverJvmKt {
    /* JADX INFO: renamed from: a */
    public static final Throwable m148267a(Throwable th, Throwable th2) {
        Throwable thM148681e;
        Intrinsics.m151744j(th, "<this>");
        if (th2 == null || Intrinsics.m151739e(th.getCause(), th2) || (thM148681e = ExceptionUtilsJvmKt.m148681e(th, th2)) == null) {
            return th;
        }
        thM148681e.setStackTrace(th.getStackTrace());
        return thM148681e;
    }
}
