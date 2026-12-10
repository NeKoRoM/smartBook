package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: loaded from: classes10.dex */
public final class GravityCompat {
    /* JADX INFO: renamed from: a */
    public static void m27751a(int i3, int i4, int i5, Rect rect, Rect rect2, int i6) {
        Gravity.apply(i3, i4, i5, rect, rect2, i6);
    }

    /* JADX INFO: renamed from: b */
    public static int m27752b(int i3, int i4) {
        return Gravity.getAbsoluteGravity(i3, i4);
    }
}
