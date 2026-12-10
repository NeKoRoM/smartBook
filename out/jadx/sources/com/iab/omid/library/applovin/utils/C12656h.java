package com.iab.omid.library.applovin.utils;

import android.view.View;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.utils.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C12656h {
    /* JADX INFO: renamed from: a */
    public static String m89383a(View view) {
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
    public static View m89384b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static float m89385c(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m89386d(View view) {
        return m89383a(view) == null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m89387e(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m89384b(view);
        }
        return true;
    }
}
