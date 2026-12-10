package androidx.core.view;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class KeyEventDispatcher {

    /* JADX INFO: renamed from: a */
    private static boolean f35939a;

    /* JADX INFO: renamed from: b */
    private static Method f35940b;

    /* JADX INFO: renamed from: c */
    private static boolean f35941c;

    /* JADX INFO: renamed from: d */
    private static Field f35942d;

    /* JADX INFO: loaded from: classes10.dex */
    public interface Component {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m27753a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f35939a) {
            try {
                f35940b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f35939a = true;
        }
        Method method = f35940b;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(actionBar, keyEvent);
                if (objInvoke == null) {
                    return false;
                }
                return ((Boolean) objInvoke).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m27754b(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m27753a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m27935l(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m27755c(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListenerM27758f = m27758f(dialog);
        if (onKeyListenerM27758f != null && onKeyListenerM27758f.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m27935l(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m27756d(View view, KeyEvent keyEvent) {
        return ViewCompat.m27937m(view, keyEvent);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m27757e(Component component, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (component == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return component.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            return m27754b((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return m27755c((Dialog) callback, keyEvent);
        }
        return (view != null && ViewCompat.m27935l(view, keyEvent)) || component.superDispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: f */
    private static DialogInterface.OnKeyListener m27758f(Dialog dialog) {
        if (!f35941c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f35942d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f35941c = true;
        }
        Field field = f35942d;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }
}
