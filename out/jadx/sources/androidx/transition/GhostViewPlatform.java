package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
class GhostViewPlatform implements GhostView {

    /* JADX INFO: renamed from: c */
    private static Class f47731c;

    /* JADX INFO: renamed from: d */
    private static boolean f47732d;

    /* JADX INFO: renamed from: f */
    private static Method f47733f;

    /* JADX INFO: renamed from: g */
    private static boolean f47734g;

    /* JADX INFO: renamed from: h */
    private static Method f47735h;

    /* JADX INFO: renamed from: i */
    private static boolean f47736i;

    /* JADX INFO: renamed from: b */
    private final View f47737b;

    private GhostViewPlatform(View view) {
        this.f47737b = view;
    }

    /* JADX INFO: renamed from: b */
    static GhostView m40929b(View view, ViewGroup viewGroup, Matrix matrix) {
        m40930c();
        Method method = f47733f;
        if (method != null) {
            try {
                return new GhostViewPlatform((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3.getCause());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static void m40930c() {
        if (f47734g) {
            return;
        }
        try {
            m40931d();
            Method declaredMethod = f47731c.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            f47733f = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e3) {
            Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e3);
        }
        f47734g = true;
    }

    /* JADX INFO: renamed from: d */
    private static void m40931d() {
        if (f47732d) {
            return;
        }
        try {
            f47731c = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e3) {
            Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e3);
        }
        f47732d = true;
    }

    /* JADX INFO: renamed from: e */
    private static void m40932e() {
        if (f47736i) {
            return;
        }
        try {
            m40931d();
            Method declaredMethod = f47731c.getDeclaredMethod("removeGhost", View.class);
            f47735h = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e3) {
            Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e3);
        }
        f47736i = true;
    }

    /* JADX INFO: renamed from: f */
    static void m40933f(View view) {
        m40932e();
        Method method = f47735h;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3.getCause());
            }
        }
    }

    @Override // androidx.transition.GhostView
    /* JADX INFO: renamed from: a */
    public void mo40920a(ViewGroup viewGroup, View view) {
    }

    @Override // androidx.transition.GhostView
    public void setVisibility(int i3) {
        this.f47737b.setVisibility(i3);
    }
}
