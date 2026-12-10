package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
class ViewUtilsApi19 {

    /* JADX INFO: renamed from: b */
    private static boolean f47901b = true;

    /* JADX INFO: renamed from: c */
    private static Method f47902c;

    /* JADX INFO: renamed from: d */
    private static boolean f47903d;

    /* JADX INFO: renamed from: e */
    private static Field f47904e;

    /* JADX INFO: renamed from: f */
    private static boolean f47905f;

    /* JADX INFO: renamed from: a */
    private float[] f47906a;

    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m41101a(View view) {
            return view.getTransitionAlpha();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m41102b(View view, float f3) {
            view.setTransitionAlpha(f3);
        }
    }

    ViewUtilsApi19() {
    }

    /* JADX INFO: renamed from: b */
    private void m41091b() {
        if (f47903d) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            f47902c = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e3) {
            Log.i("ViewUtilsApi19", "Failed to retrieve setFrame method", e3);
        }
        f47903d = true;
    }

    /* JADX INFO: renamed from: a */
    public void m41092a(View view) {
    }

    /* JADX INFO: renamed from: c */
    public float mo41093c(View view) {
        if (f47901b) {
            try {
                return Api29Impl.m41101a(view);
            } catch (NoSuchMethodError unused) {
                f47901b = false;
            }
        }
        return view.getAlpha();
    }

    /* JADX INFO: renamed from: d */
    public void m41094d(View view) {
    }

    /* JADX INFO: renamed from: e */
    public void mo41095e(View view, Matrix matrix) {
        if (matrix == null || matrix.isIdentity()) {
            view.setPivotX(view.getWidth() / 2);
            view.setPivotY(view.getHeight() / 2);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotation(0.0f);
            return;
        }
        float[] fArr = this.f47906a;
        if (fArr == null) {
            fArr = new float[9];
            this.f47906a = fArr;
        }
        matrix.getValues(fArr);
        float f3 = fArr[3];
        float fSqrt = ((float) Math.sqrt(1.0f - (f3 * f3))) * (fArr[0] < 0.0f ? -1 : 1);
        float degrees = (float) Math.toDegrees(Math.atan2(f3, fSqrt));
        float f4 = fArr[0] / fSqrt;
        float f5 = fArr[4] / fSqrt;
        float f6 = fArr[2];
        float f7 = fArr[5];
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setTranslationX(f6);
        view.setTranslationY(f7);
        view.setRotation(degrees);
        view.setScaleX(f4);
        view.setScaleY(f5);
    }

    /* JADX INFO: renamed from: f */
    public void mo41096f(View view, int i3, int i4, int i5, int i6) {
        m41091b();
        Method method = f47902c;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3.getCause());
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo41097g(View view, float f3) {
        if (f47901b) {
            try {
                Api29Impl.m41102b(view, f3);
                return;
            } catch (NoSuchMethodError unused) {
                f47901b = false;
            }
        }
        view.setAlpha(f3);
    }

    /* JADX INFO: renamed from: h */
    public void mo41098h(View view, int i3) {
        if (!f47905f) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f47904e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f47905f = true;
        }
        Field field = f47904e;
        if (field != null) {
            try {
                f47904e.setInt(view, i3 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo41099i(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            mo41099i(view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    /* JADX INFO: renamed from: j */
    public void mo41100j(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            mo41100j(view2, matrix);
            matrix.postTranslate(view2.getScrollX(), view2.getScrollY());
        }
        matrix.postTranslate(-view.getLeft(), -view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        Matrix matrix3 = new Matrix();
        if (matrix2.invert(matrix3)) {
            matrix.postConcat(matrix3);
        }
    }
}
