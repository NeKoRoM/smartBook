package io.ktor.util.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "cause", "", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ExceptionUtilsJvmKt {
    /* JADX INFO: renamed from: a */
    public static final void m148223a(Throwable th, Throwable cause) {
        Intrinsics.m151744j(th, "<this>");
        Intrinsics.m151744j(cause, "cause");
        th.initCause(cause);
    }
}
