package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
class ViewUtilsApi29 extends ViewUtilsApi23 {
    ViewUtilsApi29() {
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: c */
    public float mo41093c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.ViewUtilsApi21, androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: e */
    public void mo41095e(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // androidx.transition.ViewUtilsApi22, androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: f */
    public void mo41096f(View view, int i3, int i4, int i5, int i6) {
        view.setLeftTopRightBottom(i3, i4, i5, i6);
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: g */
    public void mo41097g(View view, float f3) {
        view.setTransitionAlpha(f3);
    }

    @Override // androidx.transition.ViewUtilsApi23, androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: h */
    public void mo41098h(View view, int i3) {
        view.setTransitionVisibility(i3);
    }

    @Override // androidx.transition.ViewUtilsApi21, androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: i */
    public void mo41099i(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.ViewUtilsApi21, androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: j */
    public void mo41100j(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
