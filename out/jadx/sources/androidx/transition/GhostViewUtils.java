package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
class GhostViewUtils {
    /* JADX INFO: renamed from: a */
    static GhostView m40941a(View view, ViewGroup viewGroup, Matrix matrix) {
        return Build.VERSION.SDK_INT == 28 ? GhostViewPlatform.m40929b(view, viewGroup, matrix) : GhostViewPort.m40934b(view, viewGroup, matrix);
    }

    /* JADX INFO: renamed from: b */
    static void m40942b(View view) {
        if (Build.VERSION.SDK_INT == 28) {
            GhostViewPlatform.m40933f(view);
        } else {
            GhostViewPort.m40938f(view);
        }
    }
}
