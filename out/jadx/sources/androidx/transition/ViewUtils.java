package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes11.dex */
class ViewUtils {

    /* JADX INFO: renamed from: a */
    private static final ViewUtilsApi19 f47898a;

    /* JADX INFO: renamed from: b */
    static final Property f47899b;

    /* JADX INFO: renamed from: c */
    static final Property f47900c;

    static {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            f47898a = new ViewUtilsApi29();
        } else if (i3 >= 23) {
            f47898a = new ViewUtilsApi23();
        } else if (i3 >= 22) {
            f47898a = new ViewUtilsApi22();
        } else {
            f47898a = new ViewUtilsApi21();
        }
        f47899b = new Property<View, Float>(Float.class, "translationAlpha") { // from class: androidx.transition.ViewUtils.1
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(View view) {
                return Float.valueOf(ViewUtils.m41079b(view));
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, Float f3) {
                ViewUtils.m41083f(view, f3.floatValue());
            }
        };
        f47900c = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: androidx.transition.ViewUtils.2
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Rect get(View view) {
                return view.getClipBounds();
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, Rect rect) {
                view.setClipBounds(rect);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    static void m41078a(View view) {
        f47898a.m41092a(view);
    }

    /* JADX INFO: renamed from: b */
    static float m41079b(View view) {
        return f47898a.mo41093c(view);
    }

    /* JADX INFO: renamed from: c */
    static void m41080c(View view) {
        f47898a.m41094d(view);
    }

    /* JADX INFO: renamed from: d */
    static void m41081d(View view, Matrix matrix) {
        f47898a.mo41095e(view, matrix);
    }

    /* JADX INFO: renamed from: e */
    static void m41082e(View view, int i3, int i4, int i5, int i6) {
        f47898a.mo41096f(view, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: f */
    static void m41083f(View view, float f3) {
        f47898a.mo41097g(view, f3);
    }

    /* JADX INFO: renamed from: g */
    static void m41084g(View view, int i3) {
        f47898a.mo41098h(view, i3);
    }

    /* JADX INFO: renamed from: h */
    static void m41085h(View view, Matrix matrix) {
        f47898a.mo41099i(view, matrix);
    }

    /* JADX INFO: renamed from: i */
    static void m41086i(View view, Matrix matrix) {
        f47898a.mo41100j(view, matrix);
    }
}
