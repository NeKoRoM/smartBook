package com.unity3d.ads.core.extensions;

import com.unity3d.services.SDKErrorHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m150671d2 = {"retrieveUnityCrashValue", "", "", "unity-ads_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ExceptionExtensionsKt {
    @NotNull
    public static final String retrieveUnityCrashValue(@NotNull Throwable th) {
        StackTraceElement stackTraceElement;
        boolean zW;
        String className;
        Intrinsics.m151744j(th, "<this>");
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.m151743i(stackTrace, "this.stackTrace");
        int length = stackTrace.length;
        int i3 = 0;
        while (true) {
            stackTraceElement = null;
            if (i3 >= length) {
                break;
            }
            StackTraceElement stackTraceElement2 = stackTrace[i3];
            if (stackTraceElement2 == null || (className = stackTraceElement2.getClassName()) == null) {
                zW = false;
            } else {
                Intrinsics.m151743i(className, "className");
                zW = StringsKt.m158007W(className, SDKErrorHandler.UNITY_PACKAGE, false, 2, null);
            }
            if (zW) {
                stackTraceElement = stackTraceElement2;
                break;
            }
            i3++;
        }
        if (stackTraceElement == null) {
            return "unknown";
        }
        String fileName = stackTraceElement.getFileName();
        if (fileName == null) {
            fileName = "unknown";
        } else {
            Intrinsics.m151743i(fileName, "it.fileName ?: SDKErrorHandler.UNKNOWN_FILE");
        }
        String str = fileName + '_' + stackTraceElement.getLineNumber();
        return str != null ? str : "unknown";
    }
}
