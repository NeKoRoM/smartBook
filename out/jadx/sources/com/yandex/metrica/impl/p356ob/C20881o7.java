package com.yandex.metrica.impl.p356ob;

import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o7 */
/* JADX INFO: loaded from: classes.dex */
public final class C20881o7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C20881o7 f148326a = new C20881o7();

    private C20881o7() {
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C20854n7 m132724a(@NotNull Throwable th) {
        return f148326a.m132725a(th, 1, 0);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX INFO: renamed from: a */
    private final C20854n7 m132725a(Throwable th, int i3, int i4) {
        StackTraceElement[] stackTrace;
        C20854n7 c20854n7M132725a;
        ArrayList arrayList;
        String name = th.getClass().getName();
        String message = th.getMessage();
        try {
            stackTrace = th.getStackTrace();
        } catch (Throwable unused) {
            stackTrace = new StackTraceElement[0];
        }
        Intrinsics.m151743i(stackTrace, "Utils.getStackTraceSafely(throwable)");
        ArrayList arrayList2 = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList2.add(new C20800l7(stackTraceElement));
        }
        Throwable cause = th.getCause();
        if (cause == null) {
            c20854n7M132725a = null;
        } else {
            if (i4 >= i3) {
                cause = null;
            }
            if (cause != null) {
                c20854n7M132725a = f148326a.m132725a(cause, 30, i4 + 1);
            } else {
                c20854n7M132725a = null;
            }
        }
        if (!C20345U2.m131417a(19) || i4 >= i3) {
            arrayList = null;
        } else {
            Throwable[] suppressed = th.getSuppressed();
            Intrinsics.m151743i(suppressed, "throwable.suppressed");
            arrayList = new ArrayList(suppressed.length);
            for (Throwable it : suppressed) {
                C20881o7 c20881o7 = f148326a;
                Intrinsics.m151743i(it, "it");
                arrayList.add(c20881o7.m132725a(it, 1, i4));
            }
        }
        return new C20854n7(name, message, arrayList2, c20854n7M132725a, arrayList);
    }
}
