package com.iab.omid.library.ironsrc.utils;

import android.view.View;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.utils.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C12791h {
    /* JADX INFO: renamed from: a */
    public static String m90064a(View view) {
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
    public static View m90065b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static float m90066c(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m90067d(View view) {
        return m90064a(view) == null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m90068e(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m90065b(view);
        }
        return true;
    }
}
