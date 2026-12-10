package androidx.transition;

import android.graphics.Canvas;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
class CanvasUtils {

    /* JADX INFO: renamed from: a */
    private static Method f47626a;

    /* JADX INFO: renamed from: b */
    private static Method f47627b;

    /* JADX INFO: renamed from: c */
    private static boolean f47628c;

    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m40846a(Canvas canvas) {
            canvas.disableZ();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m40847b(Canvas canvas) {
            canvas.enableZ();
        }
    }

    /* JADX INFO: renamed from: a */
    static void m40845a(Canvas canvas, boolean z2) {
        Method method;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            if (z2) {
                Api29Impl.m40847b(canvas);
                return;
            } else {
                Api29Impl.m40846a(canvas);
                return;
            }
        }
        if (i3 == 28) {
            throw new IllegalStateException("This method doesn't work on Pie!");
        }
        if (!f47628c) {
            try {
                Method declaredMethod = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                f47626a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                f47627b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f47628c = true;
        }
        if (z2) {
            try {
                Method method2 = f47626a;
                if (method2 != null) {
                    method2.invoke(canvas, null);
                }
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3.getCause());
            }
        }
        if (z2 || (method = f47627b) == null) {
            return;
        }
        method.invoke(canvas, null);
    }
}
