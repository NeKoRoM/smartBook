package com.iab.omid.library.unity3d.utils;

import android.view.View;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.utils.h */
/* JADX INFO: loaded from: classes10.dex */
public final class C12888h {
    /* JADX INFO: renamed from: a */
    public static String m90551a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static View m90552b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static float m90553c(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m90554d(View view) {
        return m90551a(view) == null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m90555e(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m90552b(view);
        }
        return true;
    }
}
