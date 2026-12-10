package androidx.transition;

import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
class ViewGroupUtils {

    /* JADX INFO: renamed from: a */
    private static boolean f47895a = true;

    /* JADX INFO: renamed from: b */
    private static Method f47896b;

    /* JADX INFO: renamed from: c */
    private static boolean f47897c;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m41076a(ViewGroup viewGroup, int i3) {
            return viewGroup.getChildDrawingOrder(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m41077b(ViewGroup viewGroup, boolean z2) {
            viewGroup.suppressLayout(z2);
        }
    }

    /* JADX INFO: renamed from: a */
    static int m41073a(ViewGroup viewGroup, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            return Api29Impl.m41076a(viewGroup, i3);
        }
        if (!f47897c) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", cls, cls);
                f47896b = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f47897c = true;
        }
        Method method = f47896b;
        if (method != null) {
            try {
                return ((Integer) method.invoke(viewGroup, Integer.valueOf(viewGroup.getChildCount()), Integer.valueOf(i3))).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    private static void m41074b(ViewGroup viewGroup, boolean z2) {
        if (f47895a) {
            try {
                Api29Impl.m41077b(viewGroup, z2);
            } catch (NoSuchMethodError unused) {
                f47895a = false;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    static void m41075c(ViewGroup viewGroup, boolean z2) {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.m41077b(viewGroup, z2);
        } else {
            m41074b(viewGroup, z2);
        }
    }
}
