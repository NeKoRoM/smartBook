package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class ViewUtilsApi21 extends ViewUtilsApi19 {

    /* JADX INFO: renamed from: g */
    private static boolean f47907g = true;

    /* JADX INFO: renamed from: h */
    private static boolean f47908h = true;

    /* JADX INFO: renamed from: i */
    private static boolean f47909i = true;

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m41103a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m41104b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m41105c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    ViewUtilsApi21() {
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: e */
    public void mo41095e(View view, Matrix matrix) {
        if (f47907g) {
            try {
                Api29Impl.m41103a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f47907g = false;
            }
        }
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: i */
    public void mo41099i(View view, Matrix matrix) {
        if (f47908h) {
            try {
                Api29Impl.m41104b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f47908h = false;
            }
        }
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: j */
    public void mo41100j(View view, Matrix matrix) {
        if (f47909i) {
            try {
                Api29Impl.m41105c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f47909i = false;
            }
        }
    }
}
