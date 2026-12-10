package com.iab.omid.library.corpmailru.p206d;

import android.view.View;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.d.f */
/* JADX INFO: loaded from: classes12.dex */
public final class C12742f {
    /* JADX INFO: renamed from: a */
    public static float m89806a(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: b */
    public static View m89807b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m89808c(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m89807b(view);
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m89809d(View view) {
        return m89810e(view) == null;
    }

    /* JADX INFO: renamed from: e */
    public static String m89810e(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility != 0) {
            if (visibility != 4) {
                return visibility != 8 ? "viewNotVisible" : "viewGone";
            }
            return "viewInvisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }
}
