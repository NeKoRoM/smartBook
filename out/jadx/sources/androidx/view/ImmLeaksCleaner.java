package androidx.view;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.RequiresApi;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
final class ImmLeaksCleaner implements LifecycleEventObserver {

    /* JADX INFO: renamed from: c */
    private static int f1427c;

    /* JADX INFO: renamed from: d */
    private static Field f1428d;

    /* JADX INFO: renamed from: f */
    private static Field f1429f;

    /* JADX INFO: renamed from: g */
    private static Field f1430g;

    /* JADX INFO: renamed from: b */
    private Activity f1431b;

    ImmLeaksCleaner(Activity activity) {
        this.f1431b = activity;
    }

    /* JADX INFO: renamed from: a */
    private static void m288a() {
        try {
            f1427c = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f1429f = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f1430g = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f1428d = declaredField3;
            declaredField3.setAccessible(true);
            f1427c = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.p504lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        if (f1427c == 0) {
            m288a();
        }
        if (f1427c == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f1431b.getSystemService("input_method");
            try {
                Object obj = f1428d.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f1429f.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    f1430g.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (ClassCastException unused2) {
                            }
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
