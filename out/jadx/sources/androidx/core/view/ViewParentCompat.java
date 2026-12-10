package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewParentCompat {

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m28114a(ViewParent viewParent, View view, float f3, float f4, boolean z2) {
            return viewParent.onNestedFling(view, f3, f4, z2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m28115b(ViewParent viewParent, View view, float f3, float f4) {
            return viewParent.onNestedPreFling(view, f3, f4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m28116c(ViewParent viewParent, View view, int i3, int i4, int[] iArr) {
            viewParent.onNestedPreScroll(view, i3, i4, iArr);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28117d(ViewParent viewParent, View view, int i3, int i4, int i5, int i6) {
            viewParent.onNestedScroll(view, i3, i4, i5, i6);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m28118e(ViewParent viewParent, View view, View view2, int i3) {
            viewParent.onNestedScrollAccepted(view, view2, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static boolean m28119f(ViewParent viewParent, View view, View view2, int i3) {
            return viewParent.onStartNestedScroll(view, view2, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m28120g(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28107a(ViewParent viewParent, View view, float f3, float f4, boolean z2) {
        try {
            return Api21Impl.m28114a(viewParent, view, f3, f4, z2);
        } catch (AbstractMethodError e3) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m28108b(ViewParent viewParent, View view, float f3, float f4) {
        try {
            return Api21Impl.m28115b(viewParent, view, f3, f4);
        } catch (AbstractMethodError e3) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m28109c(ViewParent viewParent, View view, int i3, int i4, int[] iArr, int i5) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).mo1241l(view, i3, i4, iArr, i5);
            return;
        }
        if (i5 == 0) {
            try {
                Api21Impl.m28116c(viewParent, view, i3, i4, iArr);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m28110d(ViewParent viewParent, View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        if (viewParent instanceof NestedScrollingParent3) {
            ((NestedScrollingParent3) viewParent).mo1243n(view, i3, i4, i5, i6, i7, iArr);
            return;
        }
        iArr[0] = iArr[0] + i5;
        iArr[1] = iArr[1] + i6;
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).mo1239j(view, i3, i4, i5, i6, i7);
            return;
        }
        if (i7 == 0) {
            try {
                Api21Impl.m28117d(viewParent, view, i3, i4, i5, i6);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e3);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m28111e(ViewParent viewParent, View view, View view2, int i3, int i4) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).mo1237h(view, view2, i3, i4);
            return;
        }
        if (i4 == 0) {
            try {
                Api21Impl.m28118e(viewParent, view, view2, i3);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e3);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m28112f(ViewParent viewParent, View view, View view2, int i3, int i4) {
        if (viewParent instanceof NestedScrollingParent2) {
            return ((NestedScrollingParent2) viewParent).mo1244o(view, view2, i3, i4);
        }
        if (i4 != 0) {
            return false;
        }
        try {
            return Api21Impl.m28119f(viewParent, view, view2, i3);
        } catch (AbstractMethodError e3) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m28113g(ViewParent viewParent, View view, int i3) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).mo1238i(view, i3);
            return;
        }
        if (i3 == 0) {
            try {
                Api21Impl.m28120g(viewParent, view);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e3);
            }
        }
    }
}
