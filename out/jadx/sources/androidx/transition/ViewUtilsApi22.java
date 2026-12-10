package androidx.transition;

import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
class ViewUtilsApi22 extends ViewUtilsApi21 {

    /* JADX INFO: renamed from: j */
    private static boolean f47910j = true;

    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m41106a(View view, int i3, int i4, int i5, int i6) {
            view.setLeftTopRightBottom(i3, i4, i5, i6);
        }
    }

    ViewUtilsApi22() {
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: f */
    public void mo41096f(View view, int i3, int i4, int i5, int i6) {
        if (f47910j) {
            try {
                Api29Impl.m41106a(view, i3, i4, i5, i6);
            } catch (NoSuchMethodError unused) {
                f47910j = false;
            }
        }
    }
}
