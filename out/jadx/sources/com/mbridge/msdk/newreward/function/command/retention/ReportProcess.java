package com.mbridge.msdk.newreward.function.command.retention;

import com.mbridge.msdk.newreward.p288a.C16673e;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class ReportProcess {
    static C16673e adapterModel;

    public static void init(C16673e c16673e) {
        adapterModel = c16673e;
    }

    public static void reportProcessAtThisTime(Object obj) {
        for (Method method : obj.getClass().getDeclaredMethods()) {
            if (!method.isAnnotationPresent(ReportAnnotation.MethodInfo.class)) {
                return;
            }
        }
    }
}
