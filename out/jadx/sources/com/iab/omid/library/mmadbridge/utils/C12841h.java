package com.iab.omid.library.mmadbridge.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.utils.h */
/* JADX INFO: loaded from: classes10.dex */
public final class C12841h {
    /* JADX INFO: renamed from: a */
    public static String m90312a(View view) {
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
    public static Activity m90313b(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static View m90314c(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static float m90315d(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m90316e(View view) {
        Activity activityM90313b;
        if (Build.VERSION.SDK_INT < 24 || (activityM90313b = m90313b(view)) == null) {
            return false;
        }
        return activityM90313b.isInPictureInPictureMode();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m90317f(View view) {
        return m90312a(view) == null;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m90318g(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = m90314c(view);
        }
        return true;
    }
}
