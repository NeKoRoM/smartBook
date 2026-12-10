package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class iv1 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static StackTraceElement m137598a(@NotNull StackTraceElement[] stackTraceElementArr) {
        Intrinsics.m151744j(stackTraceElementArr, "<this>");
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            Intrinsics.m151743i(className, "getClassName(...)");
            if (m137599a(className)) {
                return stackTraceElement;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m137599a(String str) {
        return StringsKt.m157971R(str, "com.yandex.mobile.ads", false, 2, null) || StringsKt.m157971R(str, "com.monetization.ads", false, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m137600b(@NotNull StackTraceElement[] stackTraceElementArr) {
        String className;
        String className2;
        StackTraceElement stackTraceElement;
        String className3;
        Intrinsics.m151744j(stackTraceElementArr, "<this>");
        int length = stackTraceElementArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            String className4 = stackTraceElementArr[i3].getClassName();
            Intrinsics.m151743i(className4, "getClassName(...)");
            if (m137599a(className4)) {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            return false;
        }
        do {
            i3++;
            StackTraceElement stackTraceElement2 = (StackTraceElement) ArraysKt.m151012y0(stackTraceElementArr, i3);
            if (stackTraceElement2 == null || (className2 = stackTraceElement2.getClassName()) == null || !m137599a(className2) || (stackTraceElement = (StackTraceElement) ArraysKt.m151012y0(stackTraceElementArr, i3)) == null || (className3 = stackTraceElement.getClassName()) == null) {
                break;
            }
        } while (!Intrinsics.m151739e(className3, CallbackStackTraceMarker.class.getName()));
        StackTraceElement stackTraceElement3 = (StackTraceElement) ArraysKt.m151012y0(stackTraceElementArr, i3);
        if (stackTraceElement3 != null && (className = stackTraceElement3.getClassName()) != null && Intrinsics.m151739e(className, CallbackStackTraceMarker.class.getName())) {
            z2 = true;
        }
        return !z2;
    }
}
