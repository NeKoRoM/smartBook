package com.apm.insight.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3966a;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: renamed from: com.apm.insight.entity.c */
/* JADX INFO: loaded from: classes9.dex */
public class C3928c extends C3926a {

    /* JADX INFO: renamed from: c */
    private String f52041c;

    public C3928c(String str) {
        this.f52041c = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C3928c m44629a(@NonNull StackTraceElement stackTraceElement, @NonNull String str, @Nullable String str2, @NonNull String str3, boolean z2, String str4, String str5) {
        C3928c c3928c = new C3928c(str5);
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        int lineNumber = stackTraceElement.getLineNumber();
        c3928c.m44599a(YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME, (Object) "exception");
        c3928c.m44599a("log_type", (Object) str5);
        c3928c.m44599a("timestamp", Long.valueOf(System.currentTimeMillis()));
        c3928c.m44599a("crash_time", Long.valueOf(System.currentTimeMillis()));
        c3928c.m44599a("class_ref", (Object) className);
        c3928c.m44599a("method", (Object) methodName);
        c3928c.m44599a("line_num", Integer.valueOf(lineNumber));
        c3928c.m44599a("stack", (Object) str);
        c3928c.m44599a("exception_type", (Object) 1);
        c3928c.m44599a("ensure_type", (Object) str4);
        c3928c.m44599a("is_core", Integer.valueOf(z2 ? 1 : 0));
        c3928c.m44599a(PglCryptUtils.KEY_MESSAGE, (Object) str2);
        c3928c.m44599a("process_name", (Object) C3966a.m44902c(C3944i.m44756g()));
        c3928c.m44599a("crash_thread_name", (Object) str3);
        C3929d.m44632b(c3928c.m44613h());
        return c3928c;
    }
}
