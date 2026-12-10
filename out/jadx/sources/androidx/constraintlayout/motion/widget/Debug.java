package androidx.constraintlayout.motion.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.View;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"LogConditional"})
public class Debug {
    /* JADX INFO: renamed from: a */
    public static String m25598a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + StringUtils.PROCESS_POSTFIX_DELIMITER + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    /* JADX INFO: renamed from: b */
    public static String m25599b() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + StringUtils.PROCESS_POSTFIX_DELIMITER + stackTraceElement.getLineNumber() + ")";
    }

    /* JADX INFO: renamed from: c */
    public static String m25600c(Context context, int i3) {
        if (i3 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i3);
        } catch (Exception unused) {
            return "?" + i3;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m25601d(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m25602e(MotionLayout motionLayout, int i3) {
        return m25603f(motionLayout, i3, -1);
    }

    /* JADX INFO: renamed from: f */
    public static String m25603f(MotionLayout motionLayout, int i3, int i4) {
        int length;
        if (i3 == -1) {
            return "UNDEFINED";
        }
        String resourceEntryName = motionLayout.getContext().getResources().getResourceEntryName(i3);
        if (i4 == -1) {
            return resourceEntryName;
        }
        if (resourceEntryName.length() > i4) {
            resourceEntryName = resourceEntryName.replaceAll("([^_])[aeiou]+", "$1");
        }
        if (resourceEntryName.length() <= i4 || (length = resourceEntryName.replaceAll("[^_]", "").length()) <= 0) {
            return resourceEntryName;
        }
        return resourceEntryName.replaceAll(CharBuffer.allocate((resourceEntryName.length() - i4) / length).toString().replace((char) 0, '.') + "_", "_");
    }

    /* JADX INFO: renamed from: g */
    public static void m25604g(String str, String str2, int i3) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(i3, stackTrace.length - 1);
        String str3 = " ";
        for (int i4 = 1; i4 <= iMin; i4++) {
            StackTraceElement stackTraceElement = stackTrace[i4];
            str3 = str3 + " ";
            Log.v(str, str2 + str3 + (".(" + stackTrace[i4].getFileName() + StringUtils.PROCESS_POSTFIX_DELIMITER + stackTrace[i4].getLineNumber() + ") " + stackTrace[i4].getMethodName()) + str3);
        }
    }
}
