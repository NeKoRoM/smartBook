package androidx.core.view;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class MarginLayoutParamsCompat {
    /* JADX INFO: renamed from: a */
    public static int m27760a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    /* JADX INFO: renamed from: b */
    public static int m27761b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    /* JADX INFO: renamed from: c */
    public static void m27762c(ViewGroup.MarginLayoutParams marginLayoutParams, int i3) {
        marginLayoutParams.setMarginEnd(i3);
    }

    /* JADX INFO: renamed from: d */
    public static void m27763d(ViewGroup.MarginLayoutParams marginLayoutParams, int i3) {
        marginLayoutParams.setMarginStart(i3);
    }
}
