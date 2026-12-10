package androidx.transition;

import android.os.Build;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
class ViewUtilsApi23 extends ViewUtilsApi22 {

    /* JADX INFO: renamed from: k */
    private static boolean f47911k = true;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m41107a(View view, int i3) {
            view.setTransitionVisibility(i3);
        }
    }

    ViewUtilsApi23() {
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: h */
    public void mo41098h(View view, int i3) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo41098h(view, i3);
        } else if (f47911k) {
            try {
                Api29Impl.m41107a(view, i3);
            } catch (NoSuchMethodError unused) {
                f47911k = false;
            }
        }
    }
}
