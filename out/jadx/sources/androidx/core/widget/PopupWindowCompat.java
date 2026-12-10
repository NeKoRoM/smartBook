package androidx.core.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public final class PopupWindowCompat {

    /* JADX INFO: renamed from: a */
    private static Method f36256a;

    /* JADX INFO: renamed from: b */
    private static boolean f36257b;

    /* JADX INFO: renamed from: c */
    private static Field f36258c;

    /* JADX INFO: renamed from: d */
    private static boolean f36259d;

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m28742a(PopupWindow popupWindow) {
            return popupWindow.getOverlapAnchor();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m28743b(PopupWindow popupWindow) {
            return popupWindow.getWindowLayoutType();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m28744c(PopupWindow popupWindow, boolean z2) {
            popupWindow.setOverlapAnchor(z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28745d(PopupWindow popupWindow, int i3) {
            popupWindow.setWindowLayoutType(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28739a(PopupWindow popupWindow, boolean z2) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m28744c(popupWindow, z2);
            return;
        }
        if (!f36259d) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f36258c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e3);
            }
            f36259d = true;
        }
        Field field = f36258c;
        if (field != null) {
            try {
                field.set(popupWindow, Boolean.valueOf(z2));
            } catch (IllegalAccessException e4) {
                Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e4);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m28740b(PopupWindow popupWindow, int i3) {
        if (Build.VERSION.SDK_INT >= 23) {
            Api23Impl.m28745d(popupWindow, i3);
            return;
        }
        if (!f36257b) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f36256a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f36257b = true;
        }
        Method method = f36256a;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i3));
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m28741c(PopupWindow popupWindow, View view, int i3, int i4, int i5) {
        popupWindow.showAsDropDown(view, i3, i4, i5);
    }
}
